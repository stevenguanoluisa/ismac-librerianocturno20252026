package com.distribuida;
import java.time.LocalDateTime;
public class Movimientos_inventario {



        private int idMovimiento;
        private Productos producto;
        private Movimientos_inventario tipo;
        private int cantidad;
        private LocalDateTime fecha;

        public <TipoMovimiento> void Movimiento_Inventario(int idMovimiento, Productos producto, Movimientos_inventario tipo, int cantidad) {
            this.idMovimiento = idMovimiento;
            this.producto = producto;
            this.tipo = tipo;
            this.cantidad = cantidad;
            this.fecha = LocalDateTime.now();
        }

    @Override
    public String toString() {
        return "Movimientos_inventario{" +
                "idMovimiento=" + idMovimiento +
                ", producto=" + producto +
                ", tipo=" + tipo +
                ", cantidad=" + cantidad +
                ", fecha=" + fecha +
                '}';
    }
}

