package com.distribuida;

public class Pedido_detalle {
        private int iddetalle;
        private int idpedido;      // Relación con tabla Pedidos
        private int idproducto;    // Relación con tabla Productos
        private int cantidad;
        private double precio_unitario;
        private double subtotal;

        // Constructor vacío
        public Pedido_detalle() {
        }

        // Constructor lleno
        public Pedido_detalle(int id_detalle, int id_pedido, int id_producto, int cantidad, double precio_unitario) {
            this.iddetalle = id_detalle;
            this.idpedido = id_pedido;
            this.idproducto = id_producto;
            this.cantidad = cantidad;
            this.precio_unitario = precio_unitario;
            this.subtotal = cantidad * precio_unitario;
        }

        // Getters y Setters
        public int getId_detalle() {
            return iddetalle;
        }

        public void setId_detalle(int id_detalle) {
            this.iddetalle = id_detalle;
        }

        public int getId_pedido() {
            return idpedido;
        }

        public void setId_pedido(int id_pedido) {
            this.idpedido = id_pedido;
        }

        public int getId_producto() {
            return idproducto;
        }

        public void setId_producto(int id_producto) {
            this.idproducto = id_producto;
        }

        public int getCantidad() {
            return cantidad;
        }

        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
            calcularSubtotal();
        }

        public double getPrecio_unitario() {
            return precio_unitario;
        }

        public void setPrecio_unitario(double precio_unitario) {
            this.precio_unitario = precio_unitario;
            calcularSubtotal();
        }

        public double getSubtotal() {
            return subtotal;
        }

        // Método para recalcular subtotal automáticamente
        private void calcularSubtotal() {
            this.subtotal = this.cantidad * this.precio_unitario;
        }

        @Override
        public String toString() {
            return "Pedido_detalle{" +
                    "id_detalle=" + iddetalle +
                    ", id_pedido=" + idpedido +
                    ", id_producto=" + idproducto +
                    ", cantidad=" + cantidad +
                    ", precio_unitario=" + precio_unitario +
                    ", subtotal=" + subtotal +
                    '}';
        }
    }
