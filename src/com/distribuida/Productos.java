package com.distribuida;

public class Productos {
        private Productos productos;
        private int cantidad;

        public <productos> void ItemPedido(productos producto, int cantidad) {
            this.productos = (Productos) producto;
            this.cantidad = cantidad;
        }

        public double getSubtotal() {
            return productos.getSubtotal()*cantidad;
        }

        @Override
        public String toString() {
            Cliente productos = null;
            return productos.getNombre() + " x" + cantidad +
                    " = $" + getSubtotal();
        }
    }


