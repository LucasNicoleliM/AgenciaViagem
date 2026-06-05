package br.com.agencia.agencia_viagem.controller;

import br.com.agencia.agencia_viagem.model.Destino;
import br.com.agencia.agencia_viagem.service.DestinoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/destinos")
public class DestinoController {

    @Autowired
    private DestinoService service;

    @PostMapping
    public Destino cadastrar(@RequestBody Destino destino) {
        return service.cadastrar(destino);
    }

    @GetMapping
    public List<Destino> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/pesquisar")
    public List<Destino> pesquisar(@RequestParam String termo) {
        return service.pesquisar(termo);
    }

    @GetMapping("/{id}")
    public Destino buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .orElse(null);
    }

    @PatchMapping("/{id}/avaliar")
    public Destino avaliar(
            @PathVariable Long id,
            @RequestParam int nota) {

        return service.avaliar(id, nota);
    }

    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Long id) {

        boolean removido = service.excluir(id);

        if (removido) {
            return "Destino removido com sucesso";
        }

        return "Destino não encontrado";
    }
}