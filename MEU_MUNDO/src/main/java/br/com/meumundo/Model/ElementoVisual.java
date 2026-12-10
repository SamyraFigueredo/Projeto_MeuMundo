package br.com.meumundo.Model;
import jakarta.persistence.*;
@Entity @Table(name="TB_ELEMENTO_VISUAL")
public class ElementoVisual {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long codElemento; @Column(nullable=false,length=120) private String nome; @Column(length=500) private String descricao; @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private TipoElementoVisual tipo; @Column(length=500) private String caminhoImagem; @Column(nullable=false,length=1) private String ativo="S";
 public ElementoVisual(){} public ElementoVisual(String nome,String descricao,TipoElementoVisual tipo,String caminhoImagem){this.nome=nome;this.descricao=descricao;this.tipo=tipo;this.caminhoImagem=caminhoImagem;}
 public Long getCodElemento(){return codElemento;} public void setCodElemento(Long v){codElemento=v;} public String getNome(){return nome;} public void setNome(String v){nome=v;} public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;} public TipoElementoVisual getTipo(){return tipo;} public void setTipo(TipoElementoVisual v){tipo=v;} public String getCaminhoImagem(){return caminhoImagem;} public void setCaminhoImagem(String v){caminhoImagem=v;} public String getAtivo(){return ativo;} public void setAtivo(String v){ativo=v;} public boolean isAtivo(){return "S".equalsIgnoreCase(ativo);}
}
