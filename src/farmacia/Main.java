package farmacia;

import java.time.LocalDate;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Farmacia farmacia = new Farmacia("Farmácia Saúde & Bem-Estar");

        // ─── Cadastro inicial de funcionários (antes do login) ────────────────
        // Primeiro funcionário é inserido diretamente (bootstrap do sistema)
        Funcionario admin = new Funcionario("ADM001", "Carlos Admin", "111.111.111-11",
            "admin123", NivelAcesso.ADMIN, 5000.00);
        farmacia.listarFuncionarios().add(admin); // direto, sem verificação de acesso

        Funcionario gerente = new Funcionario("GER001", "Ana Gerente", "222.222.222-22",
            "ger123", NivelAcesso.GERENTE, 3500.00);
        farmacia.listarFuncionarios().add(gerente);

        Funcionario atendente = new Funcionario("ATD001", "Lucas Atendente", "333.333.333-33",
            "atd123", NivelAcesso.ATENDENTE, 1800.00);
        farmacia.listarFuncionarios().add(atendente);

        // ─── Login ────────────────────────────────────────────────────────────
        System.out.println("=== SISTEMA FARMÁCIA — LOGIN ===");
        farmacia.login("GER001", "ger123");
        System.out.println();

        // ─── Cadastro de Fornecedores ─────────────────────────────────────────
        Fornecedor f1 = new Fornecedor("12.345.678/0001-90", "Distribuidora Saúde Ltda.",
            "Marcos Lima", "(83) 99999-1111", "contato@saude.com", "Rua das Flores, 100 - JP/PB");
        Fornecedor f2 = new Fornecedor("98.765.432/0001-10", "FarmaSupply S.A.",
            "Patrícia Silva", "(83) 99999-2222", "vendas@farmasupply.com", "Av. Central, 500 - JP/PB");
        farmacia.cadastrarFornecedor(f1);
        farmacia.cadastrarFornecedor(f2);
        System.out.println();

        // ─── Cadastro de Medicamentos ─────────────────────────────────────────
        farmacia.cadastrarMedicamento(new Medicamento(
            "MED001", "Paracetamol 500mg", "Analgésico e antitérmico",
            "12.345.678/0001-90", 0.80, 2.50, 200,
            LocalDate.of(2027, 6, 15), false));

        farmacia.cadastrarMedicamento(new Medicamento(
            "MED002", "Amoxicilina 500mg", "Antibiótico de amplo espectro",
            "12.345.678/0001-90", 4.00, 12.90, 80,
            LocalDate.of(2025, 3, 10), true));  // já vencido (para demo)

        farmacia.cadastrarMedicamento(new Medicamento(
            "MED003", "Ibuprofeno 400mg", "Anti-inflamatório",
            "98.765.432/0001-10", 1.20, 4.80, 150,
            LocalDate.of(2026, 8, 20), false));

        farmacia.cadastrarMedicamento(new Medicamento(
            "MED004", "Losartana 50mg", "Anti-hipertensivo",
            "98.765.432/0001-10", 0.50, 1.90, 300,
            LocalDate.of(2028, 1, 5), false));

        farmacia.cadastrarMedicamento(new Medicamento(
            "MED005", "Azitromicina 500mg", "Antibiótico macrolídeo",
            "12.345.678/0001-90", 5.00, 18.50, 40,
            LocalDate.now().plusDays(20),        // vence em breve
            true));
        System.out.println();

        // ─── Cadastro de Clientes ─────────────────────────────────────────────
        Cliente c1 = new Cliente("123.456.789-00", "Maria Oliveira",
            "(83) 99888-1234", "maria@email.com", "Rua A, 10 - João Pessoa/PB");
        Cliente c2 = new Cliente("987.654.321-00", "João Santos",
            "(83) 99777-5678", "joao@email.com", "Rua B, 20 - João Pessoa/PB");
        farmacia.cadastrarCliente(c1);
        farmacia.cadastrarCliente(c2);
        System.out.println();

        // ─── Registro de Vendas ───────────────────────────────────────────────
        Funcionario logado = farmacia.getFuncionarioLogado();

        // Venda 1
        Venda venda1 = new Venda(c1, logado, FormaPagamento.PIX);
        venda1.adicionarItem(new ItemVenda(
            farmacia.buscarMedicamentoPorCodigo("MED001"), 3));
        venda1.adicionarItem(new ItemVenda(
            farmacia.buscarMedicamentoPorCodigo("MED003"), 2));
        venda1.setDesconto(1.50);
        farmacia.registrarVenda(venda1);

        // Venda 2
        Venda venda2 = new Venda(c2, logado, FormaPagamento.CARTAO_CREDITO);
        venda2.adicionarItem(new ItemVenda(
            farmacia.buscarMedicamentoPorCodigo("MED004"), 10));
        farmacia.registrarVenda(venda2);

        // Venda 3 — sem cliente cadastrado
        Venda venda3 = new Venda(null, logado, FormaPagamento.DINHEIRO);
        venda3.adicionarItem(new ItemVenda(
            farmacia.buscarMedicamentoPorCodigo("MED001"), 1));
        farmacia.registrarVenda(venda3);

        // ─── Relatórios ───────────────────────────────────────────────────────
        farmacia.relatorioEstoque();            // Bubble Sort por nome
        farmacia.relatorioProdutosVencidos();   // Bubble Sort por validade
        farmacia.relatorioVendas();             // Bubble Sort por valor
        farmacia.relatorioLucroMensal(
            LocalDate.now().getMonthValue(),
            LocalDate.now().getYear());

        // ─── Demonstração de toString ─────────────────────────────────────────
        System.out.println("\n=== toString das entidades ===\n");
        System.out.println(farmacia.buscarMedicamentoPorCodigo("MED001"));
        System.out.println();
        System.out.println(c1);
        System.out.println();
        System.out.println(f1);
        System.out.println();
        System.out.println(farmacia.getFuncionarioLogado());
        System.out.println();
        System.out.println(venda1);
        System.out.println();
        System.out.println(farmacia);
    }

    // =========================================================================
    //  MENU INTERATIVO (opcional — substituir main() acima pelo bloco abaixo)
    // =========================================================================
    static void menuPrincipal(Farmacia farmacia, Scanner sc) {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║   FARMÁCIA — MENU PRINCIPAL  ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║ 1. Medicamentos (CRUD)       ║");
        System.out.println("║ 2. Clientes (CRUD)           ║");
        System.out.println("║ 3. Fornecedores (CRUD)       ║");
        System.out.println("║ 4. Funcionários (CRUD)       ║");
        System.out.println("║ 5. Nova Venda                ║");
        System.out.println("║ 6. Relatório de Estoque      ║");
        System.out.println("║ 7. Produtos Vencidos         ║");
        System.out.println("║ 8. Relatório de Vendas       ║");
        System.out.println("║ 9. Lucro Mensal              ║");
        System.out.println("║ 0. Sair / Logout             ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.print("Opção: ");
    }
}
