package br.com.agencia.agencia_viagem.service;

import br.com.agencia.agencia_viagem.model.Destino;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DestinoService {

    private List<Destino> destinos = new ArrayList<>();

    public Destino cadastrar(Destino destino) {
        destinos.add(destino);
        return destino;
    }

    public List<Destino> listarTodos() {
        return destinos;
    }

    public Optional<Destino> buscarPorId(Long id) {
        return destinos.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst();
    }

    public List<Destino> pesquisar(String termo) {

        List<Destino> resultado = new ArrayList<>();

        for (Destino destino : destinos) {

            if (destino.getNome().toLowerCase().contains(termo.toLowerCase())
                    || destino.getLocalizacao().toLowerCase().contains(termo.toLowerCase())) {

                resultado.add(destino);
            }
        }

        return resultado;
    }

    public Destino avaliar(Long id, int nota) {

        Optional<Destino> optional = buscarPorId(id);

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

            return destino;
        }

        return null;
    }

    public boolean excluir(Long id) {

        return destinos.removeIf(
                destino -> destino.getId().equals(id)
        );
    }
}