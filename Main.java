
public class Main {
    public static void main(String[] args) {

        Fraccion a = new Fraccion(3, 4); //Crea el quebrado 3/4
        Fraccion b = new Fraccion(2, 9); //Crea el quebrado 2/9

        //Multiplicacion (Resultado ya simplificado)
        Fraccion c = a.Multiplicar(b);
        System.out.println("El resultado de multiplicar " + a + " por " + b+" es "+c);

        //Sumar (Resultado ya simplificado)
        Fraccion d=a.Sumar(b);
        System.out.println("El resultado de sumar " + a + " + " + b+" es "+d);

    }

}
