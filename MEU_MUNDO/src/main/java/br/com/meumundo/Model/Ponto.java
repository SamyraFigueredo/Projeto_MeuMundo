package br.com.meumundo.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
@Entity @Table(name="TB_PONTO",uniqueConstraints=@UniqueConstraint(name="UK_PONTO_ORDEM",columnNames={"COD_TRACO","ORDEM"}))
public class Ponto {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long codPonto; @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="COD_TRACO",nullable=false) @JsonIgnore private Traco traco; @Column(name="COORDENADA_X",nullable=false) private Double coordenadaX; @Column(name="COORDENADA_Y",nullable=false) private Double coordenadaY; @Column(nullable=false) private Integer ordem;
 public Long getCodPonto(){return codPonto;} public void setCodPonto(Long v){codPonto=v;} public Traco getTraco(){return traco;} public void setTraco(Traco v){traco=v;} public Double getCoordenadaX(){return coordenadaX;} public void setCoordenadaX(Double v){coordenadaX=v;} public Double getCoordenadaY(){return coordenadaY;} public void setCoordenadaY(Double v){coordenadaY=v;} public Integer getOrdem(){return ordem;} public void setOrdem(Integer v){ordem=v;}
}
