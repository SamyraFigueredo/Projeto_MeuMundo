package br.com.meumundo.Repository;
import br.com.meumundo.Model.Traco;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TracoRepository extends JpaRepository<Traco,Long> { List<Traco> findByDesenhoCodDesenhoOrderByOrdem(Long codDesenho); }
