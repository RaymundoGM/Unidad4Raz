package com.mycompany.unidad4;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Festival {

    public static void iniciarFestival(List<Unidad4> listaArtistas) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Festival Musical");
        System.out.println("=".repeat(60));

        for (Unidad4 artista : listaArtistas) {
            artista.presentarse();
            artista.actuar(); 
            artista.despedirse();
            System.out.println("Fin de la show");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Unidad4> listaArtistas = new ArrayList<>();
        int numArtistas = 0;

        System.out.println("Configuracion del Festival");
        while (numArtistas <= 0) {
            try {
                System.out.print("Cuantos artistas se presentaran");
                numArtistas = scanner.nextInt();
                if (numArtistas <= 0) {
                    System.out.println("Ingresa numeros positivo");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida vuelve a intentarlo");
                scanner.next(); 
            }
        }
        scanner.nextLine(); 
        for (int i = 0; i < numArtistas; i++) {
            System.out.println("\n--- Artista #" + (i + 1) + " ---");
            
            String tipoArtista = "";
            while (!tipoArtista.matches("Cantante, Dj O Banda")) {
                System.out.print("Tipo de artista Cantante, DJ o Banda): ");
                tipoArtista = scanner.nextLine().trim();
                if (!tipoArtista.matches("Cantante, DJ, Banda")) {
                    System.out.println("Tipo invalido vuelve a elige entre Cantante, DJ o Banda");
                }
            }

            System.out.print("Nombre del artista: ");
            String nombre = scanner.nextLine().trim();
            System.out.print("Genero musical: ");
            String genero = scanner.nextLine().trim();

            int popularidad = 0;
            while (popularidad < 1 || popularidad > 100) {
                try {
                    System.out.print("Popularidad (1-100): ");
                    popularidad = scanner.nextInt();
                    if (popularidad < 1 || popularidad > 100) {
                        System.out.println("La popularidad debe de ser de 1 y 100");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrada invalida vuelve a intentarlo");
                    scanner.next(); 
                }
            }
            scanner.nextLine();

            Unidad4 artista = null;

            if (tipoArtista.equalsIgnoreCase("Cantante")) {
                System.out.print("Cancion mas popular: ");
                String cancion = scanner.nextLine().trim();
                artista = new Cantante(nombre, genero, popularidad, cancion);
            } else if (tipoArtista.equalsIgnoreCase("DJ")) {
                System.out.print("Estilo: ");
                String estilo = scanner.nextLine().trim();
                artista = new DJ(nombre, genero, popularidad, estilo);
            } else if (tipoArtista.equalsIgnoreCase("Banda")) {
                int integrantes = 0;
                while (integrantes < 1) {
                    try {
                        System.out.print("Numero de integrantes: ");
                        integrantes = scanner.nextInt();
                        if (integrantes < 1) {
                            System.out.println("La banda debe tener al menos 1 integrante");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada invalida vuelve a intentarlo");
                        scanner.next(); 
                    }
                }
                scanner.nextLine();
                artista = new Banda(nombre, genero, popularidad, integrantes);
            }

            if (artista != null) {
                listaArtistas.add(artista);
            }
        }
        iniciarFestival(listaArtistas);
        
        System.out.println("\nEl festival ha terminado");
        scanner.close();
    }
}