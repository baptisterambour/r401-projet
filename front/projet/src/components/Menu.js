import { useState } from "react";
import Connexion from "./Connexion";
import CreateUser from "./CreateUser";
import Home from "./Home";

export default function Menu() {
    const [showConnexion, setShowConnexion] = useState(false);
    const [showAccountCreation, setShowAccountCreation] = useState(false);
    const [isLoggedIn, setIsLoggedIn] = useState(false);
    
    const handleLogin = () => {
        setIsLoggedIn(true);
    }

    return(
        <div>
        {isLoggedIn ? (
            <Home />
        ) : (
            <>
                <button
                    className="bg-blue-500 text-white font-bold rounded px-2 py-2 my-4"
                    onClick={() => {
                        setShowAccountCreation(false);
                        setShowConnexion(true);
                    }}
                >
                    Se connecter
                </button>
                <button
                    className="bg-green-500 text-white font-bold rounded px-2 py-2 my-4"
                    onClick={() => {
                        setShowAccountCreation(true);
                        setShowConnexion(false);
                    }}
                >
                    Créer un compte
                </button>

                {showConnexion && <Connexion onLogin={handleLogin}/>}
                {showAccountCreation && <CreateUser />}
            </>
        )}
    </div>
    )
}