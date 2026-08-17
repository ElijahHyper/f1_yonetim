import React, { useState } from 'react';

export default function SetPasswordModal({ isOpen, onClose, targetTeam, onSubmit }) {
    const [password, setPassword] = useState('');

    if (!isOpen || !targetTeam) return null;

    const handleSubmit = (e) => {
        e.preventDefault();
        if (!password.trim()) return;

        onSubmit({ teamId: targetTeam.id, password });
        setPassword('');
    };

    return (
        <div className="fixed inset-0 bg-black/75 backdrop-blur-md flex items-center justify-center p-4 z-50">
            <div className="bg-f1card p-6 rounded-2xl border border-zinc-700/60 shadow-2xl max-w-md w-full space-y-4">
                <div className="flex justify-between items-center border-b border-zinc-800 pb-3">
                    <h3 className="text-xl font-bold text-emerald-400 flex items-center">
                        <i className="fa-solid fa-key mr-2"></i> Şifre Ata / Sıfırla
                    </h3>
                    <button onClick={onClose} className="text-zinc-400 hover:text-white transition text-lg">
                        <i className="fa-solid fa-xmark"></i>
                    </button>
                </div>

                <p className="text-sm font-bold text-zinc-300 bg-zinc-900/80 p-3 rounded-xl border border-zinc-800">
                    <i className="fa-solid fa-shield-halved text-emerald-400 mr-2"></i> Hedef Takım:{' '}
                    <span className="text-white">{targetTeam.name}</span> <br/>
                    <span className="text-xs text-zinc-500 font-normal mt-1 block">
                        Mevcut Patron: {targetTeam.teamPrincipal || 'Bilinmiyor'}
                    </span>
                </p>

                <form onSubmit={handleSubmit} className="space-y-4">
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">
                            Yeni Giriş Şifresi
                        </label>
                        <input
                            type="text"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            placeholder="Örn: 123456"
                            className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-emerald-500"
                            required
                        />
                    </div>
                    <div className="flex justify-end space-x-2 pt-2">
                        <button
                            type="button"
                            onClick={onClose}
                            className="bg-zinc-800 hover:bg-zinc-700 text-zinc-300 px-4 py-2 rounded-xl text-sm transition"
                        >
                            İptal
                        </button>
                        <button
                            type="submit"
                            className="bg-emerald-600 hover:bg-emerald-700 text-white px-4 py-2 rounded-xl text-sm font-bold transition shadow-lg shadow-emerald-900/30"
                        >
                            Şifreyi Kaydet
                        </button>
                    </div>
                </form>
            </div>
        </div>
    );
}