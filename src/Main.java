import Models.*;
import Models.Producto;
import View.*;
import Strategy.*;
import Controllers.*;

public class Main {
    public static void main(String[] args) {
        Producto m = new Producto();
        View v = new View();
        Controller c = new Controller(m, v);

        c.iniciar();
    }
}