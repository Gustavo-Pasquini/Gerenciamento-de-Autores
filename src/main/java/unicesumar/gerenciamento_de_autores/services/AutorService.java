package unicesumar.gerenciamento_de_autores.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import unicesumar.gerenciamento_de_autores.models.AutorModel;
import unicesumar.gerenciamento_de_autores.repositories.AutorRepository;

import java.util.List;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public AutorModel criarPedido(AutorModel pedidoModel) {
        return autorRepository.save(pedidoModel);
    }

    public List<AutorModel> listarPedidos() {
        return autorRepository.findAll();
    }

    public AutorModel listarPedidoPorId(Long id) {
        return autorRepository.findById(id).get();
    }

    public void deletarPedidoPorId(Long id) {
        autorRepository.deleteById(id);
    }

}
