package Controllers;

import Models.*;
import View.*;
import Strategy.*;

public class Controller {
    private Producto model;
    private View view;

    public Controller(Producto model, View view) {
        this.model = model;
        this.view = view;
    }

    public void iniciar() {
        int op = 0;
        while (op != 3) {
            op = view.mostrarMenu();
            switch (op) {
                case 1 -> {
                    String n = view.pedirDatoString("Nombre: ");
                    double p = view.pedirDatoDouble("Precio: ");
                    model.configurarProducto(n, p);
                }
                case 2 -> aplicarLogicaDescuento();
            }
        }
    }

    private void aplicarLogicaDescuento() {
        if (model.getNombreProducto() == null) {
            System.out.println("Primero registre un producto.");
            return;
        }

        int tipo = view.menuDescuentos();
        switch (tipo) {
            case 1 -> model.setEstrategia(new SinDescuento());
            case 2 -> model.setEstrategia(new DescuentoFijo(view.pedirDatoDouble("Monto: ")));
            case 3 -> model.setEstrategia(new DescuentoPorcentaje(view.pedirDatoDouble("Porcentaje: ")));
            case 4 -> model.setEstrategia(new DescuentoTemporada());
        }

        view.imprimirResultado(model.getNombreProducto(), model.getPrecioBase(), model.getPrecioFinal());
    }
}
