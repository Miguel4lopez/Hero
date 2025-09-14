package Hero;

public class Estrategas extends Liga {

    public Estrategas(String nombre, Integer edad, Integer nivelPoder, Integer energia, Integer vida, Integer daño) {
        super(nombre, edad, nivelPoder, energia, vida, daño);
    }

    @Override
    public void accionEspecial() {
        setVida(getVida()+5);
        System.out.println("Escapa y recupera 5 puntos de vida.");
    }
    
}
