package com.entdes;

import java.util.List;
import java.util.Scanner;

public class Menu {

    private final GestorTasques gestor;
    private final Scanner scanner;

    public Menu(GestorTasques gestor, Scanner scanner) {
        this.gestor = gestor;
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        GestorTasques gestor = new GestorTasques();
        gestor.afegirTasca("Instal·lar i configurar Git");
        gestor.afegirTasca("Crear el repositori local");

        try (Scanner scanner = new Scanner(System.in)) {
            new Menu(gestor, scanner).iniciar();
        }
    }

    public void iniciar() {
        int opcio = 0;
        do {
            mostrarMenu();
            System.out.print("Escull una opció: ");
            if (scanner.hasNextInt()) {
                opcio = scanner.nextInt();
                scanner.nextLine();
                processarOpcio(opcio);
            } else {
                System.out.println("Opció no vàlida. Introdueix un número.");
                scanner.nextLine();
            }
        } while (opcio != 0);

        System.out.println("Gràcies per utilitzar el Gestor de Tasques!");
    }

    private void mostrarMenu() {
        System.out.println("\n--- GESTOR DE TASQUES (v1.0) ---");
        System.out.println("1. Llistar tasques");
        System.out.println("2. Afegir nova tasca");
        System.out.println("3. Marcar tasca com completada");
        System.out.println("0. Sortir");
    }

    private void processarOpcio(int opcio) {
        switch (opcio) {
            case 1:
                llistarTasques();
                break;
            case 2:
                afegirTasca();
                break;
            case 3:
                completarTasca();
                break;
            case 0:
                break;
            default:
                System.out.println("Opció incorrecta.");
        }
    }

    private void llistarTasques() {
        List<Tasca> tasques = gestor.llistarTasques();
        System.out.println("\n--- Llista de Tasques ---");
        if (tasques.isEmpty()) {
            System.out.println("No hi ha tasques a la llista.");
        } else {
            for (int i = 0; i < tasques.size(); i++) {
                System.out.println((i + 1) + ". " + tasques.get(i));
            }
        }
    }

    private void afegirTasca() {
        System.out.print("Introdueix la descripció de la tasca: ");
        String descripcio = scanner.nextLine();
        if (gestor.afegirTasca(descripcio)) {
            System.out.println("Tasca afegida correctament.");
        } else {
            System.out.println("La descripció no pot estar buida.");
        }
    }

    private void completarTasca() {
        llistarTasques();
        if (!gestor.llistarTasques().isEmpty()) {
            System.out.print("Introdueix el número de la tasca a completar: ");
            if (scanner.hasNextInt()) {
                int numero = scanner.nextInt();
                scanner.nextLine();
                if (gestor.completarTasca(numero)) {
                    System.out.println("Tasca marcada com a completada.");
                } else {
                    System.out.println("Número de tasca no vàlid.");
                }
            } else {
                System.out.println("Entrada no vàlida.");
                scanner.nextLine();
            }
        }
    }

    private void eliminarTasca() {
        llistarTasques();
        if (!gestor.llistarTasques().isEmpty()) {
            System.out.print("Introdueix el número de la tasca a eliminar: ");
            if (scanner.hasNextInt()) {
                int numero = scanner.nextInt();
                scanner.nextLine();
                Tasca eliminada = gestor.eliminarTasca(numero);
                if (eliminada != null) {
                    System.out.println("Tasca '" + eliminada.getDescripcio() + "' eliminada correctament.");
                } else {
                    System.out.println("Número de tasca no vàlid.");
                }
            } else {
                System.out.println("Entrada no vàlida.");
                scanner.nextLine();
            }
        }
    }

    private void canviarPrioritat() {
        llistarTasques();
        if (!gestor.llistarTasques().isEmpty()) {
            System.out.print("Introdueix el número de la tasca a modificar la prioritat: ");
            if (scanner.hasNextInt()) {
                int numero = scanner.nextInt();
                scanner.nextLine();
                if (gestor.numeroValid(numero)) {
                    System.out.print("Nova prioritat (Alta / Mitjana / Baixa): ");
                    String novaPrioritat = scanner.nextLine();
                    if (gestor.canviarPrioritat(numero, novaPrioritat)) {
                        System.out.println("Prioritat actualitzada correctament.");
                    } else {
                        System.out.println("La prioritat no pot estar buida.");
                    }
                } else {
                    System.out.println("Número de tasca no vàlid.");
                }
            } else {
                System.out.println("Entrada no vàlida.");
                scanner.nextLine();
            }
        }
    }
}