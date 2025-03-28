package com.r401.projet.api.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Classe d'initialisation des données de l'application.
 * Cette classe est responsable de l'initialisation des données de base
 * au démarrage de l'application.
 */
@Component
public class DataInitializer implements CommandLineRunner {
    private final UserInitializer userInitializer;
    private final MessageInitializer messageInitializer;

    public DataInitializer(UserInitializer userInitializer, MessageInitializer messageInitializer) {
        this.userInitializer = userInitializer;
        this.messageInitializer = messageInitializer;
    }

    /**
     * Méthode exécutée au démarrage de l'application.
     * Initialise les données de base (utilisateurs et messages).
     * @param args Arguments de la ligne de commande
     * @throws Exception Si une erreur survient lors de l'initialisation
     */
    @Override
    public void run(String... args) throws Exception {
        userInitializer.init();
        messageInitializer.init();
    }
}
