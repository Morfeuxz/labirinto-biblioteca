package br.com.morfeu.repository;

import br.com.morfeu.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    Optional<Livro> findByIsbn(String isbn);
    List<Livro> findByEditora(String editora);
    List<Livro> findByQuantidadeDisponivelGreaterThanEqual(Integer quantidade);
    long countByEditora(String editora);
    boolean existsByIsbn(String isbn);
}
