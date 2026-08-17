import React, { useState } from 'react';

export default function AddDriverModal({ isOpen, onClose, onSubmit }) {
    const [id, setId] = useState('');
    const [name, setName] = useState('');
    const [raceRating, setRaceRating] = useState('80');
    const [expectedSalary, setExpectedSalary] = useState('');

    if (!isOpen) return null;

    const handleSubmit = (e) => {
        e.preventDefault();
        if (!id || !name || !raceRating || !expectedSalary) return;
        onSubmit({
            id: id.toUpperCase().slice(0, 3),
            name,
            raceRating: parseInt(raceRating),
            expectedSalary: parseFloat(expectedSalary)
        });
        setId(''); setName(''); setRaceRating('80'); setExpectedSalary('');
    };

    return (
        <div className="fixed inset-0 bg-black/75 backdrop-blur-md flex items-center justify-center p-4 z-50">
            <div className="bg-f1card p-6 rounded-2xl border border-zinc-700/60 shadow-2xl max-w-md w-full space-y-4">
                <div className="flex justify-between items-center border-b border-zinc-800 pb-3">
                    <h3 className="text-xl font-bold text-purple-400 flex items-center">
                        <i className="fa-solid fa-helmet-safety mr-2"></i> Yeni Pilot Ekle
                    </h3>
                    <button onClick={onClose} className="text-zinc-400 hover:text-white transition text-lg">
                        <i className="fa-solid fa-xmark"></i>
                    </button>
                </div>
                <form onSubmit={handleSubmit} className="space-y-4">
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">Pilot Kodu (3 Harf)</label>
                        <input type="text" value={id} onChange={(e) => setId(e.target.value.toUpperCase().slice(0, 3))} maxLength="3" className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-purple-500 font-mono font-bold" required />
                    </div>
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">Pilot Adı Soyadı</label>
                        <input type="text" value={name} onChange={(e) => setName(e.target.value)} className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-purple-500" required />
                    </div>
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">Yarış Yeteneği (1-99)</label>
                        <input type="number" value={raceRating} onChange={(e) => setRaceRating(e.target.value)} min="1" max="99" className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-purple-500" required />
                    </div>
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">Beklenen Maaş ($)</label>
                        <input type="number" value={expectedSalary} onChange={(e) => setExpectedSalary(e.target.value)} min="0" className="w-full bg-zinc-900 border border-zinc-700 p-2.5 rounded-xl text-sm text-white focus:outline-none focus:border-purple-500" required />
                    </div>
                    <div className="flex justify-end space-x-2 pt-2">
                        <button type="button" onClick={onClose} className="bg-zinc-800 hover:bg-zinc-700 text-zinc-300 px-4 py-2 rounded-xl text-sm transition">İptal</button>
                        <button type="submit" className="bg-purple-600 hover:bg-purple-700 text-white px-4 py-2 rounded-xl text-sm font-bold transition shadow-lg shadow-purple-900/30">Havuz'a Ekle</button>
                    </div>
                </form>
            </div>
        </div>
    );
}