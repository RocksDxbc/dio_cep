package com.brmtech.diodare.lab_dio_dareyou.service.impl;

import com.brmtech.diodare.lab_dio_dareyou.exception.ResourceNotFoundException;
import com.brmtech.diodare.lab_dio_dareyou.model.Cliente;
import com.brmtech.diodare.lab_dio_dareyou.model.ClienteRepository;
import com.brmtech.diodare.lab_dio_dareyou.model.Endereco;
import com.brmtech.diodare.lab_dio_dareyou.model.EnderecoRepository;
import com.brmtech.diodare.lab_dio_dareyou.service.ClienteService;
import com.brmtech.diodare.lab_dio_dareyou.service.ViaCepService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Implementação da <b>Strategy</b> {@link ClienteService}, a qual pode ser
 * injetada pelo Spring (via {@link Autowired}). Com isso, como essa classe é um
 * {@link Service}, ela será tratada como um <b>Singleton</b>.
 *
 * @author Rodz
 */

@Service
@RequiredArgsConstructor // Injeção via construtor automática do Lombok
public class ClienteServiceImpl implements ClienteService{

    private final ClienteRepository clienteRepository;
    private final EnderecoRepository enderecoRepository;
    private final ViaCepService viaCepService;

    @Override
    @Transactional(readOnly = true) // Otimiza a busca no banco de dados
    public Iterable<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Cliente buscarPorId(Long id) {
        // Irá lançar uma exceção tratada caso o cliente não seja encontrado e retornará 404
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado para o ID: " + id));
    }

    @Override
    public void inserir(Cliente cliente) {
        cliente.setId(null); // Garante que o ID é nulo para o Hibernate saber que é uma criação (INSERT) e não uma atualização (UPDATE)
        salvarCienteComCep(cliente);
    }

    @Override
    @Transactional
    public void atualizar(Long id, Cliente cliente) {
        //Buscar cliente por ID, caso exista
        Cliente clienteBanco = buscarPorId(id);
        cliente.setId(clienteBanco.getId());
        salvarCienteComCep(cliente);
        }


   @Override
   @Transactional
   public void deletar(Long id){
           Cliente cliente = buscarPorId(id);
           clienteRepository.delete(cliente);
}

    private void salvarCienteComCep(Cliente cliente) {
        if (cliente.getEndereco() != null && cliente.getEndereco().getCep() != null){

            String cep = cliente.getEndereco().getCep().replaceAll("\\D","");

            Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
                Endereco novoEndereco = viaCepService.consultarCep(cep);
                if (novoEndereco != null){
                    novoEndereco.setCep(cep);
                    return enderecoRepository.save(novoEndereco);
                }
                return null;
            });
            cliente.setEndereco(endereco);
        }
        clienteRepository.save(cliente);
    }
}
