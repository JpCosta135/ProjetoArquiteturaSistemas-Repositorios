package Model;
import java.time.LocalDateTime;

public class Emprestimo {
    private String matricula;
    private final String codigo;
    private final String sala;
    private final String bloco;
    private final String turno;
    private final LocalDateTime dataRetirada;
    private LocalDateTime dataDevolucao;

    public Emprestimo(String matricula, String codigo, String sala, String bloco, String turno) {
        this.matricula = matricula;
        this.codigo = codigo;
        this.sala = sala;
        this.bloco = bloco;
        this.turno = turno;
        this.dataRetirada = LocalDateTime.now();
    }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getCodigo() { return codigo; }
    public String getSala() { return sala; }
    public String getBloco() { return bloco; }
    public String getTurno() { return turno; }
    public LocalDateTime getDataRetirada() { return dataRetirada; }
    public LocalDateTime getDataDevolucao() { return dataDevolucao; }

    public boolean isAtivo() { return dataDevolucao == null; }
    public void encerrar() { this.dataDevolucao = LocalDateTime.now(); }


}