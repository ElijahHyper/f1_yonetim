import React, { useState } from 'react';
import PartsTab from './PartsTab';
import DriversTab from './DriversTab';

export default function PrincipalDashboard({
                                               teamData,
                                               allDrivers,
                                               offerDriverId,
                                               setOfferDriverId,
                                               onUpgradePart,
                                               onSubmitOffer,
                                               onOpenFireDriverModal
                                           }) {
    const [activeTab, setActiveTab] = useState('partsTab');

    if (!teamData) return null;

    const budget = teamData.budget || 0;
    const maxBudget = 215000000;
    const percentage = Math.max(0, Math.min(100, (budget / maxBudget) * 100));

    let pBarColor = 'bg-emerald-500';
    if (percentage < 20) pBarColor = 'bg-red-600';
    else if (percentage < 50) pBarColor = 'bg-amber-500';

    return (
        <section className="space-y-6">
            {/* Header Banner */}
            <div className="bg-f1card p-6 rounded-2xl border border-zinc-800 flex flex-col md:flex-row justify-between md:items-center gap-4">
                <div>
                    <div className="flex items-center space-x-3 mb-1">
                        <h2 className="text-3xl font-black italic text-white">{teamData.name}</h2>
                        <span className="bg-zinc-800 text-zinc-300 text-xs px-2.5 py-1 rounded-md border border-zinc-700">
              Patron: {teamData.teamPrincipal || 'Atanmadi'}
            </span>
                    </div>
                    <p className="text-zinc-400 text-sm">
                        <i className="fa-solid fa-location-dot mr-1"></i> {teamData.hqLocation}
                    </p>
                </div>

                {/* Butce Progress Bar */}
                <div className="bg-zinc-900/80 p-4 rounded-xl border border-zinc-800 min-w-[280px]">
                    <div className="flex justify-between text-xs font-bold mb-1">
                        <span className="text-zinc-400 uppercase">Kalan Butce Cap</span>
                        <span className="text-emerald-400">${budget.toLocaleString()}</span>
                    </div>
                    <div className="w-full bg-zinc-800 rounded-full h-3 overflow-hidden">
                        <div
                            className={`${pBarColor} h-3 rounded-full transition-all duration-500`}
                            style={{ width: `${percentage}%` }}
                        ></div>
                    </div>
                </div>
            </div>

            {/* TAB MENU */}
            <div className="flex space-x-2 border-b border-zinc-800 pb-2">
                <button
                    onClick={() => setActiveTab('partsTab')}
                    className={`px-4 py-2 font-bold text-sm rounded-lg transition ${
                        activeTab === 'partsTab'
                            ? 'bg-f1red text-white'
                            : 'bg-zinc-800 text-zinc-400 hover:text-white'
                    }`}
                >
                    <i className="fa-solid fa-wrench mr-2"></i> AR-GE & Arac Parcalari
                </button>
                <button
                    onClick={() => setActiveTab('driversTab')}
                    className={`px-4 py-2 font-bold text-sm rounded-lg transition ${
                        activeTab === 'driversTab'
                            ? 'bg-f1red text-white'
                            : 'bg-zinc-800 text-zinc-400 hover:text-white'
                    }`}
                >
                    <i className="fa-solid fa-helmet-safety mr-2"></i> Suruculer & Transfer
                </button>
            </div>

            {/* TAB ICERIKLERI */}
            {activeTab === 'partsTab' ? (
                <PartsTab parts={teamData.parts || []} onUpgradePart={onUpgradePart} />
            ) : (
                <DriversTab
                    drivers={teamData.drivers || []}
                    allDrivers={allDrivers}
                    offerDriverId={offerDriverId}
                    setOfferDriverId={setOfferDriverId}
                    onSubmitOffer={onSubmitOffer}
                    onOpenFireDriverModal={onOpenFireDriverModal}
                />
            )}
        </section>
    );
}