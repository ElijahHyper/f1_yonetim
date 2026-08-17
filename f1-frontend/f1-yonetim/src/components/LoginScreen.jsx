import React, { useState } from 'react';

export default function LoginScreen({ teams, onLoginAdmin, onLoginPrincipal }) {
    // Takım Patronu State'leri
    const [selectedTeamId, setSelectedTeamId] = useState('');
    const [principalPassword, setPrincipalPassword] = useState('');
    const [hasPrincipalError, setHasPrincipalError] = useState(false);

    // Admin State'leri
    const [adminPassword, setAdminPassword] = useState('');
    const [hasAdminError, setHasAdminError] = useState(false);

    const handlePrincipalLogin = (e) => {
        e.preventDefault();
        if (!selectedTeamId || !principalPassword) {
            setHasPrincipalError(true);
            return;
        }
        setHasPrincipalError(false);
        // Yeni sisteme göre hem id hem şifre yolluyoruz
        onLoginPrincipal(selectedTeamId, principalPassword);
    };

    const handleAdminLogin = (e) => {
        e.preventDefault();
        if (!adminPassword) {
            setHasAdminError(true);
            return;
        }
        setHasAdminError(false);
        // Yeni sisteme göre şifre yolluyoruz
        onLoginAdmin(adminPassword);
    };

    const handleSelectChange = (e) => {
        setSelectedTeamId(e.target.value);
        if (e.target.value && principalPassword) {
            setHasPrincipalError(false);
        }
    };

    return (
        <section className="flex flex-col items-center justify-center min-h-[75vh]">
            <div className="bg-f1card p-8 rounded-2xl border border-zinc-800 shadow-2xl max-w-md w-full text-center">
                <i className="fa-solid fa-flag-checkered text-f1red text-5xl mb-4"></i>
                <h2 className="text-2xl font-black italic tracking-wide mb-2">SİSTEME GİRİŞ YAP</h2>
                <p className="text-zinc-400 text-sm mb-6">Yönetmek istediğiniz yetki seviyesini seçin.</p>

                {/* Admin Girişi Formu */}
                <form onSubmit={handleAdminLogin} className="text-left mb-4">
                    <label className="block text-xs font-semibold text-zinc-400 mb-2 uppercase">
                        FIA Admin Girişi
                    </label>
                    <input
                        type="password"
                        value={adminPassword}
                        onChange={(e) => {
                            setAdminPassword(e.target.value);
                            if (e.target.value) setHasAdminError(false);
                        }}
                        placeholder="Şifre Giriniz"
                        className={`w-full bg-zinc-900 border text-white p-3 rounded-xl mb-2 focus:outline-none transition-colors duration-200 ${
                            hasAdminError ? 'border-red-500 ring-1 ring-red-500' : 'border-zinc-700 focus:border-f1red'
                        }`}
                    />
                    {hasAdminError && (
                        <p className="text-xs text-red-500 font-semibold mb-2 flex items-center transition-all duration-200">
                            <i className="fa-solid fa-circle-exclamation mr-1.5"></i> Lütfen admin şifresini girin!
                        </p>
                    )}
                    <button
                        type="submit"
                        className="w-full bg-f1red hover:bg-red-700 text-white font-bold py-3 px-4 rounded-xl transition flex items-center justify-center space-x-2 shadow-lg shadow-red-900/30"
                    >
                        <i className="fa-solid fa-crown"></i>
                        <span>Stefano Domenicali (FIA Admin) Girişi</span>
                    </button>
                </form>

                {/* Ayırıcı */}
                <div className="relative flex py-3 items-center">
                    <div className="flex-grow border-t border-zinc-800"></div>
                    <span className="flex-shrink mx-4 text-zinc-500 text-xs font-bold uppercase">veya</span>
                    <div className="flex-grow border-t border-zinc-800"></div>
                </div>

                {/* Takım Patronu Girişi Formu */}
                <form onSubmit={handlePrincipalLogin} className="mt-4 text-left">
                    <label className="block text-xs font-semibold text-zinc-400 mb-2 uppercase">
                        Takım Patronu Girişi
                    </label>

                    <select
                        value={selectedTeamId}
                        onChange={handleSelectChange}
                        className={`w-full bg-zinc-900 border text-white p-3 rounded-xl mb-2 focus:outline-none transition-colors duration-200 ${
                            hasPrincipalError && !selectedTeamId ? 'border-red-500 ring-1 ring-red-500' : 'border-zinc-700 focus:border-f1red'
                        }`}
                    >
                        <option value="">Takımınızı Seçin...</option>
                        {teams.map((team) => (
                            <option key={team.id} value={team.id}>
                                {team.name} ({team.teamPrincipal || 'Patron Yok'})
                            </option>
                        ))}
                    </select>

                    <input
                        type="password"
                        value={principalPassword}
                        onChange={(e) => {
                            setPrincipalPassword(e.target.value);
                            if (e.target.value && selectedTeamId) setHasPrincipalError(false);
                        }}
                        placeholder="Şifre Giriniz"
                        className={`w-full bg-zinc-900 border text-white p-3 rounded-xl mb-2 focus:outline-none transition-colors duration-200 ${
                            hasPrincipalError && !principalPassword ? 'border-red-500 ring-1 ring-red-500' : 'border-zinc-700 focus:border-f1red'
                        }`}
                    />

                    {hasPrincipalError && (
                        <p className="text-xs text-red-500 font-semibold mb-2 flex items-center transition-all duration-200">
                            <i className="fa-solid fa-circle-exclamation mr-1.5"></i> Lütfen takım seçin ve şifre girin!
                        </p>
                    )}

                    <button
                        type="submit"
                        className="w-full bg-zinc-800 hover:bg-zinc-700 border border-zinc-600 text-white font-bold py-3 px-4 rounded-xl transition flex items-center justify-center space-x-2 mt-1"
                    >
                        <i className="fa-solid fa-user-tie"></i>
                        <span>Takım Paneline Git</span>
                    </button>
                </form>
            </div>
        </section>
    );
}