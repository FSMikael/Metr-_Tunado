package org.example;

import org.example.model.MapaMetro;
import org.example.view.ViewCalculadoraRota;

import javax.swing.SwingUtilities;

public class MapaTunado {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                System.out.println("Carregando dados do mapa...");
                MapaMetro mapa = new MapaMetro();
                System.out.println("Mapa carregado com sucesso!");

                ViewCalculadoraRota view = new ViewCalculadoraRota(mapa);

                System.out.println("Iniciando interface gráfica...");
                view.setVisible(true);
            }
        });
    }
}
