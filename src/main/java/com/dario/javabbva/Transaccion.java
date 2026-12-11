package com.dario.javabbva;


enum TipoTransaccion { INGRESO, RETIRO}
enum Estado {APROBADA, RECHAZADA}

public class Transaccion {
    int id ;
    double monto;
    TipoTransaccion tipo;
    Estado estado;

    public Transaccion (int id, double monto, TipoTransaccion tipo, Estado estado){
        this.id = id;
        this.monto = monto;
        this.tipo = tipo;
        this.estado = estado;
    }
}
