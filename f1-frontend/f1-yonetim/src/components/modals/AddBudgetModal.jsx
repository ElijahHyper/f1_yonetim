import React, { useState } from 'react';

export default function AddBudgetModal({ isOpen, onClose, teams, onSubmit }) {
    const [selectedTeamId, setSelectedTeamId] = useState('');
    const [amount, setAmount] = useState('');
    const [reason, setReason] = useState('');

    if (!isOpen) return null;

    const handleSubmit = (e) => {
        e.preventDefault();
        if (!selectedTeamId || !amount || !reason) return;
        onSubmit({ teamId: selectedTeamId, amount, reason });
        setAmount('');
        setReason('');
    };

    return (
        <div className="fixed inset-0 bg-black/75 backdrop-blur-md flex items-center justify-center p-4 z-50">
            <div className="bg-f1card p-6 rounded-2xl border border-zinc-700/60 shadow-2xl max-w-md w-full space-y-4">
                <div className="flex justify-between items-center border-b border-zinc-800 pb-3">
                    <h3 className="text-xl font-bold text-blue-400 flex items-center">
                        <i className="fa-solid fa-coins mr-2"></i> Takima Butce Ekle
                    </h3>
                    <button onClick={onClose} className="text-zinc-400 hover:text-white transition text-lg">
                        <i className="fa-solid fa-xmark"></i>
                    </button>
                </div>
                <form onSubmit={handleSubmit} className="space-y-4">
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">Takim Sec</label>
                        <select
                            value={selectedTeamId}
                            onChange={(e) => setSelectedTeamId(e.target.value)}
                            className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-blue-500"
                            required
                        >
                            <option value="">Takim Secin...</option>
                            {teams.map((t) => (
                                <option key={t.id} value={t.id}>
                                    {t.name}
                                </option>
                            ))}
                        </select>
                    </div>
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">Eklenen Miktar ($)</label>
                        <input
                            type="number"
                            value={amount}
                            onChange={(e) => setAmount(e.target.value)}
                            placeholder="Orn: 10000000"
                            className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-blue-500"
                            required
                        />
                    </div>
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">Ekleme Sebebi / Tesvik</label>
                        <input
                            type="text"
                            value={reason}
                            onChange={(e) => setReason(e.target.value)}
                            placeholder="Orn: Ruzgar Tuneli Destegi / Sponsorluk"
                            className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-blue-500"
                            required
                        />
                    </div>
                    <div className="flex justify-end space-x-2 pt-2">
                        <button
                            type="button"
                            onClick={onClose}
                            className="bg-zinc-800 hover:bg-zinc-700 text-zinc-300 px-4 py-2 rounded-xl text-sm transition"
                        >
                            Iptal
                        </button>
                        <button
                            type="submit"
                            className="bg-blue-600 hover:bg-blue-700 text-white px-4 py-2 rounded-xl text-sm font-bold transition shadow-lg shadow-blue-900/30"
                        >
                            Butceyi Ekle
                        </button>
                    </div>
                </form>
            </div>
        </div>
    );
}