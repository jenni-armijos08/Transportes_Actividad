

package ec.edu.espoch.transportes;


public class Transportes {
   

    public static void main(String[] args) {

        Vehiculos carro = new Carro() {};
        Vehiculos moto = new Moto() {};
        Vehiculos avion = new Avion();

        carro.transportar();
        System.out.println(carro.calcularDistancia(60) + " km/h");

        moto.transportar();
        System.out.println(moto.calcularDistancia(50, 3) + " km/h");

        avion.transportar();
        System.out.println(avion.calcularDistancia(500, 2, 0.9) + " km/h");
    }
}

