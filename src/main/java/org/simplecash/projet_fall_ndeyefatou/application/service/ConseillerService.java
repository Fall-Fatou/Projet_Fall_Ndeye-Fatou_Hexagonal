package org.simplecash.projet_fall_ndeyefatou.application.service;

import org.simplecash.projet_fall_ndeyefatou.application.port.in.ConseillerUseCase;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.ConseillerPort;
import org.simplecash.projet_fall_ndeyefatou.domain.Conseiller;
import org.simplecash.projet_fall_ndeyefatou.dto.ConseillerCreateDto;
import org.simplecash.projet_fall_ndeyefatou.dto.ConseillerDto;
import org.simplecash.projet_fall_ndeyefatou.dto.ConseillerUpdateDto;

import java.util.List;
import java.util.Optional;

public class ConseillerService implements ConseillerUseCase {

    private final ConseillerPort conseillerPort;

    public ConseillerService(ConseillerPort conseillerPort) {
        this.conseillerPort = conseillerPort;
    }

    @Override
    public List<ConseillerDto> getAllConseillers() {
        return conseillerPort.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public Optional<ConseillerDto> getConseillerById(Long id) {
        return conseillerPort.findById(id)
                .map(this::toDto);
    }

    @Override
    public ConseillerDto createConseiller(ConseillerCreateDto dto) {
        Conseiller conseiller = new Conseiller();
        conseiller.setName(dto.name());
        conseiller.setEmail(dto.email());
        conseiller.setTelephone(dto.telephone());

        Conseiller saved = conseillerPort.save(conseiller);
        return toDto(saved);
    }

    @Override
    public ConseillerDto updateConseiller(Long id, ConseillerUpdateDto dto) {
        Conseiller conseiller = conseillerPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Conseiller introuvable"));

        if (dto.name() != null) conseiller.setName(dto.name());
        if (dto.email() != null) conseiller.setEmail(dto.email());
        if (dto.telephone() != null) conseiller.setTelephone(dto.telephone());

        Conseiller saved = conseillerPort.save(conseiller);
        return toDto(saved);
    }

    @Override
    public void deleteConseiller(Long id) {
        Conseiller conseiller = conseillerPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Conseiller introuvable"));
        conseillerPort.delete(conseiller);
    }

    private ConseillerDto toDto(Conseiller conseiller) {
        return new ConseillerDto(
                conseiller.getId(),
                conseiller.getName(),
                conseiller.getEmail(),
                conseiller.getTelephone()
        );
    }
}
