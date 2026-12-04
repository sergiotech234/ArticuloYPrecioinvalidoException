public class Articulos {
    private String nombre;
    private double precio;

    public Articulos(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void actualizarPrecio(double nuevoPrecio){
        if (nuevoPrecio<0){
            throw new PrecioInvalidoException("El precio no puede ser negativo");
        }
        precio=nuevoPrecio;
    }

}
