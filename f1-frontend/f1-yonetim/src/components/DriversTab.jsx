import React, { useState } from 'react';
import TransferMarket from './TransferMarket';

export default function DriversTab({
                                       drivers,
                                       allDrivers,
                                       offerDriverId,
                                       setOfferDriverId,
                                       onSubmitOffer,
                                       onOpenFireDriverModal
                                   }) {
    const [offerSalary, setOfferSalary] = useState('');
    const [offerYears, setOfferYears] = useState('1');

    const handleOfferSubmit = (e) => {
        e.preventDefault();
        onSubmitOffer({
            driverId: offerDriverId,
            offeredSalary: offerSalary,
            contractYears: offerYears
        });
        setOfferSalary('');
    };

    const handleQuickSelect = (driverCode) => {
        setOfferDriverId(driverCode);
        const element = document.getElementById('offerFormCard');
        if (element) {
            element.scrollIntoView({ behavior: 'smooth' });
        }
    };

    return (
        <div className="space-y-6">
            {/* Mevcut Kadro */}
            <div className="bg-f1card p-6 rounded-2xl border border-zinc-800">
                <h3 className="text-lg font-bold mb-4 flex items-center">
                    <i className="fa-solid fa-user-check text-emerald-400 mr-2"></i> Takim Suruculeri (Koltuklar)
                </h3>
                <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                    {drivers.length === 0 ? (
                        <p className="text-zinc-500 text-sm italic col-span-2">
                            Takimda henuz onaylanmis surucu yok.
                        </p>
                    ) : (
                        drivers.map((driver) => (
                            <div
                                key={driver.id}
                                className="bg-zinc-900 p-4 rounded-xl border border-zinc-800 flex justify-between items-center"
                            >
                                <div>
                                    <div className="flex items-center space-x-2">
                                        <span className="text-lg font-bold text-white">{driver.name}</span>
                                        <span className="bg-zinc-800 text-xs px-2 py-0.5 rounded font-mono text-amber-400">
                      {driver.id}
                    </span>
                                    </div>
                                    <p className="text-xs text-zinc-400 mt-1">
                                        Rating: <b className="text-white">{driver.raceRating}</b> | Maas:{' '}
                                        <b className="text-emerald-400">
                                            ${driver.salary ? driver.salary.toLocaleString() : '0'}
                                        </b>{' '}
                                        | Sozlesme:{' '}
                                        <b className="text-indigo-400">
                                            {driver.contractYears ? `${driver.contractYears} Yil` : '---'}
                                        </b>
                                    </p>
                                </div>
                                <button
                                    onClick={() => onOpenFireDriverModal(driver)}
                                    className="bg-red-600/20 hover:bg-red-600 text-red-400 hover:text-white text-xs font-bold px-3 py-2 rounded-xl transition"
                                >
                                    Kov (Feshet)
                                </button>
                            </div>
                        ))
                    )}
                </div>
            </div>

            {/* Transfer Teklifi Formu */}
            <div id="offerFormCard" className="bg-f1card p-6 rounded-2xl border border-zinc-800">
                <h3 className="text-lg font-bold mb-4 flex items-center">
                    <i className="fa-solid fa-file-contract text-f1red mr-2"></i> Pilota Transfer Teklifi Yap
                </h3>
                <form onSubmit={handleOfferSubmit} className="grid grid-cols-1 sm:grid-cols-4 gap-4">
                    <input
                        type="text"
                        value={offerDriverId}
                        onChange={(e) => setOfferDriverId(e.target.value.toUpperCase())}
                        placeholder="Pilot Kisaltmasi (Orn: VER)"
                        className="bg-zinc-900 border border-zinc-700 p-3 rounded-xl uppercase focus:outline-none focus:border-f1red font-mono font-bold text-amber-400"
                    />
                    <input
                        type="number"
                        value={offerSalary}
                        onChange={(e) => setOfferSalary(e.target.value)}
                        placeholder="Yillik Maas ($)"
                        className="bg-zinc-900 border border-zinc-700 p-3 rounded-xl focus:outline-none focus:border-f1red text-white"
                    />
                    <select
                        value={offerYears}
                        onChange={(e) => setOfferYears(e.target.value)}
                        className="bg-zinc-900 border border-zinc-700 p-3 rounded-xl focus:outline-none focus:border-f1red text-white"
                    >
                        <option value="1">1 Yillik Sozlesme</option>
                        <option value="2">2 Yillik Sozlesme</option>
                        <option value="3">3 Yillik Sozlesme</option>
                        <option value="4">4 Yillik Sozlesme</option>
                        <option value="5">5 Yillik Sozlesme</option>
                        <option value="6">6 Yillik Sozlesme (Maks)</option>
                    </select>
                    <button
                        type="submit"
                        className="bg-f1red hover:bg-red-700 text-white font-bold py-3 px-4 rounded-xl transition shadow-lg shadow-red-900/30"
                    >
                        Teklif Gonder
                    </button>
                </form>
            </div>

            {/* Transfer Pazari Tablosu */}
            <TransferMarket drivers={allDrivers} onSelectDriver={handleQuickSelect} />
        </div>
    );
}