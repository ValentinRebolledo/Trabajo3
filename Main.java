public class Main { //Valentín Rebolledo
    public static void main(String[] args) {
        Personaje p1 = new Personaje("pepe", 50, 12);
        p1.mostrarEstado();
        p1.puedeluchar();
        p1.entrenar();
        p1.subirNivel();
        p1.recibirDaño();
    }
}