public class Personaje {
    String nombre;
    int vida, nivel;


    Personaje(String nombre, int vida, int nivel) {
        this.nombre = nombre;
        this.vida = vida;
        this.nivel = nivel;
    }
    void mostrarEstado(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Vida: " + vida);
        System.out.println("Nivel: " + nivel);
    }
    void subirNivel(){
        nivel++;
        System.out.println("Subiste de nivel");
    }
    void puedeluchar(){
        if (vida > 0) {
            System.out.println("puede luchar");
        } else {
            System.out.println("no puede luchar");
        }
    }
    void entrenar(){
        for (int i = 0; i < 3; i++) {
            nivel++;
            System.out.println("nivel: " + nivel);
        }
    }
    void recibirDaño(){
        while (vida > 0) {
            vida -= 10;
            System.out.println("vida: " + vida);
        }
        System.out.println("el personaje fue derrotado");
    }


}