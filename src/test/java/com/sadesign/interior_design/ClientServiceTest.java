package com.sadesign.interior_design;

import com.sadesign.interior_design.entity.Client;
import com.sadesign.interior_design.repository.ClientRepository;
import com.sadesign.interior_design.service.ClientService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientService clientService;

    @Test
    public void testSaveAndRetrieveClient() {
        // Arrange
        Client client = new Client();
        client.setId(1L);
        client.setFirstName("Shanel");
        client.setLastName("Anthian");
        client.setEmail("shanel@sadesign.com");

        when(clientRepository.save(any(Client.class))).thenReturn(client);
        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        // Act
        Client saved = clientService.saveClient(client);
        Optional<Client> retrieved = clientService.findById(1L);

        // Assert
        assertNotNull(saved);
        assertTrue(retrieved.isPresent());
        assertEquals("Shanel", retrieved.get().getFirstName());
        assertEquals("Anthian", retrieved.get().getLastName());
        assertEquals("shanel@sadesign.com", retrieved.get().getEmail());

        verify(clientRepository, times(1)).save(client);
        verify(clientRepository, times(1)).findById(1L);
    }

    @Test
    public void testFindAllClients() {
        // Arrange
        Client client1 = new Client();
        client1.setFirstName("Shanel");
        client1.setLastName("Anthian");

        Client client2 = new Client();
        client2.setFirstName("Josh");
        client2.setLastName("Anthian");

        when(clientRepository.findAll()).thenReturn(Arrays.asList(client1, client2));

        // Act
        List<Client> clients = clientService.findAllClients();

        // Assert
        assertNotNull(clients);
        assertEquals(2, clients.size());
        assertEquals("Shanel", clients.get(0).getFirstName());
        assertEquals("Josh", clients.get(1).getFirstName());

        verify(clientRepository, times(1)).findAll();
    }
}