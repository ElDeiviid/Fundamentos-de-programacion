package Fundamentos;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Problema1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[][] Productos = new String[10][4];

        for (int i = 0; i <= 9; i++) {
            System.out.println("--- Producto " + (i + 1) + " ---");
            System.out.print("Código: ");
            Productos[i][0] = br.readLine();
            System.out.print("Nombre: ");
            Productos[i][1] = br.readLine();
            System.out.print("Precio: ");
            Productos[i][2] = br.readLine();
            System.out.print("Cantidad: ");
            Productos[i][3] = br.readLine();
        }

        int stockTotal = 0;
        int productosAgotados = 0;
        int mayorStock = Integer.parseInt(Productos[0][3]);
        String codigoMayor = Productos[0][0];

        for (int i = 0; i <= 9; i++) {
            int cantidad = Integer.parseInt(Productos[i][3]);
            stockTotal = stockTotal + cantidad;

            if (cantidad == 0) {
                productosAgotados = productosAgotados + 1;
            }

            if (cantidad > mayorStock) {
                mayorStock = cantidad;
                codigoMayor = Productos[i][0];
            }
        }

        System.out.println("Stock Total = " + stockTotal);
        System.out.println("Productos Agotados = " + productosAgotados);
        System.out.println("Mayor Stock = " + mayorStock);
        System.out.println("Codigo Mayor Stock = " + codigoMayor);

        br.close();
    }
}