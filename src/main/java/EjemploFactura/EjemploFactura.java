package EjemploFactura;

import com.myjava.facturas.model.Client;
import com.myjava.facturas.model.Factura;
import com.myjava.facturas.model.ItemFactura;
import com.myjava.facturas.model.Product;
import java.util.Scanner;


public class EjemploFactura {
    public static void main(String[] args) {
        Client cliente = new Client();
        
        cliente.setNombre("Ernesto");
        cliente.setRfc("EDE010901ADA");
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Ingrese la descripcion de la factua: ");
        String desc = scanner.nextLine();
        
        Factura factura = new Factura(desc, cliente);
        
        
        Product producto;
        String nombre;
        float precio;
        int cantidad;
        
        System.out.println();
        
        for(int i=0; i< 3; i++ ){
            producto = new Product();
            System.out.print("Ingrese producto n: " + producto.getCodigo() + ": " );
            nombre = scanner.nextLine();
            producto.setNombre(nombre);
            
            System.out.print("Ingrese el precio: ");
            precio = scanner.nextFloat();
            producto.setPrecio(precio);
            
            System.out.print("Ingrese la cantidad: ");
            cantidad = scanner.nextInt();
            
            ItemFactura item = new ItemFactura(cantidad, producto);
            factura.addItemFactura(item);
        
            System.out.println("");
        }
        
        System.out.println(factura.generarDetalles());
        
        
    }
}
