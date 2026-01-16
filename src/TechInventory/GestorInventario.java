package TechInventory;
//Alumno: Martina Pasquel
//Matricula: 290578351
//Fecha: 21/07/2025
import java.util.ArrayList;

public class GestorInventario {
    private ArrayList<Producto> inventario;

    public GestorInventario(){
        inventario = new ArrayList<>();
    }

    //Agregar producto al inventario
    public void agregarProducto(Producto p) {
        inventario.add(p);
    }

    //Buscar producto por ID
    public Producto buscarPorId(int id) {
        for (Producto p : inventario) {
            if (p.getId() == id) return p;
        }
        return null; //No encontrado
    }

    //Calcular valor total del inventario
    public double calcularValorTotalInventario() {
        double total = 0;
        for (Producto p : inventario) {
            total += p.calcularValorInventario();
        }
        return total;
    }
    //Mostrar todos los productos
    public void mostrarInventario() {
        for (Producto p : inventario) {
            System.out.println(p.mostrarDetalles());
        }
    }
}
