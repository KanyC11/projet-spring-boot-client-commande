package sn.unchk.springboot.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.unchk.springboot.DTO.CreateClientDTO;
import sn.unchk.springboot.entity.Client;
import sn.unchk.springboot.repository.ClientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public Client addClient(CreateClientDTO clientDTO )
    {
        Client client= new Client();
        client.setEmail(clientDTO.email());
        client.setFirstname(clientDTO.firstname());
        client.setLastname(clientDTO.lastname());
        return clientRepository.save(client);
    }

    public List<Client> listClients()
    {
        return clientRepository.findAll();
    }
}
