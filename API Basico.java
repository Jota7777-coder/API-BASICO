package com.exemplo.apijogos; 

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.persistence.*;
import java.util.List;


@SpringBootApplication
public class ApiJogosApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApiJogosApplication.class, args);
        System.out.println("\n🚀 API de Jogos rodando com sucesso em http://localhost:8080/api/jogos\n");
    }
}


@Entity
@Table(name = "jogos")
class Jogo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String desenvolvedora;
    private Integer anoLancamento;

    public Jogo() {} 

    public Jogo(String titulo, String desenvolvedora, Integer anoLancamento) {
        this.titulo = titulo;
        this.desenvolvedora = desenvolvedora;
        this.anoLancamento = anoLancamento;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDesenvolvedora() { return desenvolvedora; }
    public void setDesenvolvedora(String desenvolvedora) { this.desenvolvedora = desenvolvedora; }
    public Integer getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(Integer anoLancamento) { this.anoLancamento = anoLancamento; }
}


@Repository
interface JogoRepository extends JpaRepository<Jogo, Long> {
}


@RestController
@RequestMapping("/api/jogos")
class JogoController {

    @Autowired
    private JogoRepository repository;

    /
    @PostMapping
    public Jogo criarJogo(@RequestBody Jogo jogo) {
        return repository.save(jogo);
    }

   
    @GetMapping
    public List<Jogo> listarJogos() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jogo> buscarJogo(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<Jogo> atualizarJogo(@PathVariable Long id, @RequestBody Jogo dados) {
        return repository.findById(id)
                .map(jogo -> {
                    jogo.setTitulo(dados.getTitulo());
                    jogo.setDesenvolvedora(dados.getDesenvolvedora());
                    jogo.setAnoLancamento(dados.getAnoLancamento());
                    return ResponseEntity.ok(repository.save(jogo));
                })
                .orElse(ResponseEntity.notFound().build());
    }

   
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarJogo(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}