package farmacia;

public class Funcionario {

    private String matricula;
    private String nome;
    private String cpf;
    private String senha;
    private NivelAcesso nivelAcesso;
    private double salario;
    private boolean ativo;

    // ─── Construtor ───────────────────────────────────────────────────────────
    public Funcionario(String matricula, String nome, String cpf,
                       String senha, NivelAcesso nivelAcesso, double salario) {
        this.matricula = matricula;
        this.nome = nome;
        this.cpf = cpf;
        this.senha = senha;
        this.nivelAcesso = nivelAcesso;
        this.salario = salario;
        this.ativo = true;
    }

    // ─── Getters e Setters ────────────────────────────────────────────────────
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public NivelAcesso getNivelAcesso() { return nivelAcesso; }
    public void setNivelAcesso(NivelAcesso nivelAcesso) { this.nivelAcesso = nivelAcesso; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    // ─── Método de autenticação ───────────────────────────────────────────────
    public boolean autenticar(String matriculaInformada, String senhaInformada) {
        return this.matricula.equals(matriculaInformada)
            && this.senha.equals(senhaInformada)
            && this.ativo;
    }

    public boolean temPermissao(NivelAcesso nivelMinimo) {
        // Hierarquia: ADMIN > GERENTE > ATENDENTE
        return this.nivelAcesso.ordinal() <= nivelMinimo.ordinal();
    }

    // ─── toString ─────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format(
            "┌─ Funcionário ──────────────────────────\n" +
            "│ Matrícula  : %s\n" +
            "│ Nome       : %s\n" +
            "│ CPF        : %s\n" +
            "│ Nível      : %s\n" +
            "│ Salário    : R$ %.2f\n" +
            "│ Status     : %s\n" +
            "└───────────────────────────────────────",
            matricula, nome, cpf,
            nivelAcesso.getDescricao(),
            salario,
            ativo ? "Ativo" : "Inativo"
        );
    }
}
