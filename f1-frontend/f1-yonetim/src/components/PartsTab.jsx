import React from 'react';

const ALL_PART_TYPES = [
    'POWER_UNIT',
    'CHASSIS',
    'UNDERFLOOR',
    'FRONT_WING',
    'REAR_WING',
    'SIDEPODS',
    'SUSPENSION'
];

export default function PartsTab({ parts, onUpgradePart }) {
    return (
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
            {ALL_PART_TYPES.map((partType) => {
                const part = parts.find((p) => p.partType === partType);
                const level = part ? part.level : 1;
                const pts = part ? part.performancePoints.toFixed(1) : '50.0';
                const vName = part ? part.versionName : `${partType} v1`;

                return (
                    <div
                        key={partType}
                        className="bg-f1card p-5 rounded-2xl border border-zinc-800 hover:border-zinc-700 transition flex flex-col justify-between"
                    >
                        <div>
                            <div className="flex justify-between items-start mb-2">
                <span className="text-xs font-mono font-bold bg-zinc-800 px-2 py-1 rounded text-zinc-400">
                  {partType}
                </span>
                                <span className="text-xs font-bold bg-f1red/20 text-f1red px-2 py-1 rounded">
                  Lv. {level}
                </span>
                            </div>
                            <h4 className="text-lg font-bold text-white mb-1">{vName}</h4>
                            <p className="text-2xl font-black text-emerald-400 mb-4">
                                {pts} <span className="text-xs text-zinc-500 font-normal">GUC PUANI</span>
                            </p>
                        </div>
                        <button
                            onClick={() => onUpgradePart(partType)}
                            className="w-full bg-zinc-800 hover:bg-f1red text-white text-xs font-bold py-2.5 px-3 rounded-xl transition border border-zinc-700 hover:border-f1red flex items-center justify-center space-x-1"
                        >
                            <i className="fa-solid fa-microchip"></i>
                            <span>Gelistir (AR-GE)</span>
                        </button>
                    </div>
                );
            })}
        </div>
    );
}