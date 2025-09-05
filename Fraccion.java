public class Fraccion {
    private int num, dem; //Modificador de acceso Private

    //Constructor
    public Fraccion(int num, int dem){
        if (dem == 0) {
            throw new IllegalArgumentException("El denominador no puede ser cero");
        }
        this.num = num;
        this.dem = dem;
    }

    //Metodo para simplificar
    //Para simplificar primero se saca el MCD del numerador y denomidador
    //Y luego se divide ambos para el MCD, asi obteniendo la fraccion simplificada

    public int MCD(int a, int b){
        while (b!=0){
            int temp=b;
            b=a%temp; //Se usa modulo
            a=temp;
        }
        return a;
    }

    public Fraccion Simplificar(){
        int mcd=MCD(this.num,this.dem);
        int nums=this.num/mcd;
        int dems=this.dem/mcd;

        return new Fraccion(nums,dems);

    }
    //Metodo multiplicar
    public Fraccion Multiplicar(Fraccion f) {
        return new Fraccion(this.num * f.num, this.dem * f.dem).Simplificar(); //Devuelve resultado simplifiado
        //this llamar instancia // this llama al objeto actual
    }


    //Metodo para sumar
    public Fraccion Sumar(Fraccion f) {   //Devuelve una fraccion y se ingresa una fraccion como parametro
        int demnuevo = this.dem * f.dem; //Defino una variable para el denomidador nuevo
        int num1 = (demnuevo / this.dem) * this.num;
        int num2 = (demnuevo / f.dem) * f.num;
        int numeradorfinal = num1 + num2;

        return new Fraccion(numeradorfinal, demnuevo).Simplificar(); //Devolvemos el resultado simplificado

    }

    //Al usar un System.out.println, Java intenta convertir el TDA Fraccion a String para mostrarlo por pantalla. Por eso debemos decirle como hacerlo
    //Operacion toString es por defecto de Java
    //Sobrescribir la operacion toString para que Java sepa como transformar la fraccion en String
    public String toString() {
        return this.num + "/" + this.dem;
    }

}