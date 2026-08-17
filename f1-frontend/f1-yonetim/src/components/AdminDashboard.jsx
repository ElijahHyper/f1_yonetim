import React from 'react';

export default function AdminDashboard({
                                           teams,
                                           onOpenAddTeamModal,
                                           onOpenAddBudgetModal,
                                           onOpenFineModal,
                                           onOpenAssignPrincipalModal,
                                           onOpenSetPasswordModal, // <-- YENİ EKLENDİ
                                           onOpenExpelModal,
                                           onOpenAddDriverModal,
                                           onOpenDeleteDriverModal
                                       }) {
    return (
        <section className="space-y-6">
            {/* Header Banner */}
            <div className="bg-gradient-to-r from-red-950/60 to-f1card p-6 rounded-2xl border border-red-900/30 flex justify-between items-center flex-wrap gap-4">
                <div>
                    <h2 className="text-2xl font-black italic">
                        STEFANO DOMENICALI <span className="text-f1red">FIA HQ</span>
                    </h2>
                    <p className="text-zinc-400 text-sm">Resmi F1 Yonetim Merkezi & Butce Denetim Paneli</p>
                </div>

                <div className="flex flex-wrap gap-2">
                    {/* Pilot Islemleri */}
                    <button
                        onClick={onOpenAddDriverModal}
                        className="bg-purple-600 hover:bg-purple-700 text-white font-bold py-2 px-3 rounded-xl text-xs transition flex items-center shadow-lg shadow-purple-900/20"
                    >
                        <i className="fa-solid fa-user-plus mr-1.5"></i> Pilot Ekle
                    </button>
                    <button
                        onClick={onOpenDeleteDriverModal}
                        className="bg-zinc-800 hover:bg-f1red border border-zinc-700 hover:border-f1red text-white font-bold py-2 px-3 rounded-xl text-xs transition flex items-center"
                    >
                        <i className="fa-solid fa-user-xmark mr-1.5"></i> Pilot Sil
                    </button>

                    <div className="border-l border-zinc-800 mx-1"></div>

                    {/* Takim Islemleri */}
                    <button
                        onClick={onOpenAddTeamModal}
                        className="bg-emerald-600 hover:bg-emerald-700 text-white font-bold py-2 px-3 rounded-xl text-xs transition flex items-center"
                    >
                        <i className="fa-solid fa-plus mr-1.5"></i> Takım Ekle
                    </button>
                    <button
                        onClick={onOpenAddBudgetModal}
                        className="bg-blue-600 hover:bg-blue-700 text-white font-bold py-2 px-3 rounded-xl text-xs transition flex items-center"
                    >
                        <i className="fa-solid fa-coins mr-1.5"></i> Bütçe Ekle
                    </button>
                    <button
                        onClick={onOpenFineModal}
                        className="bg-f1red hover:bg-red-700 text-white font-bold py-2 px-3 rounded-xl text-xs transition flex items-center"
                    >
                        <i className="fa-solid fa-gavel mr-1.5"></i> Ceza Kes
                    </button>
                </div>
            </div>

            {/* Takimlar Tablosu */}
            <div className="bg-f1card rounded-2xl border border-zinc-800 p-6">
                <h3 className="text-lg font-bold mb-4 flex items-center">
                    <i className="fa-solid fa-users-gear text-f1red mr-2"></i> Ligteki Takimlar & Patron Atamalari
                </h3>
                <div className="overflow-x-auto">
                    <table className="w-full text-left text-sm text-zinc-300">
                        <thead className="bg-zinc-900 text-zinc-400 uppercase text-xs">
                        <tr>
                            <th className="p-3">ID</th>
                            <th className="p-3">Takim Adi</th>
                            <th className="p-3">Mevcut Patron</th>
                            <th className="p-3">Butce ($)</th>
                            <th className="p-3 text-right">Aksiyon</th>
                        </tr>
                        </thead>
                        <tbody className="divide-y divide-zinc-800">
                        {teams.map((team) => (
                            <tr key={team.id} className="hover:bg-zinc-800/50">
                                <td className="p-3 font-mono font-bold text-zinc-500">#{team.id}</td>
                                <td className="p-3 font-bold text-white">{team.name}</td>
                                <td className="p-3 font-semibold">
                                    {team.teamPrincipal ? (
                                        team.teamPrincipal
                                    ) : (
                                        <span className="text-emerald-500 font-bold">Takim Patronu Yok!</span>
                                    )}
                                </td>
                                <td className="p-3 font-mono">
                                    ${team.budget ? team.budget.toLocaleString() : '0'}
                                </td>
                                <td className="p-3 text-right space-x-1">
                                    {/* Aksiyon Butonları */}
                                    <button
                                        onClick={() => onOpenAssignPrincipalModal(team)}
                                        className="bg-zinc-800 hover:bg-zinc-700 text-xs px-2.5 py-1.5 rounded border border-zinc-700 transition"
                                    >
                                        Patron Degistir
                                    </button>

                                    {/* 🔑 YENİ EKLENEN ŞİFRE ATA BUTONU */}
                                    <button
                                        onClick={() => onOpenSetPasswordModal(team)}
                                        className="bg-emerald-900/30 hover:bg-emerald-600 text-emerald-400 hover:text-white text-xs px-2.5 py-1.5 rounded border border-emerald-800/50 transition"
                                    >
                                        <i className="fa-solid fa-key mr-1"></i> Sifre Ata
                                    </button>

                                    <button
                                        onClick={() => onOpenExpelModal(team)}
                                        className="bg-red-600/20 hover:bg-red-600 text-red-400 hover:text-white text-xs font-bold px-2.5 py-1.5 rounded border border-red-800/50 transition"
                                    >
                                        <i className="fa-solid fa-trash-can mr-1"></i> Ihrac Et
                                    </button>
                                </td>
                            </tr>
                        ))}
                        </tbody>
                    </table>
                </div>
            </div>
        </section>
    );
}