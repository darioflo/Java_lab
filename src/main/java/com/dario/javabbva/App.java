package com.dario.javabbva;
public class App 
{
    public static void main( String[] args )
    {
       String nombre = "Darío";
       int edad = 27;
       int salario = 8000;
       boolean trabajoActual = true;
       Empleado[] empleados = {new Empleado("Darío", 27, 400, true),
        new Empleado("Roberto", 28, 2500, true),
        new Empleado("Roxana", 36, 10400, true),
        new Empleado("Carmen", 64, 400, true),
        new Empleado("Ramón", 63, 30000, true)
    };

       System.out.println(nombre);
       System.out.println(edad);
       System.out.println(salario);
       System.out.println(trabajoActual);
       System.out.println("Me llamo " + nombre + " y tengo " + edad + " años.");

       System.out.println("El salario anual es: "+ calcularSalarioAnual(500));
        System.out.println("El salario por hora es: "+ calcularSalarioPorHora(16000,160));
        System.out.println("El empleado supera el salario mínimo: "+ superaSalarioMinimo(16000));
        System.out.println("El trabajador cumple su jornada completa: "+ cumpleJornadaCompleta(160));


        System.out.println("EMPLEADOS ELEGIBLES: " + Empleado.contarEmpleadosElegibles(empleados));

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
}
