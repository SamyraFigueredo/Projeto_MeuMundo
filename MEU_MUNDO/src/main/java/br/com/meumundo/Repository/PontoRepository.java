package br.com.meumundo.Repository;
import br.com.meumundo.Model.Ponto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PontoRepository extends JpaRepository<Ponto,Long> { List<Ponto> findByTracoCodTracoOrderByOrdem(Long codTraco); }
