public class Entrada{

    public static void main(String[] args) {
        Operaciones operaciones = new Operaciones();
        //operaciones.informacionFichero("src/resources/fichero.txt");
        //operaciones.escribirFichero("src/resources/fichero.txt");
        //operaciones.exportarCliente("src/resources/Clientes.csv");
        //operaciones.exportarPedido("src/resources/Pedidos.csv");
        //operaciones.escribirObjetoCliente("src/resources/Clientes.obj");
        operaciones.escribirObjetoPedido("src/resources/Pedidos.obj");
    }
}