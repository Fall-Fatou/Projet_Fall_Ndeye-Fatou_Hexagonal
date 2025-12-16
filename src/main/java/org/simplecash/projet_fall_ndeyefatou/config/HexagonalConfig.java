package org.simplecash.projet_fall_ndeyefatou.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.entity.ConseillerEntity;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.ConseillerJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.application.port.in.*;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.*;
import org.simplecash.projet_fall_ndeyefatou.application.service.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class HexagonalConfig {

    private final ConseillerJpaRepository conseillerJpaRepository;

    @Bean
    public ClientUseCase clientUseCase(ClientPort clientPort, 
                                       ConseillerPort conseillerPort,
                                       CompteCourantPort compteCourantPort,
                                       CompteEpargnePort compteEpargnePort) {
        return new ClientService(clientPort, conseillerPort, compteCourantPort, compteEpargnePort);
    }

    @Bean
    public ConseillerUseCase conseillerUseCase(ConseillerPort conseillerPort) {
        return new ConseillerService(conseillerPort);
    }

    @Bean
    public CompteCourantUseCase compteCourantUseCase(ClientPort clientPort,
                                                      CompteCourantPort compteCourantPort) {
        return new CompteCourantService(clientPort, compteCourantPort);
    }

    @Bean
    public CompteEpargneUseCase compteEpargneUseCase(ClientPort clientPort,
                                                      CompteEpargnePort compteEpargnePort) {
        return new CompteEpargneService(clientPort, compteEpargnePort);
    }

    @Bean
    public OperationUseCase operationUseCase(CompteCourantPort compteCourantPort,
                                              CompteEpargnePort compteEpargnePort,
                                              OperationPort operationPort) {
        return new org.simplecash.projet_fall_ndeyefatou.application.service.OperationService(
                compteCourantPort, compteEpargnePort, operationPort);
    }

    @Bean
    public org.simplecash.projet_fall_ndeyefatou.application.service.OperationService operationService(
            CompteCourantPort compteCourantPort,
            CompteEpargnePort compteEpargnePort,
            OperationPort operationPort) {
        return new org.simplecash.projet_fall_ndeyefatou.application.service.OperationService(
                compteCourantPort, compteEpargnePort, operationPort);
    }

    @PostConstruct
    private void initdb() {
        conseillerJpaRepository.saveAll(List.of(
                new ConseillerEntity("Fall Ndeye Fatou", "fallfatou331@gmail.com", "1234")
        ));
    }
}
