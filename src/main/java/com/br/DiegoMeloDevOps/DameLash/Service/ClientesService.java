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

        if (clientesRepository.existsByEmail(clientesDtosRequest.getEmail())){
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
    public ClientesDtosResponse atualizarCliente(ClientesDtosResponse clientesDtosResponse) throws NotFoundException{

            ClientesEntity clientesEntity = clientesRepository.findById(clientesDtosResponse.getIdCliente())
                    // caso não encontrar o Id do cliente Lança a exceção
                    .orElseThrow(() -> new NotFoundException("Cliente Id "+clientesDtosResponse.getIdCliente()+ " Não encontrado!"));

            // mudando os atributos da entity para o dto que veio da requisição
            clientesEntity.setNome(clientesDtosResponse.getNome());
            clientesEntity.setEmail(clientesDtosResponse.getEmail());
            clientesEntity.setTelefone(clientesDtosResponse.getTelefone());

            // salvando as atualização no banco de dados
            clientesRepository.save(clientesEntity);

            // retornando o dto com os dados
            // preferi retornar com o metodo builder em vez do dto do parametro apenas por boas praticas
            return ClientesDtosResponse.builder()
                    .idCliente(clientesDtosResponse.getIdCliente())
                    .nome(clientesDtosResponse.getNome())
                    .email(clientesDtosResponse.getEmail())
                    .telefone(clientesDtosResponse.getTelefone())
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
