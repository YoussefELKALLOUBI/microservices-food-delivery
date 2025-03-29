package com.paiementservice.service;

import com.paiementservice.entity.Paiement;
import com.paiementservice.entity.StatutPaiement;
import com.paiementservice.event.PaiementEffectueEvent;
import com.paiementservice.event.PaiementEchoueEvent;
import com.paiementservice.repository.PaiementRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaiementService {

    private final RabbitTemplate rabbitTemplate;
    private final PaiementRepository paiementRepository;

    // ➡️ Injection du PaiementRepository en plus de RabbitTemplate
    public PaiementService(RabbitTemplate rabbitTemplate, PaiementRepository paiementRepository) {
        this.rabbitTemplate = rabbitTemplate;
        this.paiementRepository = paiementRepository;
    }

    public String traiterPaiement(Paiement paiement) {
        boolean paiementValide = verifierPaiement(paiement);

        if (paiementValide) {
            paiement.setStatut(StatutPaiement.PAYE);

            // ➡️ Sauvegarde en BDD
            paiementRepository.save(paiement);

            // Event vers RestaurantService
            PaiementEffectueEvent event = new PaiementEffectueEvent(
                    paiement.getCommandeId(),
                    paiement.getClientId()
            );

            rabbitTemplate.convertAndSend(
                    "paiementExchange",
                    "paiementEffectueRoutingKey",
                    event
            );

            return "✅ Paiement validé avec succès !";
        } else {
            paiement.setStatut(StatutPaiement.ECHEC);

            // ➡️ Sauvegarde en BDD
            paiementRepository.save(paiement);

            // Event vers CommandeService pour annuler la commande
            PaiementEchoueEvent event = new PaiementEchoueEvent(
                    paiement.getCommandeId()
            );

            rabbitTemplate.convertAndSend(
                    "paiementExchange",
                    "paiementEchoueRoutingKey",
                    event
            );

            return "❌ Paiement refusé. Vérifiez les informations de votre carte.";
        }
    }

    private boolean verifierPaiement(Paiement paiement) {
        // 1. Vérification numéro de carte avec l'algorithme Luhn
        if (!isValidCardNumber(paiement.getNumeroCarte())) {
            System.out.println("Numéro de carte invalide");
            return false;
        }

        // 2. Vérification CVC : doit être sur 3 digits
        if (paiement.getCvc() == null || paiement.getCvc().length() != 3) {
            System.out.println("CVC invalide");
            return false;
        }

        // 3. Vérification de la date d'expiration
        if (!isDateValid(paiement.getDateExpiration())) {
            System.out.println("Date d'expiration invalide");
            return false;
        }

        return true;
    }

    private boolean isValidCardNumber(String numeroCarte) {
        if (numeroCarte == null || numeroCarte.isEmpty()) {
            return false;
        }

        int total = 0;
        boolean alternate = false;

        for (int i = numeroCarte.length() - 1; i >= 0; i--) {
            int n;
            try {
                n = Integer.parseInt(numeroCarte.substring(i, i + 1));
            } catch (NumberFormatException e) {
                return false;
            }

            if (alternate) {
                n *= 2;
                if (n > 9) {
                    n = (n % 10) + 1;
                }
            }
            total += n;
            alternate = !alternate;
        }

        return (total % 10 == 0);
    }

    private boolean isDateValid(String dateExpiration) {
        if (dateExpiration == null || !dateExpiration.matches("^(0[1-9]|1[0-2])/\\d{2}$")) {
            return false;
        }

        String[] parts = dateExpiration.split("/");
        int month = Integer.parseInt(parts[0]);
        int year = Integer.parseInt(parts[1]);

        if (month < 1 || month > 12) {
            return false;
        }

        // Simu année actuelle 2025 ➜ à rendre dynamique si besoin
        int currentYear = 25; // pour "2025"
        int currentMonth = 3; // Mars

        if (year < currentYear) {
            return false;
        } else if (year == currentYear && month < currentMonth) {
            return false;
        }

        return true;
    }
}
