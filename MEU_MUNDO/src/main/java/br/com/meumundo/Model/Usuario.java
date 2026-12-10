package br.com.meumundo.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name = "TB_USUARIO")
public class Usuario {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long codUsuario;
 @Column(nullable=false,length=120) private String nome;
 @Column(nullable=false,unique=true,length=150) private String email;
 @Column(nullable=false,length=255) private String senhaHash;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private PerfilUsuario perfil;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="COD_RESPONSAVEL") @JsonIgnore private Usuario responsavel;
 @Column(nullable=false) private LocalDateTime dataCadastro;
 public Usuario() {}
 public Usuario(String nome,String email,String senhaHash,PerfilUsuario perfil){this.nome=nome;this.email=email;this.senhaHash=senhaHash;this.perfil=perfil;this.dataCadastro=LocalDateTime.now();}
 public boolean isCrianca(){return perfil==PerfilUsuario.CRIANCA;} public boolean isResponsavel(){return perfil==PerfilUsuario.RESPONSAVEL;} public boolean isMediador(){return perfil==PerfilUsuario.MEDIADOR;}
 public Long getCodUsuario(){return codUsuario;} public void setCodUsuario(Long v){codUsuario=v;} public String getNome(){return nome;} public void setNome(String v){nome=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getSenhaHash(){return senhaHash;} public void setSenhaHash(String v){senhaHash=v;} public PerfilUsuario getPerfil(){return perfil;} public void setPerfil(PerfilUsuario v){perfil=v;} public Usuario getResponsavel(){return responsavel;} public void setResponsavel(Usuario v){responsavel=v;} public LocalDateTime getDataCadastro(){return dataCadastro;} public void setDataCadastro(LocalDateTime v){dataCadastro=v;}
}
