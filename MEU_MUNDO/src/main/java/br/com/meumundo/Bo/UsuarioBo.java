package br.com.meumundo.Bo;

import br.com.meumundo.Model.Usuario;
import br.com.meumundo.Exception.RegraNegocioException;

import org.springframework.stereotype.Service;

@Service
public class UsuarioBo extends BoBase<Usuario> {

    public void validarUsuario(Usuario usuario) { validar(usuario); }
    @Override
    protected void validarCampos(Usuario usuario) {
        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new RegraNegocioException("O nome do usuário é obrigatório.");
        }
        if (usuario.getEmail() == null || !usuario.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new RegraNegocioException("Informe um e-mail válido.");
        }
        if (usuario.getSenhaHash() == null || usuario.getSenhaHash().isBlank()) {
            throw new RegraNegocioException("A senha é obrigatória.");
        }
        if (usuario.getPerfil() == null) {
            throw new RegraNegocioException("O perfil do usuário é obrigatório.");
        }
    }
    @Override
    protected String tipoDoObjeto() { return "O usuário"; }
}
