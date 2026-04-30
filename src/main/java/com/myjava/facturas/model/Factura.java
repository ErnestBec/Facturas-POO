package com.myjava.facturas.model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Factura {

    private int folio;
    private String descripcion;
    private Date fecha;
    private Client client;
    private ItemFactura[] items;
    private int indexItems;
    public static final int MAX_ITEMS = 10;
    private static int ultimoFolio;

    public Factura(String descripcion, Client client) {
        this.descripcion = descripcion;
        this.client = client;
        this.items = new ItemFactura[MAX_ITEMS];
        this.folio = ++ultimoFolio;
        this.fecha = new Date();
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public int getFolio() {
        return folio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }


    public void addItemFactura(ItemFactura item) {
        if (indexItems < MAX_ITEMS) {
            this.items[indexItems++] = item;
        }
    }

    public float calcularTotal() {

        float total = 0.0f;

        for (ItemFactura item : this.items) {
            if (item == null) {
                continue;
            }

            total += item.calcularImporte();
        }

        return total;
    }

    public StringBuilder generarDetalles() {
        StringBuilder sb = new StringBuilder("Factura N: ");

        sb.append(folio)
                .append("/n Cliente: ")
                .append(this.client.getNombre())
                .append("\t RFC: ")
                .append(client.getRfc())
                .append("\nDescripcion: ")
                .append(this.descripcion)
                .append("\n");

        SimpleDateFormat df = new SimpleDateFormat("dd 'de' MMM, YYYY");

        sb.append("Fecha Emisión: ")
                .append(df.format(this.fecha))
                .append("\n")
                .append("\n#\tNombre\t$\tCant.\tTotal\n");

        for (ItemFactura item : this.items) {
            if (item == null) {
                continue;
            }

            sb.append(item.getProduct().getCodigo())
                    .append("\t")
                    .append(item.getProduct().getNombre())
                    .append("\t")
                    .append(item.getProduct().getPrecio())
                    .append("\t")
                    .append(item.getCantidad())
                    .append("\t")
                    .append(item.calcularImporte())
                    .append("\n");
        }

        sb.append("\nGran Cantidad: ")
                .append(calcularTotal());

        return sb;
    }

}
