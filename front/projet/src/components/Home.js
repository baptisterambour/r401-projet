import { useEffect, useState } from "react";
import axios from "axios";

const DEFAULT_TASKS_URL = "http://localhost:8080";

export default function Home() {
    const [username, setUsername] = useState(null);
    const [users, setUsers] = useState([]); // Liste des utilisateurs
    const [messages, setMessages] = useState([]); // Messages avec l'utilisateur sélectionné
    const [selectedUser, setSelectedUser] = useState(null); // Utilisateur sélectionné

    // Fonction pour récupérer le nom d'utilisateur depuis les cookies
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
        fetchUsers(); // Récupère la liste des utilisateurs
    }, []);

    // Récupérer tous les utilisateurs
    const fetchUsers = async () => {
        try {
            const response = await axios.get(`${DEFAULT_TASKS_URL}/user/all`);
            if (response.status === 200) {
                setUsers(response.data);
            }
        } catch (error) {
            console.log("Erreur lors de la récupération des utilisateurs", error);
        }
    };

    // Gérer le clic sur un utilisateur et charger ses messages
    const handleUserClick = async (user) => {
        setSelectedUser(user); // Sauvegarde l'utilisateur sélectionné
        fetchMessages(user.username); // Récupère les messages de l'utilisateur sélectionné
    };

    // Récupérer les messages de l'utilisateur sélectionné
    const fetchMessages = async (receiver) => {
        try {
            const response = await axios.get(`${DEFAULT_TASKS_URL}/messages/${username}/${receiver}`);
            if (response.status === 200) {
                setMessages(response.data); // Mettre à jour les messages affichés
            }
        } catch (error) {
            console.log("Erreur lors de la récupération des messages", error);
        }
    };

    return (
        <div className="home-container">
            <div className="left-column">
                <p>Vous êtes connecté, {username}!</p>
                <h3>Utilisateurs :</h3>
                {users.length > 0 ? (
                    <ul>
                        {users
                            .filter(user => user.username !== username) // Exclure l'utilisateur connecté
                            .map((user, index) => (
                                <li key={index}>
                                    <button onClick={() => handleUserClick(user)}>
                                        {user.username}
                                    </button>
                                </li>
                            ))}
                    </ul>
                ) : (
                    <p>Aucun utilisateur trouvé.</p>
                )}
            </div>
            <div className="right-column">
                {selectedUser ? (
                    <div>
                        <h3>Conversation avec {selectedUser.username} :</h3>
                        {messages.length > 0 ? (
                            <ul>
                                {messages.map((message, index) => (
                                    <li key={index}>
                                        <p><strong>De :</strong> {message.sender.username}</p>
                                        <p><strong>Message :</strong> {message.content}</p>
                                        <p><strong>Timestamp :</strong> {message.timestamp ? message.timestamp : "Non défini"}</p>
                                    </li>
                                ))}
                            </ul>
                        ) : (
                            <p>Aucun message.</p>
                        )}
                    </div>
                ) : (
                    <p>Sélectionne un utilisateur pour commencer la conversation.</p>
                )}
            </div>
        </div>
    );
}
