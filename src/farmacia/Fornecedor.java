package farmacia;

public class Fornecedor {

    private String cnpj;
    private String nomeEmpresa;
    private String nomeContato;
    private String telefone;
    private String email;
    private String endereco;

    // ─── Construtor ───────────────────────────────────────────────────────────
    public Fornecedor(String cnpj, String nomeEmpresa, String nomeContato,
                      String telefone, String email, String endereco) {
        this.cnpj = cnpj;
        this.nomeEmpresa = nomeEmpresa;
        this.nomeContato = nomeContato;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    // ─── Getters e Setters ────────────────────────────────────────────────────
    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getNomeEmpresa() { return nomeEmpresa; }
    public void setNomeEmpresa(String nomeEmpresa) { this.nomeEmpresa = nomeEmpresa; }

    public String getNomeContato() { return nomeContato; }
    public void setNomeContato(String nomeContato) { this.nomeContato = nomeContato; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    // ─── toString ─────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format(
            "┌─ Fornecedor ───────────────────────────\n" +
            "│ CNPJ       : %s\n" +
            "│ Empresa    : %s\n" +
            "│ Contato    : %s\n" +
            "│ Telefone   : %s\n" +
            "│ Email      : %s\n" +
            "│ Endereço   : %s\n" +
            "└───────────────────────────────────────",
            cnpj, nomeEmpresa, nomeContato,
            telefone, email, endereco
        );
    }
}
