
package ec.edu.espoch.transportes;


public abstract class Vehiculos {
    
      
        public double calcularDistancia(double velocidad){
            return velocidad;
        }
        
        public double calcularDistancia (double velocidad, double tiempo){
            return velocidad * tiempo ;    
        }
        
        public double calcularDistancia(double velocidad, double tiempo, double eficiencia) {
            return velocidad *  tiempo * eficiencia;
        }
        
        public abstract void transportar();
    
}
