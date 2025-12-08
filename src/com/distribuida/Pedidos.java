package com.distribuida;

public class Pedidos {
    private  int idFactura;
    private String numFactura;
    private String fecha;
    private String totalNeto;
    private Double iva;
    private Double total;

    private Cliente cliente;

    public Pedidos(){ }

    public Pedidos(int idFactura, String numFactura, String fecha, Double TotalNeto, Double iva, Double Total, Cliente cliente){
        this.idFactura = idFactura;
        this.numFactura = numFactura;
        this.fecha = fecha;
        this.totalNeto = null;
        this.iva = iva;
        this.total = Total;
        this.cliente = cliente;
    }

    public int getIdFactura() {return idFactura;}

    public void setIdFactura(int idFactura) {this.idFactura = idFactura;}

    public String getNumFactura() {return numFactura;}

    public void setNumFactura(String numFactura) {this.numFactura = numFactura;}

    public String getFecha() {return fecha;}

    public void setFecha(String fecha) {this.fecha = fecha;}

    public String getTotalNeto() {return totalNeto;}

    public void setTotalNeto(String totalNeto) {this.totalNeto = totalNeto;}

    public Double getIva() {return iva;}

    public void setIva(Double iva) {this.iva = iva;}

    public Double getTotal() {return total;}

    @Override
    public String toString() {
        return "Factura{" +
                "idFactura=" + idFactura +
                ", numFactura='" + numFactura + '\'' +
                ", fecha='" + fecha + '\'' +
                ", totalNeto='" + totalNeto + '\'' +
                ", iva=" + iva +
                ", total=" + total +
                ", cliente=" + cliente +
                '}';
    }


}

