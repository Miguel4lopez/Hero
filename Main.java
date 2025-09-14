package Hero;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        List<Liga> personajes = new ArrayList<>();
        personajes.add(new Tecnologicos("IronMan", 35, 10, 2, 50, 12));
        personajes.add(new Misticos("DrStrange", 40, 12, 10, 60, 15));
        personajes.add(new Cientificos("Octopus", 50, 9, 7, 55, 11));
        personajes.add(new Estrategas("Loki", 38, 11, 9, 58, 13));
        
        int opcion;
        do {
            for (Liga l : personajes) {
                l.setEnergia(l.getEnergia()+1);
            }
            System.out.println("\nCada ronda todos reciben +1 de energia.");
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Crear personaje");
            System.out.println("2. Mostrar personajes");
            System.out.println("3. Entrenar personaje");
            System.out.println("4. Atacar entre personajes");
            System.out.println("5. Usar habilidad especial");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    Liga nuevo = crearPersonaje(sc);
                    personajes.add(nuevo);
                    System.out.println("¡Personaje creado con éxito!");
                    break;

                case 2:
                    for (int i = 0; i < personajes.size(); i++) {
                        System.out.print((i + 1) + ". ");
                        personajes.get(i).mostrar();
                    }
                    break;
                case 3:
                    System.out.println("Elige un personaje para entrenar:");
                    
                    for (int i = 0; i < personajes.size(); i++) {
                        if (personajes.get(i).getVida()>0) {
                            System.out.println((i + 1) + ". " + personajes.get(i).getNombre());
                        }
                    }
                    int idx = sc.nextInt() - 1;
                    if (idx >= 0 && idx < personajes.size()&&personajes.get(idx).getVida()>0) {
                        personajes.get(idx).entrenar();
                    } else {
                        System.out.println("Selección inválida.");
                    }
                    break;
                case 4:
                    System.out.println("Elige al atacante:");
                    for (int i = 0; i < personajes.size(); i++) {
                        if (personajes.get(i).getVida()>0) {
                            System.out.println((i + 1) + ". " + personajes.get(i).getNombre());
                        }
                    }
                    int atacanteIdx = sc.nextInt() - 1;
                    if (personajes.get(atacanteIdx).getVida()>0) {
                        System.out.println("Elige al objetivo:");
                        for (int i = 0; i < personajes.size(); i++) {
                            if (i != atacanteIdx&&personajes.get(i).getVida()>0) {
                                System.out.println((i + 1) + ". " + personajes.get(i).getNombre());
                            }
                        }
                        int objetivoIdx = sc.nextInt() - 1;
    
                        if (atacanteIdx >= 0 && atacanteIdx < personajes.size() &&
                            objetivoIdx >= 0 && objetivoIdx < personajes.size() &&
                            atacanteIdx != objetivoIdx&&personajes.get(objetivoIdx).getVida()>0) {
                            personajes.get(atacanteIdx).atacar(personajes.get(objetivoIdx), sc);
                        } else {
                            System.out.println("Selección inválida.");
                        }
                    }else{
                        System.out.println("Selección inválida.");
                    }

                    break;

                case 5:
                      System.out.println("Elige un personaje para que use su habilidad especial:");
                    for (int i = 0; i < personajes.size(); i++) {
                        if (personajes.get(i).getVida()>0) {
                            System.out.println((i + 1) + ". " + personajes.get(i).getNombre());
                        }
                    }
                    int especial = sc.nextInt() - 1;
                    if (personajes.get(especial).getVida()>0) {
                        if (especial >= 0 && especial < personajes.size()) {
                            personajes.get(especial).usarAccionEspecial();
                        } else {
                            System.out.println("Selección inválida.");
                        }
                    }else{
                        System.out.println("Selección inválida.");
                    }
                    break;
                case 6:
                    System.out.println("Saliendo del juego...");
                    break;

                default:
                    System.out.println("Opción inválida, intenta de nuevo.");
            }

        } while (opcion != 6);

        sc.close();
    
    }
    public static Liga crearPersonaje(Scanner sc){
        System.out.println("Elige el tipo de personaje:");
        System.out.println("1. Héroe Tecnológico");
        System.out.println("2. Héroe Mistico");
        System.out.println("3. Villano Científico");
        System.out.println("4. Villano Estrategico");
        int tipo = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese los datos de su personaje");
        System.out.println("Nombre:");
        String nombre = sc.nextLine();  
        System.out.println("edad:");
        Integer edad = sc.nextInt();  
        System.out.println("Nivel de poder:");
        Integer poder = sc.nextInt();  
        System.out.println("Energia:");
        Integer energia = sc.nextInt();  
        System.out.println("vida:");
        Integer vida = sc.nextInt();  
        System.out.println("Daño:");
        Integer daño = sc.nextInt();

        switch (tipo) {
            case 1:
                return new Tecnologicos(nombre, edad, poder,energia,vida,daño);
            case 2:
                return new Misticos(nombre, edad, poder,energia,vida,daño);
            case 3:
                return new Cientificos(nombre, edad, poder,energia,vida,daño);
            case 4:
                return new Estrategas(nombre, edad, poder,energia,vida,daño);
            default:
                System.out.println("Tipo inválido. Se crea un héroe Tecnologico por defecto.");
                return new Tecnologicos(nombre, edad, poder,energia,vida,daño);
        }
    }
}