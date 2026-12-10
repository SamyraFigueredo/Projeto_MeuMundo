package br.com.meumundo.Repository;
import br.com.meumundo.Model.Imagem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ImagemRepository extends JpaRepository<Imagem,Long> { List<Imagem> findByUsuarioCodUsuarioOrderByDataCadastroDesc(Long codUsuario); }
