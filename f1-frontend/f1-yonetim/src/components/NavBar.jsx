import React from 'react';

export default function Navbar({ currentUser, onLogout, onGoHome }) {
    return (
        <header className="bg-black/80 border-b border-red-600/30 backdrop-blur px-6 py-4 flex justify-between items-center sticky top-0 z-40">
            <div className="flex items-center space-x-3 cursor-pointer" onClick={onGoHome}>
        <span className="bg-f1red text-white text-xs font-black italic px-2 py-1 rounded tracking-tighter">
          F1 2026
        </span>
                <h1 className="text-xl font-bold tracking-wider">
                    MANAGER <span className="text-f1red">PORTAL</span>
                </h1>
            </div>

            {currentUser && (
                <div className="flex items-center space-x-4">
          <span className="text-sm font-medium bg-zinc-800 px-3 py-1.5 rounded-full border border-zinc-700">
            {currentUser.info}
          </span>
                    <button
                        onClick={onLogout}
                        className="text-xs bg-red-600/20 hover:bg-f1red text-red-400 hover:text-white px-3 py-1.5 rounded transition"
                    >
                        <i className="fa-solid fa-right-from-bracket mr-1"></i> Cikis Yap
                    </button>
                </div>
            )}
        </header>
    );
}