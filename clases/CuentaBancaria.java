package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    //Atributos
    private double saldo;     //saldo disponible
    private Persona titular;  //titular de la cuenta
    private int numeroCuenta; //número de cuenta

    //Almacena todas las cuentas creadas
    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    //Constructor - saldo de cuenta y titular
    public CuentaBancaria(double saldo, Persona titular){
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = generaNumeroCta(); //llama a método para generar número de cuenta
        listaDeCuentasBancarias.add(this);     //añade registro en listado
    }

    //Getters y Setters
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    //Método para generar número de cuenta
    // 6 dígitos
    private int generaNumeroCta() {
        Random random = new Random();
        int numeroCta = 100000 + random.nextInt(900000); 
        return numeroCta;
    }

    //Depositar - Método añade monto al saldo de la cuenta    
    public void depositar(double monto){
        if(monto > 0){
            saldo += monto;
            System.out.println("Deposito realizado de forma exitosa, por el monto de $" + monto);
        } else{
            System.out.println("Monto no valido para deposito");
        }
    }

    //Retirar - Método retira monto del saldo de la cuenta
    public void retirar(double monto){
       if( monto > 0 && monto <= saldo ){    
            saldo -= monto;
            System.out.println("Retiro realizado de forma exitosa, por el monto de $" + monto);
        } else if ( monto > saldo ){
            System.out.println("Fondos insuficientes");
        } else{
            System.out.println("Monto no valido para retiro");
        }
    }

    //Despliega información - Método muestra información de la cuenta + titular
    public void despliegaInformacion(){
        System.out.println("Numero de cuenta " + numeroCuenta);
        System.out.println("Titular de la cuenta " + titular.getNombre());
        System.out.println("Edad titular: " + titular.getEdad());
        System.out.println("Saldo disponible: $" + saldo);
    }

    //Imprime información de todas las cuentas - Método recorre lista de cuentas e imprime información
    public static void imprimeInformacionDeTodasLasCuentas(){
        System.out.println("Listado de cuentas bancarias:");
        for (CuentaBancaria cuenta : listaDeCuentasBancarias) {
            cuenta.despliegaInformacion();
            System.out.println("-----------------------------");
         }
    }
}
