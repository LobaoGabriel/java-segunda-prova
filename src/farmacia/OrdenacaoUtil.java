package farmacia;

import java.util.List;

/**
 * bubble sort para ordenação de listas de medicamentos.
 */
public class OrdenacaoUtil {

    public static void ordenarMedicamentosPorValidade(List<Medicamento> lista) {
        int n = lista.size();
        boolean houveTroca;

        for (int i = 0; i < n - 1; i++) {
            houveTroca = false;

            for (int j = 0; j < n - 1 - i; j++) {
                Medicamento atual = lista.get(j);
                Medicamento proximo = lista.get(j + 1);

                // Se a validade do atual é depois do próximo → trocar
                if (atual.getDataValidade().isAfter(proximo.getDataValidade())) {
                    lista.set(j, proximo);
                    lista.set(j + 1, atual);
                    houveTroca = true;
                }
            }

            if (!houveTroca) break;
        }
    }

    public static void ordenarMedicamentosPorNome(List<Medicamento> lista) {
        int n = lista.size();
        boolean houveTroca;

        for (int i = 0; i < n - 1; i++) {
            houveTroca = false;

            for (int j = 0; j < n - 1 - i; j++) {
                Medicamento atual = lista.get(j);
                Medicamento proximo = lista.get(j + 1);

                // Comparação de strings ignoring case
                if (atual.getNome().compareToIgnoreCase(proximo.getNome()) > 0) {
                    lista.set(j, proximo);
                    lista.set(j + 1, atual);
                    houveTroca = true;
                }
            }

            if (!houveTroca) break;
        }
    }


    public static void ordenarMedicamentosPorEstoque(List<Medicamento> lista) {
        int n = lista.size();
        boolean houveTroca;

        for (int i = 0; i < n - 1; i++) {
            houveTroca = false;

            for (int j = 0; j < n - 1 - i; j++) {
                Medicamento atual = lista.get(j);
                Medicamento proximo = lista.get(j + 1);

                if (atual.getQuantidadeEstoque() > proximo.getQuantidadeEstoque()) {
                    lista.set(j, proximo);
                    lista.set(j + 1, atual);
                    houveTroca = true;
                }
            }

            if (!houveTroca) break;
        }
    }


    public static void ordenarVendasPorValor(List<Venda> lista) {
        int n = lista.size();
        boolean houveTroca;

        for (int i = 0; i < n - 1; i++) {
            houveTroca = false;

            for (int j = 0; j < n - 1 - i; j++) {
                Venda atual = lista.get(j);
                Venda proxima = lista.get(j + 1);

                // Decrescente: se o atual tem MENOS que o próximo → trocar
                if (atual.getTotalLiquido() < proxima.getTotalLiquido()) {
                    lista.set(j, proxima);
                    lista.set(j + 1, atual);
                    houveTroca = true;
                }
            }

            if (!houveTroca) break;
        }
    }
}
