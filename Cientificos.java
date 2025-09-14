package Hero;

public class Cientificos extends Liga {

    public Cientificos(String nombre, Integer edad, Integer nivelPoder, Integer energia, Integer vida, Integer daño) {
        super(nombre, edad, nivelPoder, energia, vida, daño);
    }

    @Override
    public void accionEspecial() {
        setDaño(getDaño()+4);
        System.out.println("Se toma una poción aumentando su daño 4 puntos\nDaño: "+getDaño());
    }
    
}
