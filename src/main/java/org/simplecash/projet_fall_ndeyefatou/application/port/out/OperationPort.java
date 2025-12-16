package org.simplecash.projet_fall_ndeyefatou.application.port.out;

import org.simplecash.projet_fall_ndeyefatou.domain.Operation;

public interface OperationPort {
    Operation save(Operation operation);
}
