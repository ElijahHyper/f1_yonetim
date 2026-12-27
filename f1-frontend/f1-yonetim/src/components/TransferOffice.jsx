import React from 'react';

export default function TransferOffice({
    transferQueue = [],
    releaseStack = [],
    onProcessTransfer,
    onUndoRelease,
    onRefresh
}) {
    // Milisaniyeyi 00:00:00 bicimine cevirir
    const formatTime = (ms) => {
        if (!ms) return '-';
        return new Date(ms).toLocaleTimeString('tr-TR', { hour: '2-digit', minute: '2-digit', second: '2-digit' });
    };

    return (
        <section className="space-y-6 mt-6">
            <div className="bg-f1card rounded-2xl border border-zinc-800 p-6">
                <div className="flex justify-between items-center flex-wrap gap-3 mb-4">
                    <h3 className="text-lg font-bold flex items-center">
                        <i className="fa-solid fa-inbox text-f1red mr-2"></i> Transfer Ofisi
                    </h3>
                    <button
                        onClick={onRefresh}
                        className="bg-zinc-800 hover:bg-zinc-700 text-xs px-3 py-2 rounded-xl border border-zinc-700 transition font-bold"
                    >
                        <i className="fa-solid fa-rotate mr-1.5"></i> Yenile
                    </button>
                </div>

                <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
                    {/* Bekleyen Teklifler */}
                    <div className="bg-zinc-900/60 rounded-xl border border-zinc-800 p-4">
                        <div className="flex justify-between items-center mb-3">
                            <h4 className="font-bold text-sm uppercase text-zinc-400">
                                <i className="fa-solid fa-list-ol text-f1red mr-1.5"></i> Bekleyen Teklifler
                            </h4>
                            <button
                                onClick={onProcessTransfer}
                                disabled={transferQueue.length === 0}
                                className="bg-emerald-600 hover:bg-emerald-700 disabled:opacity-40 disabled:cursor-not-allowed text-white font-bold py-1.5 px-3 rounded-lg text-xs transition"
                            >
                                <i className="fa-solid fa-play mr-1.5"></i> Siradakini Isle
                            </button>
                        </div>

                        {transferQueue.length === 0 ? (
                            <p className="text-zinc-500 text-sm">Kuyrukta bekleyen teklif yok.</p>
                        ) : (
                            <ul className="space-y-2">
                                {transferQueue.map((req, index) => (
                                    <li
                                        key={index}
                                        className={`p-3 rounded-lg text-sm flex justify-between items-center gap-2 ${
                                            index === 0
                                                ? 'bg-red-950/40 border border-red-700/60'
                                                : 'bg-zinc-900 border border-zinc-800'
                                        }`}
                                    >
                                        <div>
                                            <span className="font-mono font-bold text-white">{index + 1}. {req.driverId}</span>
                                            <span className="text-zinc-400"> → {req.teamName}</span>
                                        </div>
                                        <div className="text-right text-xs text-zinc-400 font-mono">
                                            <div>
                                                {req.offer
                                                    ? `$${Number(req.offer.offeredSalary).toLocaleString()} / ${req.offer.contractYears} yil`
                                                    : '-'}
                                            </div>
                                            <div>{formatTime(req.requestTime)}</div>
                                        </div>
                                    </li>
                                ))}
                            </ul>
                        )}
                    </div>

                    {/* Son Kovmalar */}
                    <div className="bg-zinc-900/60 rounded-xl border border-zinc-800 p-4">
                        <div className="flex justify-between items-center mb-3">
                            <h4 className="font-bold text-sm uppercase text-zinc-400">
                                <i className="fa-solid fa-clock-rotate-left text-f1red mr-1.5"></i> Son Kovmalar
                            </h4>
                            <button
                                onClick={onUndoRelease}
                                disabled={releaseStack.length === 0}
                                className="bg-f1red hover:bg-red-700 disabled:opacity-40 disabled:cursor-not-allowed text-white font-bold py-1.5 px-3 rounded-lg text-xs transition"
                            >
                                <i className="fa-solid fa-rotate-left mr-1.5"></i> Sonuncuyu Geri Al
                            </button>
                        </div>

                        {releaseStack.length === 0 ? (
                            <p className="text-zinc-500 text-sm">Kovma kaydi yok.</p>
                        ) : (
                            <ul className="space-y-2">
                                {releaseStack.map((rec, index) => (
                                    <li
                                        key={index}
                                        className={`p-3 rounded-lg text-sm flex justify-between items-center gap-2 ${
                                            index === 0
                                                ? 'bg-red-950/40 border border-red-700/60'
                                                : 'bg-zinc-900 border border-zinc-800'
                                        }`}
                                    >
                                        <div>
                                            <span className="font-mono font-bold text-white">{rec.driverId}</span>
                                            <span className="text-zinc-400"> ← {rec.teamName}</span>
                                        </div>
                                        <div className="text-right text-xs text-zinc-400 font-mono">
                                            <div>Tazminat: ${Number(rec.severancePay).toLocaleString()}</div>
                                            <div>{formatTime(rec.releaseTime)}</div>
                                        </div>
                                    </li>
                                ))}
                            </ul>
                        )}
                    </div>
                </div>
            </div>
        </section>
    );
}
