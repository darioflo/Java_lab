package com.dario.javabbva;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class App 
{
    public static void main( String[] args )
    {
       Empleado[] empleados = {new Empleado("Darío", 27, 400, true),
        new Empleado("Roberto", 28, 2500, true),
        new Empleado("Roxana", 36, 10400, true),
        new Empleado("Carmen", 64, 400, true),
        new Empleado("Ramón", 63, 30000, true)
    };
       Transaccion[] transacciones = {
        new Transaccion(1, 1500.00, TipoTransaccion.INGRESO, Estado.APROBADA),
        new Transaccion(2, 250.50, TipoTransaccion.RETIRO, Estado.APROBADA),
        new Transaccion(3, 3200.00, TipoTransaccion.INGRESO, Estado.APROBADA),
        new Transaccion(4, 800.00, TipoTransaccion.RETIRO, Estado.RECHAZADA),
        new Transaccion(5, 75.25, TipoTransaccion.RETIRO, Estado.APROBADA),
        new Transaccion(6, 5000.00, TipoTransaccion.INGRESO, Estado.RECHAZADA),
        new Transaccion(7, 1200.00, TipoTransaccion.INGRESO, Estado.APROBADA),
        new Transaccion(8, 450.00, TipoTransaccion.RETIRO, Estado.APROBADA),
        new Transaccion(9, 980.75, TipoTransaccion.RETIRO, Estado.RECHAZADA),
        new Transaccion(10, 2500.00, TipoTransaccion.INGRESO, Estado.APROBADA)
       };

        List<Cliente> clientes = new ArrayList<>();
        clientes.add(new Cliente("Carlos", 28, true));
        clientes.add(new Cliente("Ana", 35, true));
        clientes.add(new Cliente("Carlos", 42, true));
        clientes.add(new Cliente("Pedro", 31, false));
        clientes.add(new Cliente("María", 24, true));
        clientes.add(new Cliente("Ana", 51, false));
        clientes.add(new Cliente("Roberto", 38, true));
        clientes.add(new Cliente("Carlos", 45, true));


       System.out.println("El salario anual es: "+ calcularSalarioAnual(500));
        System.out.println("El salario por hora es: "+ calcularSalarioPorHora(16000,160));
        System.out.println("El empleado supera el salario mínimo: "+ superaSalarioMinimo(16000));
        System.out.println("El trabajador cumple su jornada completa: "+ cumpleJornadaCompleta(160));


        System.out.println("EMPLEADOS ELEGIBLES: " + Empleado.contarEmpleadosElegibles(empleados));

        System.out.println("BALANCE DE TRANSACCIONES " + calcularBalance(transacciones));

        try {
            System.out.printf("Resultado de transferencia: %.2f%n", realizarTransferencia(37.26, 0));
        } 
        catch (IllegalArgumentException exception) {
            System.out.printf("Ocurrió un error durante la transferencia: "+ exception.getMessage());
        }
        finally{
            System.out.println(" Proceso de transferencia finalizado");
        }


        try {
            System.out.println("Retiro exitoso, saldo disponible: " + retirarDinero(5000, -100));
            
        } catch (IllegalArgumentException e) {
            System.out.println("Ocurrió un error durante el retiro: " + e.getMessage());
        }
            catch (SaldoInsuficienteException e){
                System.out.println(e.getMessage());
            }
        finally {
            System.out.println("Operación bancaria finalizada");
        }


        try {
            System.out.println("Clientes activos actualmente: " + obtenerClientesActivos(clientes));
        } catch (ClientesInactivosException e) {
            System.out.println(e.getMessage());
        } finally { 
            System.out.println("operación finalizada");
        }

        
        try {
            System.out.println("Clientes únicos activos actualmente: " + obtenerClientesUnicosActivos(clientes));
        } catch (ClientesInactivosException e) {
            System.out.println(e.getMessage());
        } finally { 
            System.out.println("operación finalizada");
        }

    
    }
        public static double calcularSalarioAnual (double salarioMensual) {
        return salarioMensual * 12;
       }

       public static double calcularSalarioPorHora(double salarioMensual, int horasMensuales){
        return salarioMensual / horasMensuales;
       }

        public static boolean superaSalarioMinimo(double salarioMensual){
        return salarioMensual > 15000;
       }

       public static boolean cumpleJornadaCompleta(int horasTrabajadas){
        return horasTrabajadas > 160;
       }

       public static double calcularBalance (Transaccion[] transacciones){
        double balance = 0;
        for(int i = 0; i < transacciones.length; i++){
            if (transacciones[i].estado == Estado.APROBADA) {
                if (transacciones[i].tipo == TipoTransaccion.INGRESO) {
                    balance += transacciones[i].monto;
                } else {
                    balance -= transacciones[i].monto;
                }
            }
        }
        return balance;
       }

        public static double realizarTransferencia(double saldo, double importe) {
            if (saldo <= 0) {
                throw new IllegalArgumentException("Sin saldo disponible");
            }
            if (importe <= 0) {
                throw new IllegalArgumentException("Sin importe para transferir");
            }
            if (importe > saldo) {
                throw new IllegalArgumentException(
                    "El importe de la transferencia es mayor a su saldo disponible"
                );
            }
            return saldo - importe;
        }

        public static double retirarDinero(double saldo, double importe) throws SaldoInsuficienteException{
             if (saldo <= 0) {
                throw new IllegalArgumentException("Sin saldo disponible");
            }
            if (importe <= 0) {
                throw new IllegalArgumentException("Sin importe para transferir");
            }
            if (importe > saldo) {
                throw new SaldoInsuficienteException(
                    "El importe de la transferencia es mayor a su saldo disponible"
                );
            }
            return saldo - importe;
        }

        public static List<String> obtenerClientesActivos (List<Cliente> clientes) throws ClientesInactivosException {
            List<String> clientesActivos = new ArrayList<>();
            for (Cliente cliente : clientes) {
                if (cliente.activo) {
                    clientesActivos.add(cliente.nombre);
                }
            }
            if (clientesActivos.isEmpty()) {
                throw new ClientesInactivosException("No hay clientes activos en este momento");
            }
            return clientesActivos;

        }

        public static Set<String> obtenerClientesUnicosActivos (List<Cliente> clientes) throws ClientesInactivosException {
            Set<String> clientesActivos = new HashSet<>();
            for (Cliente cliente : clientes) {
                if (cliente.activo) {
                    clientesActivos.add(cliente.nombre);
                }
            }
            if (clientesActivos.isEmpty()) {
                throw new ClientesInactivosException("No hay clientes activos en este momento");
            }
            return clientesActivos;

        }


}
