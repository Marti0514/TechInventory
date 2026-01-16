package TechInventory;

//Alumno: Martina Pasquel
//Matricula: 290578351
//Fecha: 21/07/2025

public class Mainprueba {
    public static void main(String[] args) {
        //Crear el gestor
        GestorInventario gestor = new GestorInventario();

        //Crear productos iniciales
        Producto p1 = new Producto(101, "Laptop Lenovo", 850.00, 5);
        Producto p2 = new Producto(102,"Mouse Logitech", 25.50, 20);
        Producto p3 = new Producto(103, "Monitor Samsung", 220.99, 10);

        //Agregar al inventario
        gestor.agregarProducto(p1);
        gestor.agregarProducto(p2);
        gestor.agregarProducto(p3);

        //Mostrar productos
        gestor.mostrarInventario();

        //Actualizar cantidad de un producto existente
        Producto encontrado = gestor.buscarPorId(102);
        if (encontrado != null) {
            encontrado.actualizarCantidad(25);
            System.out.println(encontrado.mostrarDetalles());
        }

        //Consultar valor total del inventario
        System.out.println("Valor total del inventario: $" + gestor.calcularValorTotalInventario());
    }
}
