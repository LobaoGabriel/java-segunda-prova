package farmacia;

public class ItemVenda {

    private Medicamento medicamento;
    private int quantidade;
    private double precoUnitario; // preço no momento da venda (histórico)

    // ─── Construtor ───────────────────────────────────────────────────────────
    public ItemVenda(Medicamento medicamento, int quantidade) {
        this.medicamento = medicamento;
        this.quantidade = quantidade;
        this.precoUnitario = medicamento.getPrecoVenda(); // snapshot do preço atual
    }

    // ─── Getters e Setters ────────────────────────────────────────────────────
    public Medicamento getMedicamento() { return medicamento; }
    public void setMedicamento(Medicamento medicamento) { this.medicamento = medicamento; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }

    // ─── Métodos auxiliares ───────────────────────────────────────────────────
    public double getSubtotal() {
        return precoUnitario * quantidade;
    }

    public double getLucroItem() {
        return (precoUnitario - medicamento.getPrecoCompra()) * quantidade;
    }

    // ─── toString ─────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format("  %-30s  %3dx  R$ %7.2f  =  R$ %8.2f",
            medicamento.getNome(), quantidade, precoUnitario, getSubtotal());
    }
}
