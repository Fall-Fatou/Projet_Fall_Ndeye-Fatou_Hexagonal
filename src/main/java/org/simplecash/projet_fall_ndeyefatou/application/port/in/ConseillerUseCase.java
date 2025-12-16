package org.simplecash.projet_fall_ndeyefatou.application.port.in;

import org.simplecash.projet_fall_ndeyefatou.dto.ConseillerCreateDto;
import org.simplecash.projet_fall_ndeyefatou.dto.ConseillerDto;
import org.simplecash.projet_fall_ndeyefatou.dto.ConseillerUpdateDto;

import java.util.List;
import java.util.Optional;

public interface ConseillerUseCase {
    List<ConseillerDto> getAllConseillers();
    Optional<ConseillerDto> getConseillerById(Long id);
    ConseillerDto createConseiller(ConseillerCreateDto dto);
    ConseillerDto updateConseiller(Long id, ConseillerUpdateDto dto);
    void deleteConseiller(Long id);
}
