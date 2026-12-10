package br.com.meumundo.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="TB_IMAGEM")
public class Imagem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long codImagem; @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="COD_USUARIO") @JsonIgnore private Usuario usuario; @Column(nullable=false,length=150) private String nome; @Column(length=500) private String descricao; @Column(nullable=false,length=500) private String caminhoImagem; @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private OrigemImagem origem; @Column(nullable=false) private LocalDateTime dataCadastro;
 public Imagem(){} public Long getCodImagem(){return codImagem;} public void setCodImagem(Long v){codImagem=v;} public Usuario getUsuario(){return usuario;} public void setUsuario(Usuario v){usuario=v;} public String getNome(){return nome;} public void setNome(String v){nome=v;} public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;} public String getCaminhoImagem(){return caminhoImagem;} public void setCaminhoImagem(String v){caminhoImagem=v;} public OrigemImagem getOrigem(){return origem;} public void setOrigem(OrigemImagem v){origem=v;} public LocalDateTime getDataCadastro(){return dataCadastro;} public void setDataCadastro(LocalDateTime v){dataCadastro=v;}
}
