package TechInventory;
//Alumno: Martina Pasquel
//Matricula: 290578351
//Fecha: 21/07/2025

// Clase que representa un producto en el inventario
public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int cantidad;

    //Constructor
    public Producto(int id, String nombre, double precio, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    //Metodo para actualizar cantidad
    public void actualizarCantidad(int nuevaCantidad) {
        this.cantidad = nuevaCantidad;
    }

    //Metodo para calcular el valor total del inventario del producto
    public double calcularValorInventario() {
        return precio *cantidad;
    }

    //Metodos getter para obtener informacion del prducto
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }

    //Mostrar detalles del producto
    public String mostrarDetalles() {
        return "ID: " + id + ", Nombre: " + nombre + ", Precio: $" + precio + ", Cantidad: " + cantidad + ", Valor total: $" + calcularValorInventario();
    }
}
