package br.com.meumundo.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="TB_DESENHO")
public class Desenho {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long codDesenho;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="COD_USUARIO",nullable=false) @JsonIgnore private Usuario usuario;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="COD_IMAGEM") private Imagem imagem;
 @Column(nullable=false,length=150) private String titulo;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private TipoDesenho tipo=TipoDesenho.LIVRE;
 @Column(name="CAMINHO_PREVIEW",length=500) private String caminhoPreview;
 @Transient private String conteudo;
 @Column(nullable=false) private LocalDateTime dataCriacao;
 private LocalDateTime dataAtualizacao;
 public Desenho(){} public Desenho(String titulo,String conteudo,Usuario usuario){this.titulo=titulo;this.conteudo=conteudo;this.usuario=usuario;this.dataCriacao=LocalDateTime.now();}
 public Long getCodDesenho(){return codDesenho;} public void setCodDesenho(Long v){codDesenho=v;} public String getTitulo(){return titulo;} public void setTitulo(String v){titulo=v;} public String getConteudo(){return conteudo;} public void setConteudo(String v){conteudo=v;} public LocalDateTime getDataCriacao(){return dataCriacao;} public void setDataCriacao(LocalDateTime v){dataCriacao=v;} public Usuario getUsuario(){return usuario;} public void setUsuario(Usuario v){usuario=v;} public Imagem getImagem(){return imagem;} public void setImagem(Imagem v){imagem=v;} public TipoDesenho getTipo(){return tipo;} public void setTipo(TipoDesenho v){tipo=v;} public String getCaminhoPreview(){return caminhoPreview;} public void setCaminhoPreview(String v){caminhoPreview=v;} public LocalDateTime getDataAtualizacao(){return dataAtualizacao;} public void setDataAtualizacao(LocalDateTime v){dataAtualizacao=v;}
}
