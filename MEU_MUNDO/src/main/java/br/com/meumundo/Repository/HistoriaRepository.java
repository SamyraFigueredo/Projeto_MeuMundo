package br.com.meumundo.Repository;
import br.com.meumundo.Model.Historia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface HistoriaRepository extends JpaRepository<Historia,Long> { List<Historia> findByUsuarioCodUsuarioOrderByDataCriacaoDesc(Long codUsuario); }
