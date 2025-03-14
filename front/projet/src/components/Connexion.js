import { useEffect, useState } from "react";
import axios from "axios";

const DEFAULT_TASKS_URL = "http://localhost:8080/user"

export default function CreateUser() {
    const [field, setField] = useState('');
    const [password, setPassword] = useState('');

    const handleSubmit = async (e) => {
        e.preventDefault();

        const connexionData = {
            field,
            password
        };

        try {
            await axios.post(`${DEFAULT_TASKS_URL}/login`, connexionData);
        } catch (error) {
            console.error("Error creating user:", error);
        }
    };

    return (
        <div>
            <form onSubmit={handleSubmit} className="space-y-4 max-w-md mx-auto bg-white p-6 rounded shadow-md">
                <input type="text" id="field" value={field} onChange={(e) => setField(e.target.value)} placeholder="Nom d'utilisateur ou email" className="border p-2 w-full mb-2" required />
                <input type="password" id="password" value={password} onChange={(e) => setPassword(e.target.value)} placeholder="Mot de passe" className="border p-2 w-full mb-2" required />
                <button type="submit" className="bg-green-500 text-white px-4 py-2 rounded">
                    Se connecter
                </button>
            </form>
        </div>
    );
}