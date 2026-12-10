package br.com.meumundo.Repository;
import br.com.meumundo.Model.ElementoHistoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ElementoHistoriaRepository extends JpaRepository<ElementoHistoria,Long> { List<ElementoHistoria> findByHistoriaCodHistoriaOrderByOrdem(Long codHistoria); }
