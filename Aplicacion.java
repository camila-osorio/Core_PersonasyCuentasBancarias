import clases.Persona;
import clases.CuentaBancaria;

public class Aplicacion {
    public static void main(String[] args) {
    
    //Instancias de la clase Persona
    Persona persona1 = new Persona("Felipe Mancilla", 28);
    Persona persona2 = new Persona("Camila Osorio", 27);
    Persona persona3 = new Persona("Valentina Rojas", 34);

    //Instancias de clase CuentaBancaria
    CuentaBancaria cuenta1 = new CuentaBancaria(150000.0, persona1);
    CuentaBancaria cuenta2 = new CuentaBancaria(250000.0, persona2);
    CuentaBancaria cuenta3 = new CuentaBancaria(100000.0, persona3);

    //Imprime saldo actual de cada cuenta bancaria
    System.out.println("Saldo actual cuenta1 " + cuenta1.getSaldo());
    System.out.println("Saldo actual cuenta2 " + cuenta2.getSaldo());
    System.out.println("Saldo actual cuenta3 " + cuenta3.getSaldo());
    System.out.println("-----------------------------");
    
    //Operaciones
    //Depósito
    cuenta1.depositar(50000);
    System.out.println("Saldo actual cuenta1 " + persona1.getNombre() + " "+ cuenta1.getSaldo());
    System.out.println("-----------------------------");
    cuenta2.retirar(30000);
    System.out.println("Saldo actual cuenta2 " + persona2.getNombre() + " " + cuenta2.getSaldo());
    System.out.println("-----------------------------");
    cuenta2.retirar(-10);           //Monto inválido
    System.out.println("Saldo actual cuenta2 " + persona2.getNombre() + " " + cuenta2.getSaldo());
    System.out.println("-----------------------------");
    //Retiro
    cuenta1.retirar(30000);    //Retiro exitoso
    System.out.println("Saldo actual cuenta1 " + persona1.getNombre() + " " + cuenta1.getSaldo());
    System.out.println("-----------------------------");
    cuenta3.retirar(150000);   //Saldo insuficiente
    System.out.println("Saldo actual cuenta3 " + persona3.getNombre() + " " + cuenta3.getSaldo());
    System.out.println("-----------------------------");

    //Ejecuta método 
    CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
