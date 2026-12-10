package br.com.meumundo.Model;
import jakarta.persistence.*;
import java.util.*;
@Entity @Table(name="TB_TRACO",uniqueConstraints=@UniqueConstraint(name="UK_TRACO_ORDEM",columnNames={"COD_DESENHO","ORDEM"}))
public class Traco {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long codTraco; @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="COD_DESENHO",nullable=false) private Desenho desenho; @Column(length=30) private String cor; @Column(nullable=false) private Double espessura; @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Ferramenta ferramenta; @Column(nullable=false) private Integer ordem; @OneToMany(mappedBy="traco",cascade=CascadeType.ALL,orphanRemoval=true) @OrderBy("ordem ASC") private List<Ponto> pontos=new ArrayList<>();
 public Long getCodTraco(){return codTraco;} public void setCodTraco(Long v){codTraco=v;} public Desenho getDesenho(){return desenho;} public void setDesenho(Desenho v){desenho=v;} public String getCor(){return cor;} public void setCor(String v){cor=v;} public Double getEspessura(){return espessura;} public void setEspessura(Double v){espessura=v;} public Ferramenta getFerramenta(){return ferramenta;} public void setFerramenta(Ferramenta v){ferramenta=v;} public Integer getOrdem(){return ordem;} public void setOrdem(Integer v){ordem=v;} public List<Ponto> getPontos(){return pontos;} public void setPontos(List<Ponto> v){pontos=v;}
}
