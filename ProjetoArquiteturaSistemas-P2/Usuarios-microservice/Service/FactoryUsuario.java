package Service;
import Model.*;
import Repository.UsuariosRepository;

public class FactoryUsuario {
    private UsuariosRepository repositorio;

    public Usuario createUsuario(byte tipo, String nome, String matricula, String senha) {

        if (tipo == 1) {
            return new Professor(nome, matricula, senha);
        }
        if (tipo == 2) {
            return new Atendente(nome, matricula, senha);
        }
        throw new IllegalArgumentException(
                "Tipo inválido. Informe 1 para Professor ou 2 para Atendente."
        );

    }


}