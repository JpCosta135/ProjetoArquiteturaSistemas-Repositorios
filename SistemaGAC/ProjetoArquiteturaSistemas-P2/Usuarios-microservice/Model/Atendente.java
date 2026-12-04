package Model;

public class Atendente extends Usuario {

    public Atendente(String nome, String matricula, String senha) {
        super(nome,matricula,senha);
    }

    @Override
    public boolean carregarPermissoes(String senha) {
        if (senha.equals(this.getSenha())) {
            System.out.println("Atendente "+getNome()+ " autenticado com sucesso");
            return true;
        } else {
            System.out.println("Atendente "+getNome()+ " não pode ser autenticado");
            return false;
        }
    }

    @Override
    public String toString() {
        return super.toString()+ " Atendente ";
    }

}