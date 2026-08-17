import React from 'react';

export default function Toast({ toasts }) {
    if (!toasts || toasts.length === 0) return null;

    return (
        <div className="fixed top-5 left-5 z-50 flex flex-col space-y-3 pointer-events-none">
            {toasts.map((toast) => {
                const bgBorder =
                    toast.type === 'success'
                        ? 'bg-zinc-900/95 border-emerald-500/80 text-emerald-400 shadow-emerald-950/40'
                        : toast.type === 'info'
                            ? 'bg-zinc-900/95 border-blue-500/80 text-blue-400 shadow-blue-950/40'
                            : 'bg-zinc-900/95 border-red-500/80 text-red-400 shadow-red-950/40';

                const icon =
                    toast.type === 'success'
                        ? 'fa-circle-check'
                        : toast.type === 'info'
                            ? 'fa-circle-info'
                            : 'fa-circle-exclamation';

                return (
                    <div
                        key={toast.id}
                        className={`flex items-center space-x-3 px-4 py-3 rounded-xl border shadow-2xl backdrop-blur-md transition-all duration-300 pointer-events-auto min-w-[260px] ${bgBorder}`}
                    >
                        <i className={`fa-solid ${icon} text-lg`}></i>
                        <span className="text-xs font-bold text-white tracking-wide">{toast.message}</span>
                    </div>
                );
            })}
        </div>
    );
}