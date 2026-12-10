package br.com.meumundo.Repository;
import br.com.meumundo.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ElementoVisualRepository extends JpaRepository<ElementoVisual,Long> { List<ElementoVisual> findByAtivo(String ativo); List<ElementoVisual> findByTipoAndAtivo(TipoElementoVisual tipo,String ativo); }
