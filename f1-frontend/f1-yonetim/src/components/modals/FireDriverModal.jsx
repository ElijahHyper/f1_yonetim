import React from 'react';

export default function FireDriverModal({ isOpen, onClose, targetDriver, onConfirm }) {
    if (!isOpen || !targetDriver) return null;

    return (
        <div className="fixed inset-0 bg-black/75 backdrop-blur-md flex items-center justify-center p-4 z-50">
            <div className="bg-f1card p-6 rounded-2xl border border-zinc-700/60 shadow-2xl max-w-md w-full space-y-4">
                <div className="flex justify-between items-center border-b border-zinc-800 pb-3">
                    <h3 className="text-xl font-bold text-red-500 flex items-center">
                        <i className="fa-solid fa-user-slash mr-2"></i> Sozlesme Fesih Onayi
                    </h3>
                    <button onClick={onClose} className="text-zinc-400 hover:text-white transition text-lg">
                        <i className="fa-solid fa-xmark"></i>
                    </button>
                </div>
                <p className="text-sm font-medium text-zinc-300 bg-zinc-900/80 p-4 rounded-xl border border-zinc-800 leading-relaxed">
                    <b className="text-white">{targetDriver.name}</b> ile sozlesmeyi tek tarafli feshetmek istediginize emin misiniz?{' '}
                    <br />
                    <span className="text-xs text-zinc-400 mt-1 block">(Fesih tazminati butcenizden dusulecektir)</span>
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
                        className="bg-f1red hover:bg-red-700 text-white px-4 py-2 rounded-xl text-sm font-bold transition shadow-lg shadow-red-900/30 flex items-center"
                    >
                        <i className="fa-solid fa-triangle-exclamation mr-1.5"></i> Sozlesmeyi Feshet
                    </button>
                </div>
            </div>
        </div>
    );
}