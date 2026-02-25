public class Motocicleta extends Vehiculo{

    private int cilindrada;

    public Motocicleta(String marca,String modelo, int velocidadMaxima,int cilindrada){
        super(marca,modelo,velocidadMaxima);
        this.cilendrada = cilindrada;
    }

    @override
    public void mostrarInfo(){
        System.out.println("marca:" + marca);
        System.out.println("modelo:" + modelo);
        System.out.println("velocidad maxima:" + velocidadMaxima + "km/h");
        System.out.println("cilindrada:" + cilindrada + "cc");
        
        
    }
    
}