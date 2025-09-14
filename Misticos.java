package Hero;

public class Misticos extends Liga {

    public Misticos(String nombre, Integer edad, Integer nivelPoder, Integer energia, Integer vida, Integer daño) {
        super(nombre, edad, nivelPoder, energia, vida, daño);
    }

    @Override
    public void accionEspecial() {
        setEnergia(getEnergia()+10);
        System.out.println("Conjura un hechizo que aumenta su energia en 10");
    }
    
}
