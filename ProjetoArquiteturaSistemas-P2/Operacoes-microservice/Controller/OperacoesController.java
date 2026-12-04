package Controller;

import Model.Emprestimo;
import Service.EmprestimoService;

public class OperacoesController {
    private final EmprestimoService service;

    public OperacoesController(EmprestimoService service) {
        this.service = service;
    }

    public Emprestimo realizarEmprestimo(String matriculaAtendente, String matriculaProfessor,
                                         String codigo, String sala, String bloco, String turno) {
        return service.emprestar(matriculaAtendente, matriculaProfessor, codigo, sala, bloco, turno);
    }
    public Emprestimo realizarDevolucao(String matriculaAtendente, String codigo) {
        return service.devolver(matriculaAtendente, codigo);
    }
    public Emprestimo realizarPermutacao(String matriculaOrigem, String matriculaDestino) {
        return service.permutar(matriculaOrigem, matriculaDestino);
    }
}