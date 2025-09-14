package Hero;
import java.util.Scanner;

public abstract class Liga {
    private String nombre;
    private Integer edad;
    private Integer nivelPoder;
    private Integer energia;
    private Integer vida;
    private Integer daño;

    public Liga(String nombre,Integer edad,Integer nivelPoder,Integer energia,Integer vida, Integer daño){
     this.nombre = nombre;
     this.edad = edad;
     this.nivelPoder = nivelPoder;
     this.energia = energia;
     this.vida = vida;
     this.daño = daño;
    }
    public Integer getDaño() {
        return daño;
    }
    public void setDaño(Integer daño) {
        this.daño = daño;
    }
    public Integer getEdad() {
        return edad;
    }
    public void setEdad(Integer edad) {
        this.edad = edad;
    }
    public void setEnergia(Integer energia) {
        this.energia = energia;
    }
    public Integer getEnergia() {
        return energia;
    }
    public void setNivelPoder(Integer nivelPoder) {
        this.nivelPoder = nivelPoder;
    }
    public Integer getNivelPoder() {
        return nivelPoder;
    }
    public void setVida(Integer vida) {
        this.vida = vida;
    }
    public Integer getVida() {
        return vida;
    }
    public String getNombre() {
        return nombre;
    }
    public abstract void accionEspecial();
    public void usarAccionEspecial() {
        if (getEnergia() >= 2) {
            setEnergia(getEnergia() - 2);
            accionEspecial();
            System.out.println(getNombre() + " usó su habilidad especial. Energía restante: " + getEnergia());
        } else {
            System.out.println(getNombre() + " no tiene suficiente energía para usar su habilidad especial.\n Energia actual " + getEnergia());
        }
    }
    public void mostrar(){
        if (getVida()<=0) {
            System.out.println("Este personaje fue asesinado en combate.");
            System.out.println("Nombre:"+getNombre()+" Edad:"+getEdad()+ " Energia:"+ getEnergia()+"\nDaño:"+getDaño()+" Nivel de poder:"+ getNivelPoder()+"\n");
        }else{
            System.out.println("Nombre:"+getNombre()+" Edad:"+getEdad()+ " Energia:"+ getEnergia()+"\nPuntos de vida:"+getVida()+" Daño:"+getDaño()+" Nivel de poder:"+ getNivelPoder()+"\n");
        }
    };
    public void entrenar(){
        setEdad(getEdad()+1);
        setDaño(getDaño()+3);
        setNivelPoder(getNivelPoder()+1);
        System.out.println(nombre+" a incrementado su daño a : "+getDaño()+"\nsu nivel de poder subio a: "+getNivelPoder()+"\n Edad del personaje:"+getEdad());
    }
    public void recibir(Integer daño){
        if(getVida()!= 0){
            if (getVida()>daño) {
                setVida(getVida()- daño);
                System.out.println(nombre+" recibio:"+daño+"\nVida:"+getVida()+"\nEnergia:"+getEnergia());
            }else{
                setVida(0);
                System.out.println("Tu personaje fue asesinado.");
            }
        }else{
            System.out.println("Tu personaje esta muerto");
        }
    };
    public void defender(Integer daño){
        int dañoReducido = daño / 2;
        setEnergia(getEnergia() - 2);
        recibir(dañoReducido);
    };
    public void atacar(Liga objetivo, Scanner sc){
        System.out.println(nombre + " ataca a "+ objetivo.getNombre());
        if (objetivo.getEnergia()>=2) {
            System.out.println("¿Quieres que "+objetivo.getNombre()+" se cubra?\n1. si \n2. no\n te costara 2 de energia");
            int op = sc.nextInt();
            if (op == 1) {
                objetivo.defender(getDaño());
            }else{
                objetivo.recibir(getDaño());
            }
        }else{
            objetivo.recibir(getDaño());
        }
    };
}