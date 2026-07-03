import java.awt.Component;
import javax.swing.JOptionPane;

public class LojaRoupa {

    public static void main(String[] args) {

        double precoPagar = 0.0;
        String pedidos = "";

        JOptionPane.showMessageDialog(null,
                "LOJA DE ROUPAS ESTILO MODERNO\n"
                + "_____________________________\n"
                + "TABELA DE PREÇOS\n\n"
                + "CAMISETA = R$ 50,00\n"
                + "CALÇA = R$ 120,00\n"
                + "JAQUETA = R$ 200,00\n\n"
                + "BONÉ = R$ 30,00\n"
                + "CINTO = R$ 40,00\n"
                + "MEIA = R$ 20,00\n\n"
                + "SAPATO = R$ 180,00\n"
                + "TÊNIS = R$ 250,00\n"
                + "SANDÁLIA = R$ 100,00");

        int pedidoRoupa;

        do {
            pedidoRoupa = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "FAÇA O SEU PEDIDO PARA ROUPA:\n\n"
                            + "1 - CAMISETA\n"
                            + "2 - CALÇA\n"
                            + "3 - JAQUETA"));

            if (pedidoRoupa < 1 || pedidoRoupa > 3) {
                JOptionPane.showMessageDialog(null,
                        "Erro: digite novamente.\nEscolha apenas as opções 1, 2 ou 3.");
            }

        } while (pedidoRoupa < 1 || pedidoRoupa > 3);

        int pedidoAcessorio;

        do {
            pedidoAcessorio = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "FAÇA O SEU PEDIDO DE ACESSÓRIO:\n\n"
                            + "1 - BONÉ\n"
                            + "2 - CINTO\n"
                            + "3 - MEIA"));

            if (pedidoAcessorio < 1 || pedidoAcessorio > 3) {
                JOptionPane.showMessageDialog(null,
                        "Erro: digite novamente.\nEscolha apenas as opções 1, 2 ou 3.");
            }

        } while (pedidoAcessorio < 1 || pedidoAcessorio > 3);

        int pedidoCalcado;

        do {
            pedidoCalcado = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "FAÇA O SEU PEDIDO DE CALÇADO:\n\n"
                            + "1 - SAPATO\n"
                            + "2 - TÊNIS\n"
                            + "3 - SANDÁLIA"));

            if (pedidoCalcado < 1 || pedidoCalcado > 3) {
                JOptionPane.showMessageDialog(null,
                        "Erro: digite novamente.\nEscolha apenas as opções 1, 2 ou 3.");
            }

        } while (pedidoCalcado < 1 || pedidoCalcado > 3);

        // Roupa
        if (pedidoRoupa == 1)
            precoPagar += 50;
        else if (pedidoRoupa == 2)
            precoPagar += 120;
        else
            precoPagar += 200;

        // Acessório
        if (pedidoAcessorio == 1)
            precoPagar += 30;
        else if (pedidoAcessorio == 2)
            precoPagar += 40;
        else
            precoPagar += 20;

        // Calçado
        if (pedidoCalcado == 1)
            precoPagar += 180;
        else if (pedidoCalcado == 2)
            precoPagar += 250;
        else
            precoPagar += 100;

        // Monta o texto dos pedidos

        if (pedidoRoupa == 1)
            pedidos += "CAMISETA";
        else if (pedidoRoupa == 2)
            pedidos += "CALÇA";
        else
            pedidos += "JAQUETA";

        if (pedidoAcessorio == 1)
            pedidos += ", BONÉ";
        else if (pedidoAcessorio == 2)
            pedidos += ", CINTO";
        else
            pedidos += ", MEIA";

        if (pedidoCalcado == 1)
            pedidos += ", SAPATO";
        else if (pedidoCalcado == 2)
            pedidos += ", TÊNIS";
        else
            pedidos += ", SANDÁLIA";

        // Desconto simples
        if (precoPagar >= 300) {
            precoPagar = precoPagar * 0.90;
            pedidos += "\nDESCONTO DE 10% APLICADO!";
        }

        JOptionPane.showMessageDialog((Component) null,
                "              NOTA - RECIBO\n"
                + "____________________________________\n"
                + "ITENS COMPRADOS: " + pedidos
                + "\n____________________________________\n"
                + "TOTAL A PAGAR: R$ "
                + String.format("%.2f", precoPagar)
                + "\n____________________________________\n"
                + "OBRIGADO PELA PREFERÊNCIA!");
    }
}