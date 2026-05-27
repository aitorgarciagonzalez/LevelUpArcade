package Ejercicio7;

public class Ej7 {
    public static void main(String[] args) {

        int[][] ventas = {
            {9,0,3,4,6,7,0,4,1,3,10,0},
            {9,2,3,4,6,1,0,4,1,3,100,0},
            {1,0,3,4,6,7,0,4,1,3,6,7},
            {1,0,3,4,6,0,0,0,0,0,6,0},
            {1,0,3,4,6,7,0,4,1,3,6,0}
        };

        String productos[]={"Jamón","Morcilla","Chorizo","Salchichón","Paté"};
        String meses[]={"Ene","Feb","Mar","Abr","May","Jun","Jul","Ago","Sep","Oct","Nov","Dic"};

        int maxProd = 0, minProd = 0;
        int sumaMax = -1, sumaMin = Integer.MAX_VALUE;

        for (int i = 0; i < ventas.length; i++) {
            int suma = 0;
            for (int j = 0; j < ventas[i].length; j++) {
                suma += ventas[i][j];
            }
            if (suma > sumaMax) {
                sumaMax = suma;
                maxProd = i;
            }
            if (suma < sumaMin) {
                sumaMin = suma;
                minProd = i;
            }
        }

        System.out.println("Producto más vendido: " + productos[maxProd]);
        System.out.println("Producto menos vendido: " + productos[minProd]);
        int maxMes = 0, minMes = 0;
        int ventasMax = -1, ventasMin = Integer.MAX_VALUE;

        for (int mes = 0; mes < 12; mes++) {
            int sumaMes = 0;
            for (int prod = 0; prod < 5; prod++) {
                sumaMes += ventas[prod][mes];
            }
            if (sumaMes > ventasMax) {
                ventasMax = sumaMes;
                maxMes = mes;
            }
            if (sumaMes < ventasMin) {
                ventasMin = sumaMes;
                minMes = mes;
            }
        }

        System.out.println("Mes con más ventas: " + meses[maxMes]);
        System.out.println("Mes con menos ventas: " + meses[minMes]);
    
System.out.println("Productos sin ventas en verano:");
for (int i = 0; i < 5; i++) {
    if (ventas[i][6] == 0 && ventas[i][7] == 0 && ventas[i][8] == 0) {
        System.out.println(productos[i]);
    }
}
}
}
        
