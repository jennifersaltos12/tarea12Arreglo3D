
package com.mycompany.arreglo3dtarea12;

public class Arreglo3Dtarea12 {

    public static void main(String[] args) {
        //Tarea: Registro de Temperaturas Diarias


/*Tarea: Iteración de arreglos multidimensionales con bucles anidados

Crear una matriz 3D que represente los datos de temperaturas diarias en varias ciudades.
1. En una dimensión, puedes tener diferentes ciudades, 
2. en otra dimensión, días de la semana (Lunes, Martes, Miércoles, etc.)
3. la tercera dimensión, semanas*/
/*Dentro de cada celda de la matriz,puedes almacenar las temperaturas diarias 
para una ciudad en un día específico de una semana determinada*/

   String [] Ciudades={"Quito","Cuenca","Loja"};
   String [] Dias={"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};
   String [] Semanas={"Semana 1","Semana 2"};
    
    double [][][] temperaturas={
        //quito 2 semanas x 7 dias
        {
          { 19.2, 18.14, 9.99, 21.05, 14.56, 17.88,21.25 }, //semana 1
          {21.22, 25.02, 17.71, 19.14 ,19.15, 25.02, 23.23} //semana 2
         },
            
         //Cuenca 2 semanas x 7 dias
         {
           { 13.2, 12.14, 13.99, 12.05, 15.56, 17.88,12.25 }, //semana 1
           {13.22, 13.02, 12.71, 11.14 ,10.15, 14.02, 12.23} //semana 2  
         },
             
         //Loja 2 semanas x 7 dias
         {
           { 13.2, 26.14, 20.99, 25.05, 19.56, 17.88,25.25 }, //semana 1
           {24.22, 25.02, 23.71, 22.14 ,24.15, 22.02, 21.23} //semana 2  
         },
    };
     
        System.out.println("Matriz de tres dimensiones");
    for (int c= 0; c < Ciudades.length; c++){
        System.out.println("Ciudades:"+Ciudades [c]);
        for (int s = 0; s < Semanas.length; s++){
            System.out.println(""+ Semanas [s]+":");
            for (int d= 0; d < Dias.length; d++){
            System.out.println(" "+Dias[d]+":"+ temperaturas[c][s][d]);
        }
      }
    }
/*Utilizar bucles anidados para calcular el promedio de temperaturas para una
ciudad por cada una de las semanas.*/
        System.out.println("---"); 
        System.out.println("promedio de temperaturas por ciudad y semana:");
        
        for (int c = 0; c < Ciudades.length; c++){
            System.out.println("---");
            System.out.println(Ciudades [c]+ ":");
            
            for (int s = 0; s < Semanas.length; s++){
                double sumaTemp = 0.0;
                int numDias = temperaturas[c][s].length;
                
                for (int d = 0; d < numDias; d++){
                    sumaTemp += temperaturas[c][s][d];
                }
                double promedio = sumaTemp / numDias;
                System.out.printf(" %s: %.2f\n", Semanas[s], promedio);
            }
        }
/*Mostrar el promedio de temperaturas para cada ciudad y semana en la pantalla.*/
    }
}
