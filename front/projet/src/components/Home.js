import { useEffect, useState, useRef } from "react";
import axios from "axios";

const DEFAULT_TASKS_URL = "http://localhost:8080";

export default function Home() {
    const [username, setUsername] = useState(null);
    const [users, setUsers] = useState([]);
    const [messages, setMessages] = useState([]);
    const [selectedUser, setSelectedUser] = useState(null);
    const [newMessage, setNewMessage] = useState("");
    const [searchTerm, setSearchTerm] = useState("");
    const [searchResults, setSearchResults] = useState([]);
    const [isUserAtBottom, setIsUserAtBottom] = useState(true);
    const messagesEndRef = useRef(null);
    const messagesContainerRef = useRef(null);

    const getCookie = (name) => {
        const value = `; ${document.cookie}`;
        const parts = value.split(`; ${name}=`);
        if (parts.length === 2) return parts.pop().split(';').shift();
        return null;
    };

    const checkIfUserAtBottom = () => {
        if (messagesContainerRef.current) {
            const { scrollTop, scrollHeight, clientHeight } = messagesContainerRef.current;
            setIsUserAtBottom(scrollTop + clientHeight === scrollHeight);
        }
    };

    useEffect(() => {
        const usernameFromCookie = getCookie('username');
        if (usernameFromCookie) {
            setUsername(usernameFromCookie);
        }
        fetchUsers();
    }, []);

    useEffect(() => {
        if (selectedUser) {
            const intervalId = setInterval(() => {
                fetchMessages(selectedUser.username);
                checkIfUserAtBottom(); // Vérifier si l'utilisateur est en bas
            }, 500);

            return () => clearInterval(intervalId); // Clean-up
        }

        return () => {};
    }, [selectedUser]);

    useEffect(() => {
        if (isUserAtBottom && messagesEndRef.current) {
            messagesEndRef.current.scrollIntoView({ behavior: "smooth" });
        }
    }, [messages, isUserAtBottom]);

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

    const fetchMessages = async (receiver) => {
        try {
            const response = await axios.get(`${DEFAULT_TASKS_URL}/messages/of/${username}/with/${receiver}`);
            if (response.status === 200) {
                setMessages(response.data);
            }
        } catch (error) {
            console.log("Erreur lors de la récupération des messages", error);
        }
    };

    const handleSendMessage = async () => {
        if (!newMessage.trim()) return;

        try {
            await axios.post(`${DEFAULT_TASKS_URL}/messages/send`, {
                sender: username,
                receiver: selectedUser.username,
                content: newMessage
            });
            setNewMessage("");
            fetchMessages(selectedUser.username);
        } catch (error) {
            console.error("Erreur lors de l'envoi du message", error);
        }
    };

    const handleSearchMessages = async () => {
        if (!searchTerm.trim()) {
            setSearchResults([]);
            return;
        }
    
        try {
            const response = await axios.get(`${DEFAULT_TASKS_URL}/messages/search/${username}?keyword=${searchTerm}`);
            if (response.status === 200) {
                if (response.data.length === 0) {
                    setSearchResults([]);
                } else {
                    setSearchResults(response.data);
                }
            }
        } catch (error) {
            if (error.response && error.response.status === 404) {
                setSearchResults([]); 
            } else {
                console.error("Erreur lors de la recherche des messages", error);
            }
        }
    };           

    const formatMessages = (messages) => {
        if (!messages.length) return [];

        const formattedMessages = [];
        let lastDate = null;

        messages.forEach((message) => {
            const dateObj = new Date(message.timestamp);
            const today = new Date();

            const time = dateObj.toLocaleTimeString("fr-FR", {
                hour: "2-digit",
                minute: "2-digit",
            });

            const isToday = dateObj.toDateString() === today.toDateString();
            const formattedDate = dateObj.toLocaleDateString("fr-FR", {
                day: "numeric",
                month: "long",
                year: "numeric",
            });

            if (formattedDate !== lastDate) {
                formattedMessages.push({ type: "date", content: isToday ? "Aujourd'hui" : formattedDate });
                lastDate = formattedDate;
            }

            const messageClass = message.sender === username ? "sent" : "received";
            formattedMessages.push({
                type: "message",
                content: message.content,
                sender: message.sender,
                receiver: message.receiver,
                time,
                className: messageClass
            });
        });

        return formattedMessages;
    };

    const handleUserClick = (user) => {
        setSelectedUser(user);
        fetchMessages(user.username);
    };

    return (
        <div className="home-container">
            <div className="left-column">
                <p>Vous êtes connecté, {username}!</p>

                <div className="users-section">
                    <h3>Utilisateurs :</h3>
                    {users.length > 0 ? (
                        <ul>
                            {users.filter(user => user.username !== username).map((user, index) => (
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

                <div className="search-section">
                    <input
                        type="text"
                        placeholder="Rechercher un message..."
                        value={searchTerm}
                        onChange={(e) => setSearchTerm(e.target.value)}
                    />
                    <button onClick={handleSearchMessages}>Rechercher</button>
                </div>

                {searchResults.length > 0 ? (
                    <div className="search-results">
                        <h4>Résultats de recherche :</h4>
                        <div className="search-results-container">
                            <ul>
                                {formatMessages(searchResults).map((item, index) =>
                                    item.type === "date" ? (
                                        <li key={index} className="date-separator">
                                            <strong>{item.content}</strong>
                                        </li>
                                    ) : (
                                        <div className="message">
                                        <li key={index} className={`message-item ${item.className}`}>
                                            <strong>{item.sender === username ? "Moi" : item.sender} → {item.receiver === username ? "Moi" : item.receiver}</strong>
                                            <p>{item.content} <span className="message-time">{item.time}</span></p>
                                        </li>
                                        </div>
                                    )
                                )}
                            </ul>
                        </div>
                    </div>
                ) : (<p>Aucun message trouvé.</p>)}
            </div>
            <div className="right-column">
                {selectedUser ? (
                    <div>
                        <h3>Conversation avec {selectedUser.username} :</h3>
                        {messages.length > 0 ? (
                            <ul className="messages-container" ref={messagesContainerRef} onScroll={checkIfUserAtBottom}>>
                                {formatMessages(messages).map((item, index) =>
                                    item.type === "date" ? (
                                        <li key={index} className="date-separator">
                                            <strong>{item.content}</strong>
                                        </li>
                                    ) : (
                                        <li key={index} className={`message-item ${item.className}`}>
                                            <p>{item.content} <span className="message-time">{item.time}</span></p>
                                        </li>
                                    )
                                )}
                                <div ref={messagesEndRef} />
                            </ul>
                        ) : (
                            <p>Aucun message.</p>
                        )}

                        <div className="message-input">
                            <input
                                type="text"
                                placeholder="Écris un message..."
                                value={newMessage}
                                onChange={(e) => setNewMessage(e.target.value)}
                            />
                            <button onClick={handleSendMessage}>Envoyer</button>
                        </div>
                    </div>
                ) : (
                    <p>Sélectionne un utilisateur pour commencer la conversation.</p>
                )}
            </div>
        </div>
    );
}