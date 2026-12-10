package br.com.meumundo.Controller;

import br.com.meumundo.Bo.ElementoVisualBo;
import br.com.meumundo.Model.ElementoVisual;
import br.com.meumundo.Model.TipoElementoVisual;
import br.com.meumundo.Repository.ElementoVisualRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/elementos-visuais")
public class ElementoVisualController {
    private final ElementoVisualRepository repo;
    private final ElementoVisualBo bo;

    public ElementoVisualController(ElementoVisualRepository repo, ElementoVisualBo bo) { this.repo = repo; this.bo = bo; }
    @GetMapping public List<ElementoVisual> listar(@RequestParam(required = false) TipoElementoVisual tipo) { return tipo == null ? repo.findByAtivo("S") : repo.findByTipoAndAtivo(tipo, "S"); }
    @PostMapping public ElementoVisual criar(@RequestBody ElementoVisual elemento) { bo.validarElementoVisual(elemento); return repo.save(elemento); }
    @PutMapping("/{id}") public ElementoVisual atualizar(@PathVariable Long id, @RequestBody ElementoVisual dados) { ElementoVisual elemento = encontrar(id); elemento.setNome(dados.getNome()); elemento.setDescricao(dados.getDescricao()); elemento.setTipo(dados.getTipo()); elemento.setCaminhoImagem(dados.getCaminhoImagem()); bo.validarElementoVisual(elemento); return repo.save(elemento); }
    @PatchMapping("/{id}/ativo") public ElementoVisual alterarAtivo(@PathVariable Long id, @RequestParam boolean ativo) { ElementoVisual elemento = encontrar(id); elemento.setAtivo(ativo ? "S" : "N"); return repo.save(elemento); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id) { if (!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Elemento visual não encontrado"); repo.deleteById(id); }
    private ElementoVisual encontrar(Long id) { return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Elemento visual não encontrado")); }
}
