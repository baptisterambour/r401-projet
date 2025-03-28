import { useEffect, useState } from "react";
import axios from "axios";

const DEFAULT_TASKS_URL = "http://localhost:8080/user"

export default function CreateUser() {
    const [username, setUsername] = useState('');
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [showWrongAttribute, setShowWrongAttribute] = useState(false);

    const handleSubmit = async (e) => {
        e.preventDefault();

        const userData = {
            username,
            email,
            password
        };

        try {
            const response = await axios.post(`${DEFAULT_TASKS_URL}/create`, userData);
            if (response.status === 201) {
                window.location.reload();
            }
        } catch (error) {
            setShowWrongAttribute(true);
        }
    };

    return (
        <div>
            <form onSubmit={handleSubmit} className="space-y-4 max-w-md mx-auto bg-white p-6 rounded shadow-md">
                {showWrongAttribute && <p>Le compte n'a pas pu être crée, veuillez reessayer</p>}
                <input type="text" id="username" value={username} onChange={(e) => setUsername(e.target.value)} placeholder="Nom d'utilisateur" className="border p-2 w-full mb-2" required />
                <input type="text" id="email" value={email} onChange={(e) => setEmail(e.target.value)} placeholder="Email" className="border p-2 w-full mb-2" required />
                <input type="password" id="password" value={password} onChange={(e) => setPassword(e.target.value)} placeholder="Mot de passe" className="border p-2 w-full mb-2" required />
                <button type="submit" className="bg-green-500 text-white px-4 py-2 rounded">
                    Créer un compte
                </button>
            </form>
        </div>
    );
}