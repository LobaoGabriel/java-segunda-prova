package farmacia;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Medicamento {

    private String codigo;
    private String nome;
    private String descricao;
    private String codigoFornecedor;
    private double precoCompra;
    private double precoVenda;
    private int quantidadeEstoque;
    private LocalDate dataValidade;
    private boolean necessitaReceita;

    // ─── Construtor ───────────────────────────────────────────────────────────
    public Medicamento(String codigo, String nome, String descricao,
                       String codigoFornecedor, double precoCompra,
                       double precoVenda, int quantidadeEstoque,
                       LocalDate dataValidade, boolean necessitaReceita) {
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        this.codigoFornecedor = codigoFornecedor;
        this.precoCompra = precoCompra;
        this.precoVenda = precoVenda;
        this.quantidadeEstoque = quantidadeEstoque;
        this.dataValidade = dataValidade;
        this.necessitaReceita = necessitaReceita;
    }

    // ─── Getters e Setters ────────────────────────────────────────────────────
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getCodigoFornecedor() { return codigoFornecedor; }
    public void setCodigoFornecedor(String codigoFornecedor) { this.codigoFornecedor = codigoFornecedor; }

    public double getPrecoCompra() { return precoCompra; }
    public void setPrecoCompra(double precoCompra) { this.precoCompra = precoCompra; }

    public double getPrecoVenda() { return precoVenda; }
    public void setPrecoVenda(double precoVenda) { this.precoVenda = precoVenda; }

    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public void setQuantidadeEstoque(int quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }

    public LocalDate getDataValidade() { return dataValidade; }
    public void setDataValidade(LocalDate dataValidade) { this.dataValidade = dataValidade; }

    public boolean isNecessitaReceita() { return necessitaReceita; }
    public void setNecessitaReceita(boolean necessitaReceita) { this.necessitaReceita = necessitaReceita; }

    // ─── Métodos auxiliares ───────────────────────────────────────────────────
    public boolean estaVencido() {
        return LocalDate.now().isAfter(dataValidade);
    }

    public boolean estoqueAbaixoDe(int minimo) {
        return quantidadeEstoque < minimo;
    }

    public double getLucroUnitario() {
        return precoVenda - precoCompra;
    }

    // ─── toString ─────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format(
            "┌─ Medicamento ─────────────────────────\n" +
            "│ Código     : %s\n" +
            "│ Nome       : %s\n" +
            "│ Descrição  : %s\n" +
            "│ Preço Comp.: R$ %.2f\n" +
            "│ Preço Vend.: R$ %.2f\n" +
            "│ Estoque    : %d unidades\n" +
            "│ Validade   : %s%s\n" +
            "│ Receita    : %s\n" +
            "└───────────────────────────────────────",
            codigo, nome, descricao,
            precoCompra, precoVenda,
            quantidadeEstoque,
            dataValidade.format(fmt), estaVencido() ? " *** VENCIDO ***" : "",
            necessitaReceita ? "Sim" : "Não"
        );
    }
}
