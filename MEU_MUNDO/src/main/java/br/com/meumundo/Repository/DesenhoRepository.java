package br.com.meumundo.Repository;
import br.com.meumundo.Model.Desenho;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DesenhoRepository extends JpaRepository<Desenho,Long> { List<Desenho> findByUsuarioCodUsuarioOrderByDataCriacaoDesc(Long codUsuario); }
