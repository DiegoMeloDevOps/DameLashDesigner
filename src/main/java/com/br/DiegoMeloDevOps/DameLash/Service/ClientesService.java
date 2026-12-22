package com.br.DiegoMeloDevOps.DameLash.Service;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.ClientesEntity;
import com.br.DiegoMeloDevOps.DameLash.Database.Repository.ClientesRepository;
import com.br.DiegoMeloDevOps.DameLash.Dtos.ClientesDtosRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.ClientesDtosResponse;
import com.br.DiegoMeloDevOps.DameLash.Exception.BadRequestException;
import com.br.DiegoMeloDevOps.DameLash.Exception.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.ast.Not;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor

@Service
public class ClientesService {

    private final ClientesRepository clientesRepository;

    // a anotação @Transactional garantira a atomicidade, ou tudo da certo ou nada da certo
    // ser der erro rollback, se der certo commit
    @Transactional
    public ClientesDtosResponse criarCliente(ClientesDtosRequest clientesDtosRequest) throws NotFoundException{

        if (clientesRepository.existsByEmailIgnoreCase(clientesDtosRequest.getEmail())){
            throw new BadRequestException("Cadastro Já existe!");
        }

        // convertendo de dto para entity
        ClientesEntity clientesEntity = ClientesEntity.builder()
                .nome(clientesDtosRequest.getNome())
                .email(clientesDtosRequest.getEmail())
                .telefone(clientesDtosRequest.getTelefone())
                .build();

        // salvando cliente no banco
        clientesRepository.save(clientesEntity);

        // retornando como resposta o cliente criado com seus dados criados
        return ClientesDtosResponse.builder()
                .idCliente(clientesEntity.getIdCliente())
                .nome(clientesEntity.getNome())
                .email(clientesEntity.getEmail())
                .telefone(clientesEntity.getTelefone())
                .build();

    }
    // não uso o transactional aqui pois sera metodos de consultar e não de alteração/persistencia de dados
    public List<ClientesDtosResponse> ListarCliente(){

        return clientesRepository.findAll().stream().map(clientesEntity -> ClientesDtosResponse.builder()

                .idCliente(clientesEntity.getIdCliente())
                .nome(clientesEntity.getNome())
                        .email(clientesEntity.getEmail())
                .telefone(clientesEntity.getTelefone())
                .build())
                .toList();

    }

    public ClientesDtosResponse buscarClienteId(Long id) throws NotFoundException{

        return clientesRepository.findById(id).map(clientesEntity -> ClientesDtosResponse.builder()

                .idCliente(clientesEntity.getIdCliente())
                .nome(clientesEntity.getNome())
                .email(clientesEntity.getEmail())
                .telefone(clientesEntity.getTelefone())
                .build()).orElseThrow(() -> new NotFoundException("Id " +id+ " não encontrado!"));


    }
    @Transactional
    public ClientesDtosResponse atualizarCliente(ClientesDtosRequest clientesDtosRequest , Long id) throws NotFoundException{

            ClientesEntity cliente = clientesRepository.findById(id)
                    .orElseThrow(()-> new NotFoundException("Id "+id+" Não encontrado!"));

            // verifica se n tem outro cliente( id cliente) usando este email
            if (clientesRepository.existsByEmailAndIdClienteNot(clientesDtosRequest.getEmail(), id)){
                throw new BadRequestException("E-mail já cadastrado!");
            }


            cliente.setNome(clientesDtosRequest.getNome());
            cliente.setEmail(clientesDtosRequest.getEmail());
            cliente.setTelefone(clientesDtosRequest.getTelefone());

            clientesRepository.save(cliente);

            return ClientesDtosResponse.builder()
                    .idCliente(cliente.getIdCliente())
                    .nome(cliente.getNome())
                    .email(cliente.getEmail())
                    .telefone(cliente.getTelefone())
                    .build();


    }
    @Transactional
    public void deletarClienteId(Long id) throws NotFoundException{

        if (!clientesRepository.existsById(id)){
            throw new NotFoundException("Id " + id + " Não Encontrado!");
        }

        clientesRepository.deleteById(id);

    }


}
