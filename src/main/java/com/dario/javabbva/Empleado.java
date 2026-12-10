package com.dario.javabbva;

public class Empleado {
    String nombre;
    int edad;
    double salario;
    boolean activo;

    public Empleado (String nombre, int edad, double salario, boolean activo){
        this.nombre = nombre;
        this.edad = edad;
        this.salario = salario;
        this.activo = activo;
    }

           public static int contarEmpleadosElegibles(Empleado[] empleados){
            int contador = 0;
            for (Empleado empleado : empleados) {
                if (empleado.activo && empleado.edad >= 25 && empleado.salario < 20000) {
                    contador ++;
                }
            }
            return contador;
       }
}
