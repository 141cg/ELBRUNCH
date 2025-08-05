package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner leerTeclado=new Scanner(System.in);
        System.out.println("listado de preguntas");

        System.out.println("1.ALGUNA VEZ COPIASTE UN CODIGO SIN ENTENDER NADA");
        Boolean preguntaUno=leerTeclado.nextBoolean();

        System.out.println("2.HAZ USADO CHATGPT PARA TODAS TUS TAREAS");
        Boolean preguntaDos=leerTeclado.nextBoolean();

        System.out.println("3.CUANTAS VECES HAS DICHO MAÑANA ESTUDIO ESO");
        String preguntaTres=leerTeclado.nextLine();

        System.out.println("4.TE HAS RENDIDO AL INTENTAR PROGRAMAR");
        Boolean preguntaCuatro=leerTeclado.nextBoolean();

        System.out.println("5.HAS QUERIDO GOLPEAR A JUAN JOSE");
        Boolean preguntaCinco=leerTeclado.nextBoolean();

        System.out.println("6.TE HAN SERVIDO LOS 0.5 PARA ALGO");
        Boolean preguntaSeis=leerTeclado.nextBoolean();

        System.out.println("7.HAS QUERIDO RENUNCIAR A LA JUANFE");
        Boolean preguntaSiete=leerTeclado.nextBoolean();

        System.out.println("8.LE HAS COPIADO A TU COMPAÑERA");
        Boolean preguntaOcho=leerTeclado.nextBoolean();

        System.out.println("9.TE QUEDASTE ALMORZANDO LOS VIERNES Y DIJISTE QUE NO IBAS A CLASE");
        Boolean preguntaNueve=leerTeclado.nextBoolean();

        System.out.println("10.TE IMAGINAS PROGRAMANDO EN EL FUTURO");
        Boolean preguntaDiez=leerTeclado.nextBoolean();

    }
}