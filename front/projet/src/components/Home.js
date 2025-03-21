import { useEffect, useState } from "react";
import axios from "axios";

const DEFAULT_TASKS_URL = "http://localhost:8080/messages"

export default function Home() {
    const [username, setUsername] = useState(null);
    const [messages, setMessages] = useState([]);

    function getCookie(name) {
        const value = `; ${document.cookie}`;
        const parts = value.split(`; ${name}=`);
        if (parts.length === 2) return parts.pop().split(';').shift();
        return null;
    }

    useEffect(() => {
        const usernameFromCookie = getCookie('username');
        if (usernameFromCookie) {
            setUsername(usernameFromCookie);
        }
        const listMessages = fetchMessage();
    }, []);

    const fetchMessage = async () => {
        if (!username) {
            return;
        }
    
        try {
            const response = await axios.get(`${DEFAULT_TASKS_URL}/${username}`);
            console.log(response.data);  // Vérifie ici la structure des données retournées
            if (response.status === 200 || response.status === 204) {
                setMessages(response.data);
            }
        } catch (error) {
            console.log("Erreur lors de la récupération des messages", error);
        }
    };
    

    useEffect(() => {
        if (username) {
            fetchMessage(); // Récupère les messages si l'utilisateur est défini
        }
    }, [username]); // Cette fonction se déclenche chaque fois que "username" change

    return (
        <div>
            <>
                <p>Vous êtes connecté, {username}!</p>
                <div>
                    <h3>Messages :</h3>
                    {messages.length > 0 ? (
                        <ul>
                            {messages.map((message, index) => (
                                <li key={index}>
                                    <p><strong>Message :</strong> {message.content}</p>
                                    <p><strong>Timestamp :</strong> {message.timestamp ? message.timestamp : "Non défini"}</p>
                                </li>
                            ))}
                        </ul>
                    ) : (
                        <p>Aucun message.</p>
                    )}
                </div>
            </>
        </div>
    );
}