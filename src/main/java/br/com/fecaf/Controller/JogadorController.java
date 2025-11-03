package br.com.fecaf.Controller;

import br.com.fecaf.Model.Jogador;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/carros")
@CrossOrigin(origins = "*", allowedHeaders = "*")

public class JogadorController {

    private List<Jogador> jogadores = new ArrayList<>();

    @PostConstruct
    public void carregarJson() {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            InputStream inputStream = getClass()
                    .getResourceAsStream("/data/jogadores.json");

            jogadores = objectMapper.readValue(inputStream, new TypeReference<List<Jogador>>() {});
            System.out.println("✅ JSON de carros carregado com sucesso: " + jogadores.size() + " jogadores.");
        } catch (Exception e) {
            System.err.println("❌ Erro ao carregar o JSON de carros: " + e.getMessage());
        }
    }

    @GetMapping
    public List<Jogador> listarJogadores() {
        return jogadores;
    }

    // ✅ GET /api/v1/jogadores/{id} - buscar por ID
    @GetMapping("/{id}")
    public Jogador buscarPorId(@PathVariable int id) {
        Optional<Jogador> jogador = jogadores.stream()
                .filter(j -> j.getId() == id)
                .findFirst();

        return jogador.orElse(null); // retorna null se não encontrar (pode usar ResponseEntity depois)
    }

    // ---------------------- POST ----------------------

    // ✅ POST /api/v1/jogadores - adicionar novo jogador
    @PostMapping
    public Jogador adicionarJogador(@RequestBody Jogador novoJogador) {
        int novoId = jogadores.stream()
                .mapToInt(Jogador::getId)
                .max()
                .orElse(0) + 1;

        novoJogador.setId(novoId);
        jogadores.add(novoJogador);
        return novoJogador;
    }

    // ---------------------- PUT ----------------------

    // ✅ PUT /api/v1/jogadores/{id} - atualizar jogador existente
    @PutMapping("/{id}")
    public Jogador atualizarJogador(@PathVariable int id, @RequestBody Jogador jogadorAtualizado) {
        for (int i = 0; i < jogadores.size(); i++) {
            if (jogadores.get(i).getId() == id) {
                jogadorAtualizado.setId(id);
                jogadores.set(i, jogadorAtualizado);
                return jogadorAtualizado;
            }
        }
        return null; // se não achar o jogador
    }

    // ---------------------- DELETE ----------------------

    // ✅ DELETE /api/v1/jogadores/{id} - remover jogador
    @DeleteMapping("/{id}")
    public String removerJogador(@PathVariable int id) {
        boolean removido = jogadores.removeIf(j -> j.getId() == id);
        return removido ? "Jogador removido com sucesso!" : "Jogador não encontrado.";
    }
}


