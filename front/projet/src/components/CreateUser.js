import { useEffect, useState } from "react";
import axios from "axios";

const DEFAULT_TASKS_URL = "http://134.59.27.73:8080/user"

export default function CreateUser() {
    const [username, setUsername] = useState('');
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');

    const handleSubmit = async (e) => {
        e.preventDefault();

        const userData = {
            username,
            email,
            password
        };

        try {
            await axios.post(`${DEFAULT_TASKS_URL}/create`, userData);
        } catch (error) {
            console.error("Error creating user:", error);
        }
    };

    return (
        <div>
            <form onSubmit={handleSubmit} className="space-y-4 max-w-md mx-auto bg-white p-6 rounded shadow-md">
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