package org.simplecash.projet_fall_ndeyefatou.application.port.in;

import org.simplecash.projet_fall_ndeyefatou.dto.ClientCreateDto;
import org.simplecash.projet_fall_ndeyefatou.dto.ClientDto;
import org.simplecash.projet_fall_ndeyefatou.dto.ClientUpdateDto;

import java.util.List;
import java.util.Optional;

public interface ClientUseCase {
    List<ClientDto> getAllClients();
    Optional<ClientDto> getClientById(Long id);
    ClientDto createClient(ClientCreateDto dto);
    ClientDto updateClient(Long id, ClientUpdateDto dto);
    void deleteClient(Long id);
}
