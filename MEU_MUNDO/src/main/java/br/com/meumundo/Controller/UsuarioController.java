package br.com.meumundo.Controller;
import org.springframework.web.server.ResponseStatusException;
import br.com.meumundo.Bo.UsuarioBo;
import br.com.meumundo.Model.Usuario;
import br.com.meumundo.Repository.UsuarioRepository;
import br.com.meumundo.Vo.UsuarioVo;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;
@RestController @RequestMapping("/api/usuarios")
public class UsuarioController {
 private final UsuarioRepository repository; private final UsuarioBo bo;
 public UsuarioController(UsuarioRepository repository,UsuarioBo bo){this.repository=repository;this.bo=bo;}
 @GetMapping public List<UsuarioVo> listar(){return repository.findAll().stream().map(UsuarioVo::fromUsuario).collect(Collectors.toList());}
 @GetMapping("/{id}") public UsuarioVo buscar(@PathVariable Long id){return UsuarioVo.fromUsuario(repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Usuário não encontrado")));}
 @PostMapping public ResponseEntity<UsuarioVo> criar(@RequestBody Usuario usuario){bo.validarUsuario(usuario); if(usuario.getDataCadastro()==null) usuario.setDataCadastro(java.time.LocalDateTime.now()); return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioVo.fromUsuario(repository.save(usuario)));}
 @PutMapping("/{id}") public UsuarioVo atualizar(@PathVariable Long id,@RequestBody Usuario dados){Usuario usuario=repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Usuário não encontrado"));usuario.setNome(dados.getNome());usuario.setEmail(dados.getEmail());usuario.setPerfil(dados.getPerfil());if(dados.getSenhaHash()!=null&&!dados.getSenhaHash().isBlank())usuario.setSenhaHash(dados.getSenhaHash());bo.validarUsuario(usuario);return UsuarioVo.fromUsuario(repository.save(usuario));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Usuário não encontrado");repository.deleteById(id);}
}
