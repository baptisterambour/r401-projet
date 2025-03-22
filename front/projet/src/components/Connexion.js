import { useEffect, useState } from "react";
import axios from "axios";

const DEFAULT_TASKS_URL = "http://localhost:8080/user"

export default function Connexion({ onLogin }) {
    const [usernameOrEmail, setField] = useState('');
    const [password, setPassword] = useState('');
    const [showWrongAttribute, setShowWrongAttribute] = useState(false);

    const handleSubmit = async (e) => {
        e.preventDefault();

        const connexionData = {
            usernameOrEmail,
            password
        };

        try {
            const response = await axios.post(`${DEFAULT_TASKS_URL}/login`, connexionData);
            if (response.status === 200) {
                const { username } = response.data;
                document.cookie = `username=${username}; expires=Fri, 31 Dec 2025 23:59:59 GMT; path=/`;
                onLogin();
            }
        } catch (error) {
            setShowWrongAttribute(true);
        }
    };

    return (
        <div>
            <form onSubmit={handleSubmit} className="space-y-4 max-w-md mx-auto bg-white p-6 rounded shadow-md">
                {showWrongAttribute && <p>Le nom d'utilisateur, l'email ou mot de passe n'est pas correct</p>}
                <input type="text" id="field" value={usernameOrEmail} onChange={(e) => setField(e.target.value)} placeholder="Nom d'utilisateur ou email" className="border p-2 w-full mb-2" required />
                <input type="password" id="password" value={password} onChange={(e) => setPassword(e.target.value)} placeholder="Mot de passe" className="border p-2 w-full mb-2" required />
                <button type="submit" className="bg-blue-500 text-white px-4 py-2 rounded">
                    Se connecter
                </button>
            </form>
        </div>
    );
}