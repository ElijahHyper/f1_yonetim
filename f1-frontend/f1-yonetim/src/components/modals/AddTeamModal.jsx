import React, { useState } from 'react';

export default function AddTeamModal({ isOpen, onClose, onSubmit }) {
    const [name, setName] = useState('');
    const [budget, setBudget] = useState('215000000');
    const [hqLocation, setHqLocation] = useState('');
    const [hasError, setHasError] = useState(false);

    if (!isOpen) return null;

    const handleSubmit = (e) => {
        e.preventDefault();
        const parsedBudget = parseFloat(budget) || 215000000;

        if (parsedBudget > 215000000) {
            setHasError(true);
            return;
        }

        setHasError(false);
        onSubmit({ name, budget: parsedBudget, hqLocation });
        setName('');
        setBudget('215000000');
        setHqLocation('');
    };

    return (
        <div className="fixed inset-0 bg-black/75 backdrop-blur-md flex items-center justify-center p-4 z-50">
            <div className="bg-f1card p-6 rounded-2xl border border-zinc-700/60 shadow-2xl max-w-md w-full space-y-4">
                <div className="flex justify-between items-center border-b border-zinc-800 pb-3">
                    <h3 className="text-xl font-bold text-emerald-400 flex items-center">
                        <i className="fa-solid fa-flag-checkered mr-2"></i> Yeni F1 Takimi Ekle
                    </h3>
                    <button onClick={onClose} className="text-zinc-400 hover:text-white transition text-lg">
                        <i className="fa-solid fa-xmark"></i>
                    </button>
                </div>
                <form onSubmit={handleSubmit} className="space-y-4">
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">Takim Adi</label>
                        <input
                            type="text"
                            value={name}
                            onChange={(e) => setName(e.target.value)}
                            placeholder="Orn: Porsche F1 Team"
                            className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-emerald-500"
                            required
                        />
                    </div>
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">
                            Baslangic Butcesi ($) [Maks: 215.000.000]
                        </label>
                        <input
                            type="number"
                            value={budget}
                            onChange={(e) => {
                                setBudget(e.target.value);
                                setHasError(false);
                            }}
                            max="215000000"
                            className={`w-full bg-zinc-900 border p-2.5 rounded-xl text-sm text-white focus:outline-none transition-colors ${
                                hasError ? 'border-red-500 ring-1 ring-red-500' : 'border-zinc-700 focus:border-emerald-500'
                            }`}
                        />
                        {hasError && (
                            <p className="text-xs text-red-500 font-semibold mt-1.5 flex items-center">
                                <i className="fa-solid fa-circle-exclamation mr-1.5"></i> Butce $215.000.000 ($215M Budget Cap) sinirini asamaz!
                            </p>
                        )}
                    </div>
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">Merkez / HQ Konumu</label>
                        <input
                            type="text"
                            value={hqLocation}
                            onChange={(e) => setHqLocation(e.target.value)}
                            placeholder="Orn: Stuttgart, Germany"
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
                            Iptal
                        </button>
                        <button
                            type="submit"
                            className="bg-emerald-600 hover:bg-emerald-700 text-white px-4 py-2 rounded-xl text-sm font-bold transition shadow-lg shadow-emerald-900/30"
                        >
                            Takimi Kaydet
                        </button>
                    </div>
                </form>
            </div>
        </div>
    );
}