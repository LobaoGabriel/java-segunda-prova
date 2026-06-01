package farmacia;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe central do sistema. Gerencia todas as entidades e operações.
 */
public class Farmacia {

    private String nome;
    private List<Medicamento> medicamentos;
    private List<Cliente>     clientes;
    private List<Fornecedor>  fornecedores;
    private List<Funcionario> funcionarios;
    private List<Venda>       vendas;

    private Funcionario funcionarioLogado; // sessão ativa

    // ─── Construtor ───────────────────────────────────────────────────────────
    public Farmacia(String nome) {
        this.nome = nome;
        this.medicamentos = new ArrayList<>();
        this.clientes     = new ArrayList<>();
        this.fornecedores = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas       = new ArrayList<>();
    }

    // =========================================================================
    //  LOGIN
    // =========================================================================

    public boolean login(String matricula, String senha) {
        for (Funcionario f : funcionarios) {
            if (f.autenticar(matricula, senha)) {
                funcionarioLogado = f;
                System.out.println("Login realizado: " + f.getNome()
                    + " [" + f.getNivelAcesso() + "]");
                return true;
            }
        }
        System.out.println("Matrícula ou senha inválidos.");
        return false;
    }

    public void logout() {
        System.out.println("Sessão encerrada: " + funcionarioLogado.getNome());
        funcionarioLogado = null;
    }

    public Funcionario getFuncionarioLogado() { return funcionarioLogado; }

    private boolean verificarAcesso(NivelAcesso nivelMinimo) {
        if (funcionarioLogado == null) {
            System.out.println("⚠ Nenhum funcionário logado.");
            return false;
        }
        if (!funcionarioLogado.temPermissao(nivelMinimo)) {
            System.out.println("⚠ Acesso negado. Nível mínimo necessário: " + nivelMinimo);
            return false;
        }
        return true;
    }

    // =========================================================================
    //  CRUD — MEDICAMENTO
    // =========================================================================

    public boolean cadastrarMedicamento(Medicamento m) {
        if (!verificarAcesso(NivelAcesso.GERENTE)) return false;
        if (buscarMedicamentoPorCodigo(m.getCodigo()) != null) {
            System.out.println("⚠ Código de medicamento já cadastrado: " + m.getCodigo());
            return false;
        }
        medicamentos.add(m);
        System.out.println("✔ Medicamento cadastrado: " + m.getNome());
        return true;
    }

    public Medicamento buscarMedicamentoPorCodigo(String codigo) {
        for (Medicamento m : medicamentos) {
            if (m.getCodigo().equalsIgnoreCase(codigo)) return m;
        }
        return null;
    }

    public Medicamento buscarMedicamentoPorNome(String nome) {
        for (Medicamento m : medicamentos) {
            if (m.getNome().equalsIgnoreCase(nome)) return m;
        }
        return null;
    }

    public boolean atualizarMedicamento(String codigo, Medicamento dadosNovos) {
        if (!verificarAcesso(NivelAcesso.GERENTE)) return false;
        Medicamento m = buscarMedicamentoPorCodigo(codigo);
        if (m == null) { System.out.println("⚠ Medicamento não encontrado."); return false; }
        m.setNome(dadosNovos.getNome());
        m.setDescricao(dadosNovos.getDescricao());
        m.setPrecoCompra(dadosNovos.getPrecoCompra());
        m.setPrecoVenda(dadosNovos.getPrecoVenda());
        m.setQuantidadeEstoque(dadosNovos.getQuantidadeEstoque());
        m.setDataValidade(dadosNovos.getDataValidade());
        m.setNecessitaReceita(dadosNovos.isNecessitaReceita());
        System.out.println("✔ Medicamento atualizado: " + m.getNome());
        return true;
    }

    public boolean removerMedicamento(String codigo) {
        if (!verificarAcesso(NivelAcesso.ADMIN)) return false;
        Medicamento m = buscarMedicamentoPorCodigo(codigo);
        if (m == null) { System.out.println("⚠ Medicamento não encontrado."); return false; }
        medicamentos.remove(m);
        System.out.println("✔ Medicamento removido: " + m.getNome());
        return true;
    }

    public List<Medicamento> listarMedicamentos() { return medicamentos; }

    // =========================================================================
    //  CRUD — CLIENTE
    // =========================================================================

    public boolean cadastrarCliente(Cliente c) {
        if (buscarClientePorCpf(c.getCpf()) != null) {
            System.out.println("⚠ CPF já cadastrado: " + c.getCpf()); return false;
        }
        clientes.add(c);
        System.out.println("✔ Cliente cadastrado: " + c.getNome());
        return true;
    }

