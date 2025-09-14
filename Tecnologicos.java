package Hero;

public class Tecnologicos extends Liga {

    public Tecnologicos(String nombre, Integer edad, Integer nivelPoder, Integer energia, Integer vida, Integer daño) {
        super(nombre, edad, nivelPoder, energia, vida, daño);
    }

    @Override
    public void accionEspecial() {
        setVida(getVida()+5);
        System.out.println("Crea una armadura mas fuerte aumentando su vida 5 puntos");
    }
    
}
