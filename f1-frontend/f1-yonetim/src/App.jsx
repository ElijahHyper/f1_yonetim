import React, { useState, useEffect, useCallback } from 'react';
import Navbar from './components/Navbar';
import Toast from './components/Toast';
import LoginScreen from './components/LoginScreen';
import AdminDashboard from './components/AdminDashboard';
import PrincipalDashboard from './components/PrincipalDashboard';
import TransferOffice from './components/TransferOffice';

import AddTeamModal from './components/modals/AddTeamModal';
import AddBudgetModal from './components/modals/AddBudgetModal';
import FineModal from './components/modals/FineModal';
import AssignPrincipalModal from './components/modals/AssignPrincipalModal';
import SetPasswordModal from './components/modals/SetPasswordModal';
import FireDriverModal from './components/modals/FireDriverModal';
import ExpelTeamModal from './components/modals/ExpelTeamModal';
import AddDriverModal from './components/modals/AddDriverModal';
import DeleteDriverModal from './components/modals/DeleteDriverModal';

// 🔒 auth objesi import edildi
import { api, auth } from './services/api';

export default function App() {
  const [currentUser, setCurrentUser] = useState(null); // { role: 'ADMIN' | 'PRINCIPAL', teamId: null, info: '' }
  const [teams, setTeams] = useState([]);
  const [allDrivers, setAllDrivers] = useState([]);
  const [principalTeamData, setPrincipalTeamData] = useState(null);
  const [transferQueue, setTransferQueue] = useState([]);
  const [releaseStack, setReleaseStack] = useState([]);
  const [toasts, setToasts] = useState([]);
  const [offerDriverId, setOfferDriverId] = useState('');

  // Modallar
  const [modalState, setModalState] = useState({
    addTeam: false,
    addBudget: false,
    fine: false,
    assignPrincipal: false,
    setPassword: false, // <-- YENİ EKLENDİ
    fireDriver: false,
    expelTeam: false,
    addDriver: false,
    deleteDriver: false
  });

  const [modalTargetTeam, setModalTargetTeam] = useState(null);
  const [modalTargetDriver, setModalTargetDriver] = useState(null);

  // Toast Ekleme
  const addToast = useCallback((message, type = 'success') => {
    const id = Date.now();
    setToasts((prev) => [...prev, { id, message, type }]);
    setTimeout(() => {
      setToasts((prev) => prev.filter((t) => t.id !== id));
    }, 3000);
  }, []);

  // Verileri Yükle
  const loadTeams = useCallback(async () => {
    try {
      const data = await api.getTeams();
      setTeams(data);
    } catch (err) {
      console.error(err);
    }
  }, []);

  const loadAllDrivers = useCallback(async () => {
    try {
      const data = await api.getDrivers();
      setAllDrivers(data);
    } catch (err) {
      console.error(err);
    }
  }, []);

  const loadPrincipalDashboard = useCallback(async (teamId) => {
    try {
      const data = await api.getPrincipalDashboard(teamId);
      setPrincipalTeamData(data);
    } catch (err) {
      addToast('Takim verileri cekilemedi.', 'error');
    }
  }, [addToast]);

  const loadTransferQueue = useCallback(async () => {
    try {
      const data = await api.getTransferQueue();
      setTransferQueue(data);
    } catch (err) {
      console.error(err);
    }
  }, []);

  const loadReleaseStack = useCallback(async () => {
    try {
      const data = await api.getReleaseStack();
      setReleaseStack(data);
    } catch (err) {
      console.error(err);
    }
  }, []);

  useEffect(() => {
    loadTeams();
    loadAllDrivers();
  }, [loadTeams, loadAllDrivers]);

  // 🔒 ŞİFRELİ ADMİN GİRİŞİ
  const handleLoginAdmin = async (password) => {
    try {
      await auth.loginAdmin(password);
      setCurrentUser({
        role: 'ADMIN',
        teamId: null,
        info: 'Stefano Domenicali (FIA)'
      });
      await loadTeams();
      await loadTransferQueue();
      await loadReleaseStack();
      addToast('FIA Admin Paneline Giris Yapildi', 'success');
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  // 🔒 ŞİFRELİ PATRON GİRİŞİ
  const handleLoginPrincipal = async (teamId, password) => {
    try {
      const teamData = await auth.loginPrincipal(teamId, password);
      setCurrentUser({
        role: 'PRINCIPAL',
        teamId: teamData.id,
        info: teamData.teamPrincipal || 'Takim Patronu'
      });
      await loadPrincipalDashboard(teamData.id);
      await loadAllDrivers();
      addToast(`${teamData.name} Yonetim Paneline Giris Yapildi`, 'success');
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  const handleLogout = () => {
    auth.logout(); // 🔑 Çıkış yaparken token'ı tarayıcıdan sil!
    setCurrentUser(null);
    setPrincipalTeamData(null);
    addToast('Cikis yapildi', 'info');
  };

  // Admin Modal Submit Handlers
  const handleAddTeamSubmit = async (teamData) => {
    try {
      await api.createTeam(teamData);
      setModalState((prev) => ({ ...prev, addTeam: false }));
      addToast(`${teamData.name} takimi basariyla eklendi!`, 'success');
      await loadTeams();
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  const handleAddBudgetSubmit = async ({ teamId, amount, reason }) => {
    try {
      await api.addBudget(teamId, amount, reason);
      setModalState((prev) => ({ ...prev, addBudget: false }));
      addToast(`Takima $${parseFloat(amount).toLocaleString()} butce eklendi.`, 'success');
      await loadTeams();
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  const handleFineSubmit = async ({ teamId, amount, reason }) => {
    try {
      await api.fineTeam(teamId, amount, reason);
      setModalState((prev) => ({ ...prev, fine: false }));
      addToast(`Takima $${parseFloat(amount).toLocaleString()} ceza uygulandi.`, 'success');
      await loadTeams();
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  // 🔒 YENİ PATRON ATAMA İŞLEMİ (Ad + Şifre ile)
  const handleAssignPrincipalSubmit = async ({ teamId, principalName, password }) => {
    try {
      await api.assignPrincipal(teamId, principalName, password);
      setModalState((prev) => ({ ...prev, assignPrincipal: false }));
      addToast(`${principalName} patronu basariyla atandi! Şifresi ayarlandı.`, 'success');
      await loadTeams();
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  // 🔑 SADECE ŞİFRE ATA / SIFIRLA İŞLEMİ
  const handleSetPasswordSubmit = async ({ teamId, password }) => {
    try {
      await api.setPassword(teamId, password);
      setModalState((prev) => ({ ...prev, setPassword: false }));
      addToast(`Takımın giriş şifresi başarıyla güncellendi!`, 'success');
      await loadTeams();
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  const handleConfirmExpelTeam = async () => {
    if (!modalTargetTeam) return;
    try {
      await api.expelTeam(modalTargetTeam.id);
      setModalState((prev) => ({ ...prev, expelTeam: false }));
      addToast(`${modalTargetTeam.name} ligden ihrac edildi!`, 'success');
      await loadTeams();
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  // Yeni Pilot Ekleme ve Silme Fonksiyonlari
  const handleAddDriverSubmit = async (driverData) => {
    try {
      await api.addDriver(driverData);
      setModalState((prev) => ({ ...prev, addDriver: false }));
      addToast(`${driverData.name} basariyla serbest oyuncu havuzuna eklendi!`, 'success');
      await loadAllDrivers(); // Pilot listesini tazele
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  const handleDeleteDriverSubmit = async (driverId) => {
    try {
      await api.deleteDriver(driverId);
      setModalState((prev) => ({ ...prev, deleteDriver: false }));
      addToast(`Pilot basariyla sistemden silindi!`, 'success');
      await loadAllDrivers(); // Pilot listesini tazele
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  // Principal Actions Handlers
  const handleUpgradePart = async (partType) => {
    try {
      const updatedPart = await api.upgradePart(currentUser.teamId, partType);
      addToast(`AR-GE Basarili! ${updatedPart.versionName} hazir.`, 'success');
      await loadPrincipalDashboard(currentUser.teamId);
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  const handleSubmitOffer = async (offerData) => {
    try {
      const msg = await api.makeOffer(currentUser.teamId, offerData);
      addToast(msg, 'success');
      setOfferDriverId('');
      await loadPrincipalDashboard(currentUser.teamId);
      await loadAllDrivers();
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  const handleConfirmFireDriver = async () => {
    if (!modalTargetDriver) return;
    try {
      await api.fireDriver(currentUser.teamId, modalTargetDriver.id);
      setModalState((prev) => ({ ...prev, fireDriver: false }));
      addToast(`Surucu ${modalTargetDriver.name} ile sozlesme feshedildi.`, 'success');
      await loadPrincipalDashboard(currentUser.teamId);
      await loadAllDrivers();
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  // Transfer Ofisi islemleri (sadece admin)
  const handleProcessTransfer = async () => {
    try {
      const msg = await api.processTransfer();
      const reddedildi = msg.startsWith('REDDEDİLDİ');
      addToast(msg, reddedildi ? 'error' : 'success');
      await loadTransferQueue();
      await loadReleaseStack();
      await loadTeams();
      await loadAllDrivers();
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  const handleUndoRelease = async () => {
    try {
      const msg = await api.undoRelease();
      const geriAlinamadi = msg.startsWith('GERİ ALINAMADI');
      addToast(msg, geriAlinamadi ? 'error' : 'success');
      await loadReleaseStack();
      await loadTransferQueue();
      await loadTeams();
      await loadAllDrivers();
    } catch (err) {
      addToast(err.message, 'error');
    }
  };

  const handleRefreshTransferOffice = async () => {
    await loadTransferQueue();
    await loadReleaseStack();
    await loadTeams();
    await loadAllDrivers();
  };

  return (
      <div className="min-h-screen flex flex-col bg-f1dark text-white">
        <Toast toasts={toasts} />
        <Navbar
            currentUser={currentUser}
            onLogout={handleLogout}
            onGoHome={handleLogout}
        />

        <main className="flex-1 p-6 max-w-7xl w-full mx-auto">
          {!currentUser && (
              <LoginScreen
                  teams={teams}
                  onLoginAdmin={handleLoginAdmin}
                  onLoginPrincipal={handleLoginPrincipal}
              />
          )}

          {currentUser?.role === 'ADMIN' && (
              <>
                <AdminDashboard
                    teams={teams}
                    onOpenAddTeamModal={() => setModalState((prev) => ({ ...prev, addTeam: true }))}
                    onOpenAddBudgetModal={() => setModalState((prev) => ({ ...prev, addBudget: true }))}
                    onOpenFineModal={() => setModalState((prev) => ({ ...prev, fine: true }))}
                    onOpenAssignPrincipalModal={(team) => {
                      setModalTargetTeam(team);
                      setModalState((prev) => ({ ...prev, assignPrincipal: true }));
                    }}
                    onOpenSetPasswordModal={(team) => { // <-- YENİ EKLENDİ
                      setModalTargetTeam(team);
                      setModalState((prev) => ({ ...prev, setPassword: true }));
                    }}
                    onOpenExpelModal={(team) => {
                      setModalTargetTeam(team);
                      setModalState((prev) => ({ ...prev, expelTeam: true }));
                    }}
                    onOpenAddDriverModal={() => setModalState((prev) => ({ ...prev, addDriver: true }))}
                    onOpenDeleteDriverModal={() => setModalState((prev) => ({ ...prev, deleteDriver: true }))}
                />
                <TransferOffice
                    transferQueue={transferQueue}
                    releaseStack={releaseStack}
                    onProcessTransfer={handleProcessTransfer}
                    onUndoRelease={handleUndoRelease}
                    onRefresh={handleRefreshTransferOffice}
                />
              </>
          )}

          {currentUser?.role === 'PRINCIPAL' && (
              <PrincipalDashboard
                  teamData={principalTeamData}
                  allDrivers={allDrivers}
                  offerDriverId={offerDriverId}
                  setOfferDriverId={setOfferDriverId}
                  onUpgradePart={handleUpgradePart}
                  onSubmitOffer={handleSubmitOffer}
                  onOpenFireDriverModal={(driver) => {
                    setModalTargetDriver(driver);
                    setModalState((prev) => ({ ...prev, fireDriver: true }));
                  }}
              />
          )}
        </main>

        {/* MODALS */}
        <AddTeamModal
            isOpen={modalState.addTeam}
            onClose={() => setModalState((prev) => ({ ...prev, addTeam: false }))}
            onSubmit={handleAddTeamSubmit}
        />

        <AddBudgetModal
            isOpen={modalState.addBudget}
            onClose={() => setModalState((prev) => ({ ...prev, addBudget: false }))}
            teams={teams}
            onSubmit={handleAddBudgetSubmit}
        />

        <FineModal
            isOpen={modalState.fine}
            onClose={() => setModalState((prev) => ({ ...prev, fine: false }))}
            teams={teams}
            onSubmit={handleFineSubmit}
        />

        <AssignPrincipalModal
            isOpen={modalState.assignPrincipal}
            onClose={() => setModalState((prev) => ({ ...prev, assignPrincipal: false }))}
            targetTeam={modalTargetTeam}
            onSubmit={handleAssignPrincipalSubmit}
        />

        {/* YENİ EKLENEN ŞİFRE MODALI */}
        <SetPasswordModal
            isOpen={modalState.setPassword}
            onClose={() => setModalState((prev) => ({ ...prev, setPassword: false }))}
            targetTeam={modalTargetTeam}
            onSubmit={handleSetPasswordSubmit}
        />

        <FireDriverModal
            isOpen={modalState.fireDriver}
            onClose={() => setModalState((prev) => ({ ...prev, fireDriver: false }))}
            targetDriver={modalTargetDriver}
            onConfirm={handleConfirmFireDriver}
        />

        <ExpelTeamModal
            isOpen={modalState.expelTeam}
            onClose={() => setModalState((prev) => ({ ...prev, expelTeam: false }))}
            targetTeam={modalTargetTeam}
            onConfirm={handleConfirmExpelTeam}
        />

        <AddDriverModal
            isOpen={modalState.addDriver}
            onClose={() => setModalState((prev) => ({ ...prev, addDriver: false }))}
            onSubmit={handleAddDriverSubmit}
        />

        <DeleteDriverModal
            isOpen={modalState.deleteDriver}
            onClose={() => setModalState((prev) => ({ ...prev, deleteDriver: false }))}
            drivers={allDrivers}
            onSubmit={handleDeleteDriverSubmit}
        />
      </div>
  );
}