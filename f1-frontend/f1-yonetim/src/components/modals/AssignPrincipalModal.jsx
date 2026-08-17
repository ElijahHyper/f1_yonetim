import React, { useState } from 'react';

export default function AssignPrincipalModal({ isOpen, onClose, targetTeam, onSubmit }) {
    const [principalName, setPrincipalName] = useState('');
    const [password, setPassword] = useState('');

    if (!isOpen || !targetTeam) return null;

    const handleSubmit = (e) => {
        e.preventDefault();
        if (!principalName.trim() || !password.trim()) return;

        // onSubmit'e şifreyi de gonderiyoruz
        onSubmit({ teamId: targetTeam.id, principalName, password });
        setPrincipalName('');
        setPassword('');
    };

    return (
        <div className="fixed inset-0 bg-black/75 backdrop-blur-md flex items-center justify-center p-4 z-50">
            <div className="bg-f1card p-6 rounded-2xl border border-zinc-700/60 shadow-2xl max-w-md w-full space-y-4">
                <div className="flex justify-between items-center border-b border-zinc-800 pb-3">
                    <h3 className="text-xl font-bold text-amber-400 flex items-center">
                        <i className="fa-solid fa-user-tie mr-2"></i> Takim Patronu Atama
                    </h3>
                    <button onClick={onClose} className="text-zinc-400 hover:text-white transition text-lg">
                        <i className="fa-solid fa-xmark"></i>
                    </button>
                </div>
                <p className="text-sm font-bold text-zinc-300 bg-zinc-900/80 p-3 rounded-xl border border-zinc-800">
                    <i className="fa-solid fa-shield-halved text-amber-400 mr-2"></i> Hedef Takim:{' '}
                    <span className="text-white">{targetTeam.name}</span>
                </p>
                <form onSubmit={handleSubmit} className="space-y-4">
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">
                            Yeni Patron Adi ve Soyadi
                        </label>
                        <input
                            type="text"
                            value={principalName}
                            onChange={(e) => setPrincipalName(e.target.value)}
                            placeholder="Orn: Fred Vasseur"
                            className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-amber-500"
                            required
                        />
                    </div>
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">
                            Patron Giriş Şifresi
                        </label>
                        <input
                            type="text"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            placeholder="Orn: 123456"
                            className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-amber-500"
                            required
                        />
                        <p className="text-[10px] text-zinc-500 mt-1">* Bu şifre patronun sisteme giriş yapabilmesi için gereklidir.</p>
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
                            className="bg-amber-600 hover:bg-amber-700 text-white px-4 py-2 rounded-xl text-sm font-bold transition shadow-lg shadow-amber-900/30"
                        >
                            Patronu Ata
                        </button>
                    </div>
                </form>
            </div>
        </div>
    );
}