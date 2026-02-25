public class Vehiculo{
    protected String marca;
    protected String modelo;
    protected int velocidadMaxima;
    
    

    public Vehiculo(String marca,String modelo,int velocidadMaxima){
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadMaxima = velocidadMaxima;

    }
    public void mostrarInfo(){
        System.out.println("la marca es:" + marca);
        System.out.println("el modelo es:" + modelo);
        System.out.println("la velocidad maxima es:" + velocidadMaxima);
        
    }
}
