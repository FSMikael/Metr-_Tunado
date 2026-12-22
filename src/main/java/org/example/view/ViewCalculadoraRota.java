package org.example.view;

import org.example.model.MapaMetro;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ViewCalculadoraRota extends JFrame {
    private JTextField txtOrigem;
    private JTextField txtDestino;
    private JButton btnCalcular;
    private JTextArea txtResultado;
    private PainelMapaClicavel painelDoMapa;
    private MapaMetro mapa;

    public ViewCalculadoraRota(MapaMetro mapa) {
        this.mapa = mapa;

        setTitle("Calculadora de Rota - Metrô/Trem");
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelEntrada = new JPanel(new FlowLayout());

        painelEntrada.add(new JLabel("Digite a Origem :"));

        txtOrigem = new JTextField(15);
        painelEntrada.add(txtOrigem);

        painelEntrada.add(new JLabel("Digite o Destino :"));

        txtDestino = new JTextField(15);
        painelEntrada.add(txtDestino);

        btnCalcular = new JButton("Calcular Rota ");
        painelEntrada.add(btnCalcular);

        add(painelEntrada, BorderLayout.NORTH);

        txtResultado = new JTextArea(10, 0);
        txtResultado.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(txtResultado);

        add(scrollPane, BorderLayout.SOUTH);

        painelDoMapa = new PainelMapaClicavel(this.mapa, this.txtResultado);

        add(painelDoMapa, BorderLayout.CENTER);

        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularEExibirRotaPorTexto();
            }
        });

        setVisible(true);
    }

    private void calcularEExibirRotaPorTexto() {
        String origem = txtOrigem.getText();
        String destino = txtDestino.getText();

        try {
            List<String> caminho = mapa.calcularRota(origem, destino);

            txtResultado.setText("--- Rota Encontrada ---\n\n");

            for (String estacao : caminho) {
                txtResultado.append("  -> " + estacao + "\n");
            }

            txtResultado.append("\nTotal de estações: " + caminho.size());

        } catch (IllegalArgumentException ex) {
            txtResultado.setText("ERRO: \n" + ex.getMessage());
        } catch (Exception ex) {
            txtResultado.setText("ERRO INESPERADO: \n" + ex.getMessage());
        }
    }
}
