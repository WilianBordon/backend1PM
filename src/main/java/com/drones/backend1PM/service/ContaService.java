package com.drones.backend1PM.service;

import com.drones.backend1PM.dto.ContaRequest;
import com.drones.backend1PM.dto.CadastroRequest;
import com.drones.backend1PM.entity.Conta;
import com.drones.backend1PM.repository.ContaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;


@Slf4j
@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaRepository contaRepository;
    private final PasswordEncoder passwordEncoder;



    public Conta salvar(ContaRequest request) {
        Conta conta = new Conta();
        conta.setNome(request.nome());
        conta.setEmail(request.email());
        conta.setSenha(passwordEncoder.encode(request.senha()));
        conta.setTelefone(request.telefone());
        conta.setRole(request.role());
        return contaRepository.save(conta);
    }

    public Conta registrar(CadastroRequest request) {
        if (contaRepository.findByNome(request.nome()).isPresent()) {
            throw new IllegalArgumentException("Nome de usuário já cadastrado");
        }
        if (contaRepository.findByEmail(request.email()).isPresent()) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        Conta conta = new Conta();
        conta.setNome(request.nome());
        conta.setEmail(request.email());
        conta.setSenha(passwordEncoder.encode(request.senha()));
        conta.setTelefone(request.telefone());
        conta.setRole("USER");
        return contaRepository.save(conta);
    }

    public List<Conta> listar() {

        log.info("Buscando todos as contas");

        List<Conta> produtos = contaRepository.findAll();

        log.info("Foram encontradas {} contas", produtos.size());

        return produtos;

    }

    public Optional<Conta> buscarPorId(Long id) {

        log.info("Buscando conta pelo ID: {}", id);

        Optional<Conta> conta = contaRepository.findById(id);

        if (conta.isPresent()) {
            log.info("Conta encontrado. ID: {}", id);
        } else {
            log.warn("Conta não encontrado. ID: {}", id);
        }

        return conta;

    }

    public Conta atualizar(Long id, ContaRequest request) {
        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Conta não encontrada.");
                    return new RuntimeException("Conta não encontrada");
                });

        conta.setNome(request.nome());
        conta.setEmail(request.email());
        conta.setSenha(passwordEncoder.encode(request.senha()));
        conta.setTelefone(request.telefone());
        conta.setRole(request.role());
        return contaRepository.save(conta);
    }

    public void excluir(Long id) {

        if (!contaRepository.existsById(id)) {
            log.warn("Tentativa de excluir conta inexistente. ID: {}", id);
            throw new RuntimeException("Conta não encontrado");
        }

        contaRepository.deleteById(id);

        log.info("Conta excluído com sucesso. ID: {}", id);

    }
}
