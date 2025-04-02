package com.livraisonservice.service;

import com.livraisonservice.entity.Livraison;
import com.livraisonservice.entity.StatutLivraison;
import com.livraisonservice.event.CommandeLivreeEvent;
import com.livraisonservice.event.PlatPretEvent;
import com.livraisonservice.repository.LivraisonRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivraisonService {

    private final LivraisonRepository livraisonRepository;
    private final RabbitTemplate rabbitTemplate;

    public LivraisonService(LivraisonRepository livraisonRepository, RabbitTemplate rabbitTemplate) {
        this.livraisonRepository = livraisonRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    public List<Livraison> getCommandesPretes() {
        return livraisonRepository.findByStatut(StatutLivraison.PRETE);
    }

    public Livraison accepterLivraison(Long livraisonId, String livreurUsername) {
        Livraison livraison = livraisonRepository.findById(livraisonId)
                .orElseThrow(() -> new RuntimeException("Livraison non trouvée"));

        if (livraison.getStatut() != StatutLivraison.PRETE) {
            throw new RuntimeException("❌ Livraison déjà assignée ou livrée.");
        }

        livraison.setStatut(StatutLivraison.EN_LIVRAISON);
        livraison.setLivreurUsername(livreurUsername);

        return livraisonRepository.save(livraison);
    }

    public Livraison validerLivraison(Long livraisonId, String livreurUsername) {
        Livraison livraison = livraisonRepository.findById(livraisonId)
                .orElseThrow(() -> new RuntimeException("Livraison non trouvée"));

        if (!livreurUsername.equals(livraison.getLivreurUsername())) {
            throw new RuntimeException("❌ Cette livraison ne vous appartient pas.");
        }

        livraison.setStatut(StatutLivraison.LIVREE);
        Livraison updatedLivraison = livraisonRepository.save(livraison);

        CommandeLivreeEvent event = new CommandeLivreeEvent(livraison.getCommandeId());
        rabbitTemplate.convertAndSend("livraisonExchange", "commandeLivreeRoutingKey", event);

        return updatedLivraison;
    }

    public List<Livraison> getLivraisonsPourLivreur(String livreurUsername) {
        return livraisonRepository.findByLivreurUsername(livreurUsername);
    }

    @RabbitListener(queues = "platPretQueue")
    public void recevoirCommandePrete(PlatPretEvent event) {
        Livraison livraison = new Livraison();
        livraison.setCommandeId(event.getCommandeId());
        livraison.setStatut(StatutLivraison.PRETE);
        livraisonRepository.save(livraison);
    }
}
