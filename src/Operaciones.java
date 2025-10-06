import java.io.*;
import java.util.ArrayList;

public class Operaciones {

    public void informacionFichero(String path) {
        File file = new File(path);

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("No se ha podido crear el archivo por problemas de IO " + e.getCause());
            }

        } else {
            System.out.println(file.exists());
            System.out.println(file.isFile());
            System.out.println(file.canWrite());
            System.out.println(file.canRead());
            System.out.println(file.canExecute());
            System.out.println(file.isDirectory());

        }
    }

    public void escribirFichero(String path) {
        File file = new File(path);
        FileWriter fileWriter = null;

        try {
            fileWriter = new FileWriter(file);
            fileWriter.write("Fichero escrito");
        } catch (IOException e) {
            System.out.println("Escritura no hecha");
        } finally {
            try {
                fileWriter.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }

    public void exportarCliente(String path) {
        ArrayList<Cliente> listaCliente = new ArrayList<>();
        listaCliente.add(new Cliente(1, "David", "david@email.com"));
        listaCliente.add(new Cliente(2, "Kim", "kim@email.com"));
        listaCliente.add(new Cliente(3, "Sara", "sara@email.com"));

        File file = new File(path);
        PrintWriter printWriter = null;

        try {
            printWriter = new PrintWriter(new FileWriter(file, true));
            printWriter.println("id, Nombre, email");
            for (Cliente cliente : listaCliente) {
                printWriter.println(cliente);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            printWriter.close();

        }
    }

    public void exportarPedido(String path) {
        ArrayList<Pedido> listaPedido = new ArrayList<>();
        listaPedido.add(new Pedido(1, 1, "Tesla Model X", 1));
        listaPedido.add(new Pedido(2, 1, "Xpeng X9", 1));
        listaPedido.add(new Pedido(3, 2, "Xiaomi SU7", 1));
        listaPedido.add(new Pedido(4, 2, "Xiaomi YU7", 1));
        listaPedido.add(new Pedido(5, 3, "Toyota Hiace 2025", 1));

        File file = new File(path);
        PrintWriter printWriter = null;

        try {
            printWriter = new PrintWriter(new FileWriter(file, true));
            printWriter.println("id, clienteId, Producto, Cantidad");
            for (Pedido pedido : listaPedido) {
                printWriter.println(pedido);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            printWriter.close();
        }
    }

    public void escribirObjetoCliente(String path) {
        ArrayList<Cliente> listaCliente = new ArrayList<>();
        listaCliente.add(new Cliente(1, "David", "david@email.com"));
        listaCliente.add(new Cliente(2, "Kim", "kim@email.com"));
        listaCliente.add(new Cliente(3, "Sara", "sara@email.com"));

        File file = new File(path);
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            fos = new FileOutputStream(file);
            oos = new ObjectOutputStream(fos);
            for (Cliente cliente : listaCliente) {
                oos.writeObject(listaCliente);
            }
        } catch (IOException e) {
            System.out.println("El fichero no existe");
        } finally {

            try {
                oos.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar el fichero");
            }
        }
    }
    public void escribirObjetoPedido(String path) {
        ArrayList<Pedido> listaPedido = new ArrayList<>();
        listaPedido.add(new Pedido(1, 1, "Tesla Model X", 1));
        listaPedido.add(new Pedido(2, 1, "Xpeng X9", 1));
        listaPedido.add(new Pedido(3, 2, "Xiaomi SU7", 1));
        listaPedido.add(new Pedido(4, 2, "Xiaomi YU7", 1));
        listaPedido.add(new Pedido(5, 3, "Toyota Hiace 2025", 1));

        File file = new File(path);
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            fos = new FileOutputStream(file);
            oos = new ObjectOutputStream(fos);
            for (Pedido pedido : listaPedido) {
                oos.writeObject(listaPedido);
            }
        } catch (IOException e) {
            System.out.println("El fichero no existe");
        } finally {

            try {
                oos.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar el fichero");
            }
        }
    }
}


