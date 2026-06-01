package farmacia;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {

    private String cpf;
    private String nome;
    private String telefone;
    private String email;
    private String endereco;
    private LocalDate dataCadastro;

    public Cliente(String cpf, String nome, String telefone,
                   String email, String endereco) {
        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
        this.dataCadastro = LocalDate.now();
    }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public LocalDate getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDate dataCadastro) { this.dataCadastro = dataCadastro; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format(
            "┌─ Cliente ──────────────────────────────\n" +
            "│ CPF        : %s\n" +
            "│ Nome       : %s\n" +
            "│ Telefone   : %s\n" +
            "│ Email      : %s\n" +
            "│ Endereço   : %s\n" +
            "│ Cadastro   : %s\n" +
            "└───────────────────────────────────────",
            cpf, nome, telefone, email, endereco,
            dataCadastro.format(fmt)
        );
    }
}
