import React from 'react';

export default function ExpelTeamModal({ isOpen, onClose, targetTeam, onConfirm }) {
    if (!isOpen || !targetTeam) return null;

    return (
        <div className="fixed inset-0 bg-black/75 backdrop-blur-md flex items-center justify-center p-4 z-50">
            <div className="bg-f1card p-6 rounded-2xl border border-zinc-700/60 shadow-2xl max-w-md w-full space-y-4">
                <div className="flex justify-between items-center border-b border-zinc-800 pb-3">
                    <h3 className="text-xl font-bold text-red-500 flex items-center">
                        <i className="fa-solid fa-triangle-exclamation mr-2"></i> Takim Ihrac Onayi
                    </h3>
                    <button onClick={onClose} className="text-zinc-400 hover:text-white transition text-lg">
                        <i className="fa-solid fa-xmark"></i>
                    </button>
                </div>

                <p className="text-sm font-medium text-zinc-300 bg-zinc-900/80 p-4 rounded-xl border border-zinc-800 leading-relaxed">
                    <b className="text-white text-base">{targetTeam.name}</b> takimini ligden kalici olarak ihrac etmek istediginize emin misiniz? <br />
                    <span className="text-xs text-red-400 mt-2 block font-semibold">
            (Bu islem geri alinamaz. Takima ait tum veriler, suruculer ve AR-GE parcalari silinir!)
          </span>
                </p>

                <div className="flex justify-end space-x-2 pt-2">
                    <button
                        onClick={onClose}
                        className="bg-zinc-800 hover:bg-zinc-700 text-zinc-300 px-4 py-2 rounded-xl text-sm transition font-semibold"
                    >
                        Iptal
                    </button>
                    <button
                        onClick={onConfirm}
                        className="bg-red-600 hover:bg-red-700 text-white px-4 py-2 rounded-xl text-sm font-bold transition shadow-lg shadow-red-900/30 flex items-center"
                    >
                        <i className="fa-solid fa-trash-can mr-1.5"></i> Evet, Ihrac Et
                    </button>
                </div>
            </div>
        </div>
    );
}