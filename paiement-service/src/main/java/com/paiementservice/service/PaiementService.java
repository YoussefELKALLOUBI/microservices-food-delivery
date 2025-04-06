package com.paiementservice.service;

import com.paiementservice.entity.Paiement;
import com.paiementservice.entity.StatutPaiement;
import com.paiementservice.event.PaiementEffectueEvent;
import com.paiementservice.event.PaiementEchoueEvent;
import com.paiementservice.repository.PaiementRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaiementService {

    private final RabbitTemplate rabbitTemplate;
    private final PaiementRepository paiementRepository;

    public PaiementService(RabbitTemplate rabbitTemplate, PaiementRepository paiementRepository) {
        this.rabbitTemplate = rabbitTemplate;
        this.paiementRepository = paiementRepository;
    }

    public String traiterPaiement(Paiement paiement, String clientUsername) {
        paiement.setClientUsername(clientUsername);

        boolean paiementValide = verifierPaiement(paiement);

        if (paiementValide) {
            paiement.setStatut(StatutPaiement.PAYE);
            paiementRepository.save(paiement);

            PaiementEffectueEvent event = new PaiementEffectueEvent(
                    paiement.getCommandeId(),
                    clientUsername
            );

            rabbitTemplate.convertAndSend(
                    "paiementExchange",
                    "paiementEffectueRoutingKey",
                    event
            );
            System.out.println("✅ Paiement validé avec succès !");
            return "✅ Paiement validé avec succès !";
        } else {
            paiement.setStatut(StatutPaiement.ECHEC);
            paiementRepository.save(paiement);

            PaiementEchoueEvent event = new PaiementEchoueEvent(
                    paiement.getCommandeId()
            );

            rabbitTemplate.convertAndSend(
                    "paiementExchange",
                    "paiementEchoueRoutingKey",
                    event
            );
            System.out.println("❌ Paiement refusé. Vérifiez les informations de votre carte.");
            return "❌ Paiement refusé. Vérifiez les informations de votre carte.";
        }
    }

    public List<Paiement> getPaiementsPourClient(String username) {
        return paiementRepository.findByClientUsername(username);
    }

    private boolean verifierPaiement(Paiement paiement) {
        if (!isValidCardNumber(paiement.getNumeroCarte())) {
            System.out.println("Numéro de carte invalide");
            return false;
        }

        if (paiement.getCvc() == null || paiement.getCvc().length() != 3) {
            System.out.println("CVC invalide");
            return false;
        }

        if (!isDateValid(paiement.getDateExpiration())) {
            System.out.println("Date d'expiration invalide");
            return false;
        }

        return true;
    }

    private boolean isValidCardNumber(String numeroCarte) {
        if (numeroCarte == null || numeroCarte.isEmpty()) return false;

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
                if (n > 9) n = (n % 10) + 1;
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

        int currentYear = 25; // Simulé pour 2025
        int currentMonth = 3; // Mars

        if (year < currentYear) return false;
        if (year == currentYear && month < currentMonth) return false;

        return true;
    }
}
