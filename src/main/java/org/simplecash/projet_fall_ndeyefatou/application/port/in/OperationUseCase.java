package org.simplecash.projet_fall_ndeyefatou.application.port.in;

import org.simplecash.projet_fall_ndeyefatou.dto.OperationDto;

public interface OperationUseCase {
    OperationDto depot(Long compteId, Double montant);
    OperationDto retrait(Long compteId, Double montant);
    OperationDto virement(Long compteSourceId, Long compteDestId, Double montant);
}
