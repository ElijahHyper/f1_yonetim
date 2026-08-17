import React, { useState } from 'react';

export default function DeleteDriverModal({ isOpen, onClose, drivers, onSubmit }) {
    const [selectedDriverId, setSelectedDriverId] = useState('');

    if (!isOpen) return null;

    const handleSubmit = (e) => {
        e.preventDefault();
        if (!selectedDriverId) return;
        onSubmit(selectedDriverId);
        setSelectedDriverId('');
    };

    return (
        <div className="fixed inset-0 bg-black/75 backdrop-blur-md flex items-center justify-center p-4 z-50">
            <div className="bg-f1card p-6 rounded-2xl border border-zinc-700/60 shadow-2xl max-w-md w-full space-y-4">
                <div className="flex justify-between items-center border-b border-zinc-800 pb-3">
                    <h3 className="text-xl font-bold text-red-500 flex items-center">
                        <i className="fa-solid fa-user-xmark mr-2"></i> Sistemden Pilot Sil
                    </h3>
                    <button onClick={onClose} className="text-zinc-400 hover:text-white transition text-lg">
                        <i className="fa-solid fa-xmark"></i>
                    </button>
                </div>
                <form onSubmit={handleSubmit} className="space-y-4">
                    <div>
                        <label className="block text-xs font-bold text-zinc-400 mb-1">Silinecek Pilotu Seçin</label>
                        <select
                            value={selectedDriverId}
                            onChange={(e) => setSelectedDriverId(e.target.value)}
                            className="w-full bg-zinc-900 border border-zinc-700 p-3 rounded-xl text-sm text-white focus:outline-none focus:border-red-500"
                            required
                        >
                            <option value="">Pilot Seçin...</option>
                            {drivers.map((d) => (
                                <option key={d.id} value={d.id}>
                                    {d.name} ({d.id})
                                </option>
                            ))}
                        </select>
                    </div>
                    <div className="flex justify-end space-x-2 pt-2">
                        <button type="button" onClick={onClose} className="bg-zinc-800 hover:bg-zinc-700 text-zinc-300 px-4 py-2 rounded-xl text-sm transition">İptal</button>
                        <button type="submit" className="bg-f1red hover:bg-red-700 text-white px-4 py-2 rounded-xl text-sm font-bold transition shadow-lg shadow-red-900/30">Pilotu Tamamen Sil</button>
                    </div>
                </form>
            </div>
        </div>
    );
}