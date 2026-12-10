package br.com.meumundo.Controller;
import org.springframework.web.server.ResponseStatusException;
import br.com.meumundo.Bo.HistoriaBo; import br.com.meumundo.Model.Historia; import br.com.meumundo.Repository.*; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.time.LocalDateTime; import java.util.List;
@RestController @RequestMapping("/api/historias") public class HistoriaController {
 private final HistoriaRepository repo; private final UsuarioRepository usuarios; private final HistoriaBo bo; private final ElementoHistoriaRepository elementos;
 public HistoriaController(HistoriaRepository repo,UsuarioRepository usuarios,HistoriaBo bo,ElementoHistoriaRepository elementos){this.repo=repo;this.usuarios=usuarios;this.bo=bo;this.elementos=elementos;}
 @GetMapping public List<Historia> listar(@RequestParam(required=false) Long usuarioId){return usuarioId==null?repo.findAll():repo.findByUsuarioCodUsuarioOrderByDataCriacaoDesc(usuarioId);}
 @GetMapping("/{id}") public Historia buscar(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"História não encontrada"));}
 @PostMapping public ResponseEntity<Historia> criar(@RequestParam Long usuarioId,@RequestBody Historia h){h.setUsuario(usuarios.findById(usuarioId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Usuário não encontrado")));bo.validarHistoria(h);if(h.getDataCriacao()==null)h.setDataCriacao(LocalDateTime.now());return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(h));}
 @GetMapping("/{id}/elementos") public List<br.com.meumundo.Model.ElementoHistoria> elementos(@PathVariable Long id){return elementos.findByHistoriaCodHistoriaOrderByOrdem(id);}
 @PutMapping("/{id}") public Historia atualizar(@PathVariable Long id,@RequestBody Historia dados){Historia historia=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"História não encontrada"));historia.setTitulo(dados.getTitulo());historia.setDescricao(dados.getDescricao());bo.validarHistoria(historia);historia.setDataAtualizacao(LocalDateTime.now());return repo.save(historia);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){if(!repo.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"História não encontrada");repo.deleteById(id);}
}
