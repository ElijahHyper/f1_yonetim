const API_BASE = 'http://localhost:8080';

// 🛡️ YARDIMCI FONKSİYON: Her isteğe token eklemek için
const getAuthHeaders = (isJson = false) => {
    const token = localStorage.getItem('token');
    const headers = {};
    if (token) headers['Authorization'] = `Bearer ${token}`;
    if (isJson) headers['Content-Type'] = 'application/json';
    return headers;
};

// Auth (Giris ve Cikis) Islemleri
export const auth = {
    loginAdmin: async (password) => {
        const res = await fetch(`${API_BASE}/auth/login/admin`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ password })
        });
        if (!res.ok) {
            const err = await res.text();
            throw new Error(err || "Admin girisi basarisiz!");
        }
        const data = await res.json();
        // 🔑 Token'ı tarayıcı hafızasına kaydet
        localStorage.setItem('token', data.token);
        return data;
    },

    loginPrincipal: async (teamId, password) => {
        const res = await fetch(`${API_BASE}/auth/login/principal`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ teamId: teamId.toString(), password })
        });
        if (!res.ok) {
            const err = await res.text();
            throw new Error(err || "Takim patronu girisi basarisiz!");
        }
        const data = await res.json();
        // 🔑 Token'ı tarayıcı hafızasına kaydet
        localStorage.setItem('token', data.token);
        return data.team; // App.jsx uyumluluğu için
    },

    // 🚪 Çıkış yapıldığında token'ı sil
    logout: () => {
        localStorage.removeItem('token');
    }
};

export const api = {
    // Takimlar
    getTeams: async () => {
        const res = await fetch(`${API_BASE}/teams`, {
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Takimlar cekilemedi.");
        return res.json();
    },

    createTeam: async (teamData) => {
        const res = await fetch(`${API_BASE}/teams`, {
            method: 'POST',
            headers: getAuthHeaders(true),
            body: JSON.stringify(teamData)
        });
        if (!res.ok) {
            const errText = await res.text();
            throw new Error(errText || "Takim eklenirken hata olustu.");
        }
        return res.json();
    },

    // Admin Islemleri
    assignPrincipal: async (teamId, principalName, password) => {
        const res = await fetch(`${API_BASE}/admin/domenicali/assign-principal/${teamId}?principalName=${encodeURIComponent(principalName)}&password=${encodeURIComponent(password)}`, {
            method: 'POST',
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Patron atanirken hata olustu.");
        return res.json();
    },

    // 🔑 MEVCUT PATRONA SADECE ŞİFRE ATAMA
    setPassword: async (teamId, password) => {
        const res = await fetch(`${API_BASE}/admin/domenicali/set-password/${teamId}?password=${encodeURIComponent(password)}`, {
            method: 'POST',
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Şifre atanırken hata oluştu.");
        return res.json();
    },

    addBudget: async (teamId, amount, reason) => {
        const res = await fetch(`${API_BASE}/admin/domenicali/add-budget/${teamId}?amount=${amount}&reason=${encodeURIComponent(reason)}`, {
            method: 'POST',
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Butce eklenirken hata olustu.");
        return res.json();
    },

    fineTeam: async (teamId, penaltyAmount, reason) => {
        const res = await fetch(`${API_BASE}/admin/domenicali/fine-team/${teamId}?penaltyAmount=${penaltyAmount}&reason=${encodeURIComponent(reason)}`, {
            method: 'POST',
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Ceza kesilirken hata olustu.");
        return res.json();
    },

    expelTeam: async (teamId) => {
        const res = await fetch(`${API_BASE}/admin/domenicali/expel-team/${teamId}`, {
            method: 'DELETE',
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Takim ihrac edilirken hata olustu.");
        return res.text();
    },

    addDriver: async (driverData) => {
        const res = await fetch(`${API_BASE}/admin/domenicali/add-driver`, {
            method: 'POST',
            headers: getAuthHeaders(true),
            body: JSON.stringify(driverData)
        });
        if (!res.ok) {
            const errText = await res.text();
            throw new Error(errText || "Pilot eklenirken hata olustu.");
        }
        return res.json();
    },

    deleteDriver: async (driverId) => {
        const res = await fetch(`${API_BASE}/admin/domenicali/delete-driver/${driverId}`, {
            method: 'DELETE',
            headers: getAuthHeaders()
        });
        const text = await res.text();
        if (!res.ok) throw new Error(text || "Pilot silinirken hata olustu.");
        return text;
    },

    // Patron Paneli
    getPrincipalDashboard: async (teamId) => {
        const res = await fetch(`${API_BASE}/principals/${teamId}/dashboard`, {
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Takim verileri cekilemedi.");
        return res.json();
    },

    upgradePart: async (teamId, partType) => {
        const res = await fetch(`${API_BASE}/principals/${teamId}/upgrade-part?partType=${partType}`, {
            method: 'POST',
            headers: getAuthHeaders()
        });
        if (!res.ok) {
            const errData = await res.json();
            throw new Error(errData.message || "Gelistirme basarisiz.");
        }
        return res.json();
    },

    fireDriver: async (teamId, driverId) => {
        const res = await fetch(`${API_BASE}/principals/${teamId}/fire-driver/${driverId}`, {
            method: 'POST',
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Surucu kovulurken hata olustu.");
        return res.text();
    },

    makeOffer: async (teamId, offerData) => {
        const res = await fetch(`${API_BASE}/principals/${teamId}/make-offer`, {
            method: 'POST',
            headers: getAuthHeaders(true),
            body: JSON.stringify({
                driverId: offerData.driverId.toUpperCase(),
                offeredSalary: parseFloat(offerData.offeredSalary),
                contractYears: parseInt(offerData.contractYears),
                teamId: teamId
            })
        });
        const text = await res.text();
        if (!res.ok) {
            // Backend JSON hata govdesi doner: { message: "..." } -> message alanini goster
            let msg = text;
            try {
                const data = JSON.parse(text);
                if (data && data.message) msg = data.message;
            } catch (e) {
                // JSON degilse duz metni kullan
            }
            throw new Error(msg || "Teklif gonderilirken hata olustu.");
        }
        return text;
    },

    // Pilotlar
    getDrivers: async () => {
        const res = await fetch(`${API_BASE}/drivers`, {
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Pilot havuzu cekilemedi.");
        return res.json();
    },

    // Transfer Ofisi (Admin)
    getTransferQueue: async () => {
        const res = await fetch(`${API_BASE}/admin/domenicali/transfer-queue`, {
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Transfer kuyrugu cekilemedi.");
        return res.json();
    },

    processTransfer: async () => {
        const res = await fetch(`${API_BASE}/admin/domenicali/process-transfer`, {
            method: 'POST',
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Siradaki teklif islenemedi.");
        return res.text();
    },

    getReleaseStack: async () => {
        const res = await fetch(`${API_BASE}/admin/domenicali/release-stack`, {
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Kovma kayitlari cekilemedi.");
        return res.json();
    },

    undoRelease: async () => {
        const res = await fetch(`${API_BASE}/admin/domenicali/undo-release`, {
            method: 'POST',
            headers: getAuthHeaders()
        });
        if (!res.ok) throw new Error("Son kovma geri alinamadi.");
        return res.text();
    }
};