package br.com.agencia.agencia_viagem.service;

import br.com.agencia.agencia_viagem.model.Destino;
import br.com.agencia.agencia_viagem.repository.DestinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DestinoService {

    @Autowired
    private DestinoRepository repository;

    public Destino cadastrar(Destino destino) {
        return repository.save(destino);
    }

    public List<Destino> listarTodos() {
        return repository.findAll();
    }

    public Optional<Destino> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Destino> pesquisar(String termo) {

        List<Destino> resultado = repository.findByNomeContainingIgnoreCase(termo);

        resultado.addAll(
                repository.findByLocalizacaoContainingIgnoreCase(termo)
        );

        return resultado;
    }

    public Destino avaliar(Long id, int nota) {

        Optional<Destino> optional = repository.findById(id);

        if (optional.isPresent()) {

            Destino destino = optional.get();

            double somaAtual =
                    destino.getNotaMedia() *
                            destino.getQuantidadeAvaliacoes();

            somaAtual += nota;

            destino.setQuantidadeAvaliacoes(
                    destino.getQuantidadeAvaliacoes() + 1
            );

            destino.setNotaMedia(
                    somaAtual / destino.getQuantidadeAvaliacoes()
            );

            return repository.save(destino);
        }

        return null;
    }

    public boolean excluir(Long id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }

        return false;
    }
}