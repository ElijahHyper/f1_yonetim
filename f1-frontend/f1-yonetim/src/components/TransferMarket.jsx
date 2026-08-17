import React, { useState } from 'react';

export default function TransferMarket({ drivers, onSelectDriver }) {
    const [searchQuery, setSearchQuery] = useState('');

    const filteredDrivers = drivers.filter(
        (d) =>
            d.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
            d.id.toLowerCase().includes(searchQuery.toLowerCase())
    );

    return (
        <div className="bg-f1card p-6 rounded-2xl border border-zinc-800 space-y-4">
            <div className="flex flex-col sm:flex-row justify-between sm:items-center gap-3">
                <h3 className="text-lg font-bold flex items-center">
                    <i className="fa-solid fa-users text-blue-400 mr-2"></i> Transfer Pazari & Tum Pilotlar Havuzu
                </h3>
                <input
                    type="text"
                    value={searchQuery}
                    onChange={(e) => setSearchQuery(e.target.value)}
                    placeholder="Pilot Ara (Isim veya Kod)..."
                    className="bg-zinc-900 border border-zinc-700 px-3.5 py-2 rounded-xl text-xs text-white focus:outline-none focus:border-f1red w-full sm:w-64"
                />
            </div>

            <div className="overflow-x-auto max-h-[500px] overflow-y-auto rounded-xl border border-zinc-800/80">
                <table className="w-full text-left text-xs text-zinc-300">
                    <thead className="bg-zinc-900 text-zinc-400 uppercase text-[11px] sticky top-0 z-10 border-b border-zinc-800">
                    <tr>
                        <th className="p-3">Kod</th>
                        <th className="p-3">Pilot Adi</th>
                        <th className="p-3">Rating</th>
                        <th className="p-3">Durum / Takim</th>
                        <th className="p-3">Beklenen / Mevcut Maas</th>
                        <th className="p-3">Sozlesme</th>
                        <th class="p-3">Bonservis Tazminati (%25)</th>
                        <th className="p-3 text-right">Aksiyon</th>
                    </tr>
                    </thead>
                    <tbody className="divide-y divide-zinc-800/60 bg-zinc-900/30">
                    {filteredDrivers.map((driver) => {
                        const isFreeAgent = !driver.team || driver.team === 'Free Agent';
                        const teamName = typeof driver.team === 'object' ? driver.team.name : driver.team;

                        let buyoutFee = 0;
                        if (!isFreeAgent && driver.salary && driver.contractYears) {
                            buyoutFee = (driver.salary * driver.contractYears) / 4.0;
                        }

                        return (
                            <tr key={driver.id} className="hover:bg-zinc-800/40 transition-colors">
                                <td className="p-3 font-mono font-bold text-amber-400">{driver.id}</td>
                                <td className="p-3 font-bold text-white">{driver.name}</td>
                                <td className="p-3">
                    <span className="bg-zinc-800 text-zinc-200 px-2 py-0.5 rounded font-mono font-bold border border-zinc-700">
                      {driver.raceRating}
                    </span>
                                </td>
                                <td className="p-3">
                                    {isFreeAgent ? (
                                        <span className="bg-emerald-500/10 text-emerald-400 border border-emerald-500/30 text-[10px] px-2 py-0.5 rounded-md font-bold">
                        Free Agent
                      </span>
                                    ) : (
                                        <span className="bg-blue-500/10 text-blue-400 border border-blue-500/30 text-[10px] px-2 py-0.5 rounded-md font-bold">
                        {teamName}
                      </span>
                                    )}
                                </td>
                                <td className="p-3">
                                    {isFreeAgent ? (
                                        <>
                        <span className="text-amber-400 font-mono font-bold">
                          ${driver.expectedSalary ? driver.expectedSalary.toLocaleString() : '0'}
                        </span>{' '}
                                            <span className="text-[10px] text-zinc-500">(Istenecek)</span>
                                        </>
                                    ) : (
                                        <>
                        <span className="text-emerald-400 font-mono font-bold">
                          ${driver.salary ? driver.salary.toLocaleString() : '0'}
                        </span>{' '}
                                            <span className="text-[10px] text-zinc-500">(Mevcut)</span>
                                        </>
                                    )}
                                </td>
                                <td className="p-3">
                                    {isFreeAgent ? (
                                        <span className="text-zinc-500 italic">Yok</span>
                                    ) : (
                                        <span className="text-indigo-400 font-bold">{driver.contractYears || 0} Yil Kalan</span>
                                    )}
                                </td>
                                <td className="p-3">
                                    {buyoutFee > 0 ? (
                                        <span className="text-red-400 font-mono font-bold">${buyoutFee.toLocaleString()}</span>
                                    ) : (
                                        <span className="text-zinc-500 italic">$0 (Bonservissiz)</span>
                                    )}
                                </td>
                                <td className="p-3 text-right">
                                    <button
                                        onClick={() => onSelectDriver(driver.id)}
                                        className="bg-f1red/20 hover:bg-f1red text-red-400 hover:text-white border border-red-800/50 text-xs font-bold px-3 py-1.5 rounded-lg transition"
                                    >
                                        Teklif Et
                                    </button>
                                </td>
                            </tr>
                        );
                    })}
                    </tbody>
                </table>
            </div>
        </div>
    );
}