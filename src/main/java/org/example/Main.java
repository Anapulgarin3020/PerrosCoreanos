package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Perros coreanos 🌭");
        System.out.println("1. Perro lobo: salchicha ranchera doble y papas picantes.-->$20000");
        System.out.println("2. Perro hermafrodita: Triple tocineta y salchicha xl-->$30000");
        System.out.println("3. Perro marinero: Salchicha de langosta--<$40000");
        System.out.println("4. Perro montañero: Platanitos y mayonesa de aguardiente-->$25000");
        System.out.println("5. Perro caleño: Salchicha con salsa de chontaduro-->$20000");
        System.out.println("6. Perro barranquillero: Butifarra y suero costeño-->$18000");
        System.out.println("7. Perro venezolano: Salchicha empanizada-->$16000");
        System.out.println("8. Perro infiel: Carne mixta con salsa picante-->$5000");
        System.out.println("9. Perro vegetariano: Salchicha de carve con salsa de soya-->$30000");
        System.out.println("10. Perro africano: Longaniza antioqueña-->$12000");
        System.out.println("Terminar orden.");

        Scanner leerOrden = new Scanner(System.in);
        Integer opcion=0;
        while (opcion !=11){
            System.out.println("Bienvenid@ a perritos coreanos🥰");
            System.out.println("¿Qué perro deseas ordenar?");
            System.out.println("¿Cuántos perros deseas?");
            Integer cantidadPerros=leerOrden.nextInt();

            //Evaluando el pedido.
            System.out.println("Su perro legido fué......"+opcion);
            System.out.println("La cantida de perros fué......"+cantidadPerros);
        }
    }
    }
