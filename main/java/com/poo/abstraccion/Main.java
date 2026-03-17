public class Main {
    public static void main(String[] args) {
    
        figura circulo = new Circulo("Circulo", 5);
        figura rectangulo = new Rectangulo("Rectangulo", 4, 6);

        //mostramos la informacion de las figuras
        circulo.mostrarInformacion();
        rectangulo.mostrarInformacion();
    }
}