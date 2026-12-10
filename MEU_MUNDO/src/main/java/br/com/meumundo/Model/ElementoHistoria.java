package br.com.meumundo.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
@Entity @Table(name="TB_HISTORIA_ELEMENTO",uniqueConstraints=@UniqueConstraint(name="UK_HE_ORDEM",columnNames={"COD_HISTORIA","ORDEM"}))
public class ElementoHistoria {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long codElementoHistoria; @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="COD_HISTORIA",nullable=false) @JsonIgnore private Historia historia; @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="COD_ELEMENTO",nullable=false) private ElementoVisual elementoVisual; @Column(nullable=false) private Integer ordem;
 public ElementoHistoria(){} public ElementoHistoria(Historia h,ElementoVisual e,Integer o){historia=h;elementoVisual=e;ordem=o;} public Long getCodElementoHistoria(){return codElementoHistoria;} public void setCodElementoHistoria(Long v){codElementoHistoria=v;} public Historia getHistoria(){return historia;} public void setHistoria(Historia v){historia=v;} public ElementoVisual getElementoVisual(){return elementoVisual;} public void setElementoVisual(ElementoVisual v){elementoVisual=v;} public Integer getOrdem(){return ordem;} public void setOrdem(Integer v){ordem=v;}
}
