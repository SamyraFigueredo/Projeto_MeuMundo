package br.com.meumundo.Controller;

import br.com.meumundo.Model.Imagem;
import br.com.meumundo.Model.OrigemImagem;
import br.com.meumundo.Repository.ImagemRepository;
import br.com.meumundo.Repository.UsuarioRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/imagens")
public class ImagemController {
    private final ImagemRepository repo;
    private final UsuarioRepository usuarios;

    public ImagemController(ImagemRepository repo, UsuarioRepository usuarios) { this.repo = repo; this.usuarios = usuarios; }
    @GetMapping public List<Imagem> listar(@RequestParam(required = false) Long usuarioId) { return usuarioId == null ? repo.findAll() : repo.findByUsuarioCodUsuarioOrderByDataCadastroDesc(usuarioId); }
    @PostMapping public ResponseEntity<Imagem> criar(@RequestParam(required = false) Long usuarioId, @RequestBody Imagem imagem) { validar(imagem, usuarioId); if (usuarioId != null) imagem.setUsuario(usuarioEncontrado(usuarioId)); if (imagem.getDataCadastro() == null) imagem.setDataCadastro(LocalDateTime.now()); return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(imagem)); }
    @PutMapping("/{id}") public Imagem atualizar(@PathVariable Long id, @RequestBody Imagem dados) { Imagem imagem = encontrar(id); imagem.setNome(dados.getNome()); imagem.setDescricao(dados.getDescricao()); imagem.setCaminhoImagem(dados.getCaminhoImagem()); imagem.setOrigem(dados.getOrigem()); validar(imagem, imagem.getUsuario() == null ? null : imagem.getUsuario().getCodUsuario()); return repo.save(imagem); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id) { if (!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Imagem não encontrada"); repo.deleteById(id); }
    private Imagem encontrar(Long id) { return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Imagem não encontrada")); }
    private br.com.meumundo.Model.Usuario usuarioEncontrado(Long id) { return usuarios.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado")); }
    private void validar(Imagem imagem, Long usuarioId) { if (imagem.getOrigem() == null || imagem.getNome() == null || imagem.getNome().isBlank() || imagem.getCaminhoImagem() == null || imagem.getCaminhoImagem().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome, caminho e origem são obrigatórios"); if (imagem.getOrigem() == OrigemImagem.IMPORTADA && usuarioId == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Imagem importada precisa de usuário"); if (imagem.getOrigem() == OrigemImagem.GALERIA && usuarioId != null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Imagem da galeria não pode ter usuário"); }
}
