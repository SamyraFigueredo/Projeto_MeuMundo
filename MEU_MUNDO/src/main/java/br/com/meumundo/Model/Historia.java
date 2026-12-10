package br.com.meumundo.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="TB_HISTORIA")
public class Historia {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long codHistoria;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="COD_USUARIO",nullable=false) @JsonIgnore private Usuario usuario;
 @Column(nullable=false,length=150) private String titulo; @Column(columnDefinition="CLOB") private String descricao;
 @Column(nullable=false) private LocalDateTime dataCriacao; private LocalDateTime dataAtualizacao;
 public Historia(){} public Historia(String titulo,String descricao,Usuario usuario){this.titulo=titulo;this.descricao=descricao;this.usuario=usuario;this.dataCriacao=LocalDateTime.now();}
 public Long getCodHistoria(){return codHistoria;} public void setCodHistoria(Long v){codHistoria=v;} public String getTitulo(){return titulo;} public void setTitulo(String v){titulo=v;} public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;} public LocalDateTime getDataCriacao(){return dataCriacao;} public void setDataCriacao(LocalDateTime v){dataCriacao=v;} public LocalDateTime getDataAtualizacao(){return dataAtualizacao;} public void setDataAtualizacao(LocalDateTime v){dataAtualizacao=v;} public Usuario getUsuario(){return usuario;} public void setUsuario(Usuario v){usuario=v;}
}
