public class MainArticulo {
    public static void main(String[] args) {
        Articulos articulo = new Articulos("Ordenador", 500);

        articulo.actualizarPrecio(750);

        System.out.println("Precio actualizado: "
                + articulo.getPrecio());

        articulo.actualizarPrecio(0);

        System.out.println("Precio actualizado: "+articulo.getPrecio());

        try {

            articulo.actualizarPrecio(-100);

        } catch (PrecioInvalidoException e) {

            System.out.println(e.getMessage());

        }

        /*
        * Primera pregunta
        * Porque queremos crear una excepción no comprobada
        * (unchecked exception). Java no obliga a capturarla con try-catch ni a
        * declararla con throws.
        *
        * Segunda pregunta
        * OperacionNoValidaException hereda de Exception. Es comprobada y obliga a capturarla o declararla.
        * PrecioInvalidoException hereda de RuntimeException. No es comprobada y no obliga a capturarla ni declararla.
        *
        * Tercera pregunta
        *
        *Cuando queremos obligar al programador a controlar una situación de error que puede ocurrir y
        *que debe gestionarse expresamente.
        *
        * Cuarte pregunta
        *Porque así garantizamos que el precio siempre sea válido, independientemente
        * de desde dónde se llame al método.Si validamos solamente en MainArticulo, otra
        *clase podría introducir un precio negativo.
        * */
    }
}