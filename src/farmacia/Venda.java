package farmacia;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Venda {

    private static int contadorVendas = 1;

    private String codigo;
    private Cliente cliente;
    private Funcionario funcionario;
    private List<ItemVenda> itens;
    private LocalDateTime dataHora;
    private double desconto;
    private FormaPagamento formaPagamento;

    // ─── Construtor ───────────────────────────────────────────────────────────
    public Venda(Cliente cliente, Funcionario funcionario, FormaPagamento formaPagamento) {
        this.codigo = String.format("VDA-%04d", contadorVendas++);
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.formaPagamento = formaPagamento;
        this.itens = new ArrayList<>();
        this.dataHora = LocalDateTime.now();
        this.desconto = 0.0;
    }

    
    public String getCodigo() { return codigo; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Funcionario getFuncionario() { return funcionario; }
    public void setFuncionario(Funcionario funcionario) { this.funcionario = funcionario; }

    public List<ItemVenda> getItens() { return itens; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public double getDesconto() { return desconto; }
    public void setDesconto(double desconto) { this.desconto = desconto; }

    public FormaPagamento getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(FormaPagamento formaPagamento) { this.formaPagamento = formaPagamento; }


    public void adicionarItem(ItemVenda item) {
        itens.add(item);
    }

    public double getTotalBruto() {
        double total = 0;
        for (ItemVenda item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public double getTotalLiquido() {
        return getTotalBruto() - desconto;
    }

    public double getLucroTotal() {
        double lucro = 0;
        for (ItemVenda item : itens) {
            lucro += item.getLucroItem();
        }
        return lucro - desconto;
    }

    public String gerarComprovante() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        StringBuilder sb = new StringBuilder();

        sb.append("============================================\n");
        sb.append("          FARMÁCIA SAÚDE & BEM-ESTAR        \n");
        sb.append("============================================\n");
        sb.append(String.format("Venda   : %s\n", codigo));
        sb.append(String.format("Data    : %s\n", dataHora.format(fmt)));
        sb.append(String.format("Atendente: %s\n", funcionario.getNome()));
        sb.append(String.format("Cliente : %s\n",
            cliente != null ? cliente.getNome() : "Consumidor Final"));
        sb.append("--------------------------------------------\n");
        sb.append(String.format("%-30s %3s  %8s  %9s\n",
            "Produto", "Qtd", "Un.", "Subtotal"));
        sb.append("--------------------------------------------\n");

        for (ItemVenda item : itens) {
            sb.append(item.toString()).append("\n");
        }

        sb.append("--------------------------------------------\n");
        sb.append(String.format("Total Bruto  : R$ %8.2f\n", getTotalBruto()));
        if (desconto > 0) {
            sb.append(String.format("Desconto     : R$ %8.2f\n", desconto));
        }
        sb.append(String.format("TOTAL LÍQUIDO: R$ %8.2f\n", getTotalLiquido()));
        sb.append(String.format("Pagamento    : %s\n", formaPagamento.getDescricao()));
        sb.append("============================================\n");
        sb.append("       Obrigado pela preferência!           \n");
        sb.append("============================================\n");

        return sb.toString();
    }


    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format(
            "┌─ Venda ────────────────────────────────\n" +
            "│ Código     : %s\n" +
            "│ Data/Hora  : %s\n" +
            "│ Cliente    : %s\n" +
            "│ Atendente  : %s\n" +
            "│ Itens      : %d\n" +
            "│ Total      : R$ %.2f\n" +
            "│ Pagamento  : %s\n" +
            "└───────────────────────────────────────",
            codigo,
            dataHora.format(fmt),
            cliente != null ? cliente.getNome() : "Consumidor Final",
            funcionario.getNome(),
            itens.size(),
            getTotalLiquido(),
            formaPagamento.getDescricao()
        );
    }
}
