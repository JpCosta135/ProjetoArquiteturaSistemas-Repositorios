package Service;
import Client.EquipamentosClient;
import Client.UsuariosClient;
import Model.Emprestimo;
import Repository.OperacoesRepository;

public class EmprestimoService {
    private final OperacoesRepository repositorio;
    private final UsuariosClient usuarios;
    private final EquipamentosClient equipamentos;

    public EmprestimoService(OperacoesRepository repositorio,
                 UsuariosClient usuarios,
                 EquipamentosClient equipamentos) {
        this.repositorio = repositorio;
        this.usuarios = usuarios;
        this.equipamentos = equipamentos;
    }

    public Emprestimo emprestar(String matriculaAtendente, String matriculaProfessor, String codigo,
                                String sala, String bloco, String turno) {
        if (!"Atendente".equals(usuarios.buscarTipo(matriculaAtendente)))
            throw new OperacoesException("Somente atendentes podem realizar empréstimos.");
        if (!"Professor".equals(usuarios.buscarTipo(matriculaProfessor)))
            throw new OperacoesException("Professor não encontrado.");
        if (repositorio.buscarAtivoPorMatricula(matriculaProfessor) != null)
            throw new OperacoesException("O professor já possui um projetor emprestado.");

        Boolean disponivel = equipamentos.estaDisponivel(codigo);
        if (disponivel == null) throw new OperacoesException("Projetor não encontrado.");
        if (!disponivel)        throw new OperacoesException("Projetor indisponível.");

        equipamentos.alterarDisponibilidade(codigo, false);
        try {
            Emprestimo e = new Emprestimo(matriculaProfessor, codigo, sala, bloco, turno);
            repositorio.adicionar(e);
            return e;
        } catch (RuntimeException ex) {
            equipamentos.alterarDisponibilidade(codigo, true);   // desfaz a reserva
            throw ex;
        }
    }

    public Emprestimo devolver(String matriculaAtendente, String codigo) {
        if (!"Atendente".equals(usuarios.buscarTipo(matriculaAtendente)))
            throw new OperacoesException("Somente atendentes podem registrar devoluções.");

        Emprestimo e = repositorio.buscarAtivoPorCodigo(codigo);
        if (e == null)
            throw new OperacoesException("Não há empréstimo ativo para este projetor.");

        e.encerrar();
        equipamentos.alterarDisponibilidade(codigo, true);
        return e;
    }

    public Emprestimo permutar(String matriculaOrigem, String matriculaDestino) {
        Emprestimo e = repositorio.buscarAtivoPorMatricula(matriculaOrigem);
        if (e == null)
            throw new OperacoesException("O professor de origem não possui projetor emprestado.");
        if (!"Professor".equals(usuarios.buscarTipo(matriculaDestino)))
            throw new OperacoesException("Professor de destino não encontrado.");
        if (repositorio.buscarAtivoPorMatricula(matriculaDestino) != null)
            throw new OperacoesException("O professor de destino já possui um projetor.");

        e.setMatricula(matriculaDestino);
        return e;
    }
}