    public Cliente buscarClientePorCpf(String cpf) {
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpf)) return c;
        }
        return null;
    }

    public boolean atualizarCliente(String cpf, Cliente dadosNovos) {
        Cliente c = buscarClientePorCpf(cpf);
        if (c == null) { System.out.println("⚠ Cliente não encontrado."); return false; }
        c.setNome(dadosNovos.getNome());
        c.setTelefone(dadosNovos.getTelefone());
        c.setEmail(dadosNovos.getEmail());
        c.setEndereco(dadosNovos.getEndereco());
        System.out.println("✔ Cliente atualizado: " + c.getNome());
        return true;
    }

    public boolean removerCliente(String cpf) {
        if (!verificarAcesso(NivelAcesso.GERENTE)) return false;
        Cliente c = buscarClientePorCpf(cpf);
        if (c == null) { System.out.println("⚠ Cliente não encontrado."); return false; }
        clientes.remove(c);
        System.out.println("✔ Cliente removido: " + c.getNome());
        return true;
    }

    public List<Cliente> listarClientes() { return clientes; }

    // =========================================================================
    //  CRUD — FORNECEDOR
    // =========================================================================

    public boolean cadastrarFornecedor(Fornecedor f) {
        if (!verificarAcesso(NivelAcesso.GERENTE)) return false;
        if (buscarFornecedorPorCnpj(f.getCnpj()) != null) {
            System.out.println("⚠ CNPJ já cadastrado."); return false;
        }
        fornecedores.add(f);
        System.out.println("✔ Fornecedor cadastrado: " + f.getNomeEmpresa());
        return true;
    }

    public Fornecedor buscarFornecedorPorCnpj(String cnpj) {
        for (Fornecedor f : fornecedores) {
            if (f.getCnpj().equals(cnpj)) return f;
        }
        return null;
    }

    public boolean removerFornecedor(String cnpj) {
        if (!verificarAcesso(NivelAcesso.ADMIN)) return false;
        Fornecedor f = buscarFornecedorPorCnpj(cnpj);
        if (f == null) { System.out.println("⚠ Fornecedor não encontrado."); return false; }
        fornecedores.remove(f);
        System.out.println("✔ Fornecedor removido: " + f.getNomeEmpresa());
        return true;
    }

    public List<Fornecedor> listarFornecedores() { return fornecedores; }

    // =========================================================================
    //  CRUD — FUNCIONÁRIO
    // =========================================================================

    public boolean cadastrarFuncionario(Funcionario f) {
        if (!verificarAcesso(NivelAcesso.ADMIN)) return false;
        if (buscarFuncionarioPorMatricula(f.getMatricula()) != null) {
            System.out.println("⚠ Matrícula já cadastrada."); return false;
        }
        funcionarios.add(f);
        System.out.println("✔ Funcionário cadastrado: " + f.getNome());
        return true;
    }

    public Funcionario buscarFuncionarioPorMatricula(String matricula) {
        for (Funcionario f : funcionarios) {
            if (f.getMatricula().equals(matricula)) return f;
        }
        return null;
    }

    public boolean desativarFuncionario(String matricula) {
        if (!verificarAcesso(NivelAcesso.ADMIN)) return false;
        Funcionario f = buscarFuncionarioPorMatricula(matricula);
        if (f == null) { System.out.println("⚠ Funcionário não encontrado."); return false; }
        f.setAtivo(false);
        System.out.println("✔ Funcionário desativado: " + f.getNome());
        return true;
    }

    public List<Funcionario> listarFuncionarios() { return funcionarios; }

    // =========================================================================
    //  CRUD — VENDA
    // =========================================================================

    /**
     * Registra uma venda, deduzindo do estoque automaticamente.
     */
    public boolean registrarVenda(Venda venda) {
        // Validação de estoque antes de confirmar
        for (ItemVenda item : venda.getItens()) {
            Medicamento m = item.getMedicamento();
            if (item.getQuantidade() > m.getQuantidadeEstoque()) {
                System.out.printf("⚠ Estoque insuficiente para: %s (disponível: %d)%n",
                    m.getNome(), m.getQuantidadeEstoque());
                return false;
            }
        }
        // Débito no estoque
        for (ItemVenda item : venda.getItens()) {
            Medicamento m = item.getMedicamento();
            m.setQuantidadeEstoque(m.getQuantidadeEstoque() - item.getQuantidade());
        }
        vendas.add(venda);
        System.out.println("✔ Venda registrada: " + venda.getCodigo());
        System.out.println(venda.gerarComprovante());
        return true;
    }

    public Venda buscarVendaPorCodigo(String codigo) {
        for (Venda v : vendas) {
            if (v.getCodigo().equalsIgnoreCase(codigo)) return v;
        }
        return null;
    }

    public List<Venda> listarVendas() { return vendas; }

    // =========================================================================
    //  RELATÓRIOS  (com Bubble Sort aplicado)
    // =========================================================================

    /**
     * Relatório de Estoque — ordenado por nome (Bubble Sort alfabético).
     */
    public void relatorioEstoque() {
        System.out.println("\n════════════════════════════════════════════════");
        System.out.println("           RELATÓRIO DE ESTOQUE");
        System.out.println("════════════════════════════════════════════════");

        // Cópia para não alterar a lista original
        List<Medicamento> copia = new ArrayList<>(medicamentos);
        OrdenacaoUtil.ordenarMedicamentosPorNome(copia); // ← Bubble Sort por nome

        System.out.printf("%-8s %-30s %8s %10s %10s%n",
            "Código", "Nome", "Estoque", "Preço Comp.", "Preço Vend.");
        System.out.println("────────────────────────────────────────────────");
        for (Medicamento m : copia) {
            System.out.printf("%-8s %-30s %8d  R$%8.2f  R$%8.2f%n",
                m.getCodigo(), m.getNome(), m.getQuantidadeEstoque(),
                m.getPrecoCompra(), m.getPrecoVenda());
        }
        System.out.println("════════════════════════════════════════════════\n");
    }

    /**
     * Relatório de Produtos Vencidos — ordenado por validade (Bubble Sort por data).
     */
    public void relatorioProdutosVencidos() {
        System.out.println("\n════════════════════════════════════════════════");
        System.out.println("      RELATÓRIO DE CONTROLE DE VALIDADE");
        System.out.println("════════════════════════════════════════════════");

        List<Medicamento> copia = new ArrayList<>(medicamentos);
        OrdenacaoUtil.ordenarMedicamentosPorValidade(copia); // ← Bubble Sort por validade

        boolean algumVencido = false;
        for (Medicamento m : copia) {
            String status = m.estaVencido() ? "VENCIDO !!!" :
                (m.getDataValidade().isBefore(LocalDate.now().plusDays(30)) ? "Vence em breve" : "OK");
            System.out.printf("%-8s %-30s  Validade: %s  [%s]%n",
                m.getCodigo(), m.getNome(),
                m.getDataValidade(), status);
            if (m.estaVencido()) algumVencido = true;
        }

        if (!algumVencido) System.out.println("Nenhum produto vencido. ✔");
        System.out.println("════════════════════════════════════════════════\n");
    }

    /**
     * Relatório de Vendas — ordenado por valor total decrescente (Bubble Sort).
     */
    public void relatorioVendas() {
        System.out.println("\n════════════════════════════════════════════════");
        System.out.println("           RELATÓRIO DE VENDAS");
        System.out.println("════════════════════════════════════════════════");

        List<Venda> copia = new ArrayList<>(vendas);
        OrdenacaoUtil.ordenarVendasPorValor(copia); // ← Bubble Sort por valor

        double totalGeral = 0;
        for (Venda v : copia) {
            System.out.printf("%-10s  %-20s  R$ %9.2f  [%s]%n",
                v.getCodigo(),
                v.getCliente() != null ? v.getCliente().getNome() : "Consumidor Final",
                v.getTotalLiquido(),
                v.getFormaPagamento().getDescricao());
            totalGeral += v.getTotalLiquido();
        }
        System.out.println("────────────────────────────────────────────────");
        System.out.printf("TOTAL GERAL: R$ %.2f  (%d vendas)%n", totalGeral, copia.size());
        System.out.println("════════════════════════════════════════════════\n");
    }

    /**
     * Relatório de Lucro Mensal — filtra vendas do mês/ano informado.
     */
    public void relatorioLucroMensal(int mes, int ano) {
        System.out.println("\n════════════════════════════════════════════════");
        System.out.printf("    RELATÓRIO DE LUCRO — %s/%d%n",
            Month.of(mes).name(), ano);
        System.out.println("════════════════════════════════════════════════");

        double lucroTotal = 0;
        int    qtdVendas  = 0;
        double faturamento = 0;

        for (Venda v : vendas) {
            if (v.getDataHora().getMonthValue() == mes
                    && v.getDataHora().getYear() == ano) {
                lucroTotal  += v.getLucroTotal();
                faturamento += v.getTotalLiquido();
                qtdVendas++;
            }
        }

        System.out.printf("Vendas no período : %d%n", qtdVendas);
        System.out.printf("Faturamento       : R$ %.2f%n", faturamento);
        System.out.printf("Lucro Estimado    : R$ %.2f%n", lucroTotal);
        System.out.println("════════════════════════════════════════════════\n");
    }

    // ─── Getters ──────────────────────────────────────────────────────────────
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    @Override
    public String toString() {
        return String.format("Farmácia: %s | Medicamentos: %d | Clientes: %d | Vendas: %d",
            nome, medicamentos.size(), clientes.size(), vendas.size());
    }
}
