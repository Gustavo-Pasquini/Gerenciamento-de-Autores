package unicesumar.gerenciamento_de_autores.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import unicesumar.gerenciamento_de_autores.models.AutorModel;

public interface AutorRepository extends JpaRepository<AutorModel, Long> {
}
