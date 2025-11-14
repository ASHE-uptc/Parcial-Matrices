import java.util.Scanner;

public class CalificacionesDeEstudiantes {
    public static void main(String[] args) throws Exception {
        Scanner ent=new Scanner(System.in);
        

        

        double[][]notas=new double[4][4];
        String[][]nombres=new String[4][1];


        for (int i = 0; i < 4; i++) {
            System.out.println("Ingrese nombre del estudiante: ");
            String nombreEst=ent.nextLine();
            nombres[i][0]=nombreEst;
        }
        
        
        System.out.println("Escriba las notas de: "+nombres[0][0]);
        for (int i = 0; i < 4; i++) {
            System.out.println("Examen "+(i+1));
            double nota=ent.nextDouble();
            notas[0][i]=nota;
        }

        System.out.println("notas de :"+nombres[0][0]);
        for (int i = 0; i < nombres.length; i++) {
            
                System.out.println("Examen "+(i+1)+" ["+notas[0][i]+"]\t");
        }

        System.out.println("Escriba las notas de: "+nombres[1][0]);
        for (int i = 0; i < 4; i++) {
            System.out.println("Examen "+(i+1));
            double nota=ent.nextDouble();
            notas[1][i]=nota;
        }

        System.out.println("notas de:"+nombres[1][0]);
        for (int i = 0; i < nombres.length; i++) {
            
                System.out.println("Examen "+(i+1)+" ["+notas[1][i]+"]\t");
        }

        System.out.println("Escriba las notas de: "+nombres[2][0]);
        for (int i = 0; i < 4; i++) {
            System.out.println("Examen "+(i+1));
            double nota=ent.nextDouble();
            notas[2][i]=nota;
        }

        System.out.println("notas de:"+nombres[2][0]);
        for (int i = 0; i < nombres.length; i++) {
            
                System.out.println("Examen "+(i+1)+" ["+notas[2][i]+"]\t");
        }

        System.out.println("Escriba las notas de: "+nombres[3][0]);
        for (int i = 0; i < 4; i++) {
            System.out.println("Examen "+(i+1));
            double nota=ent.nextDouble();
            notas[3][i]=nota;
        }

        System.out.println("notas de:"+nombres[3][0]);
        for (int i = 0; i < nombres.length; i++) {
            
                System.out.println("Examen "+(i+1)+" ["+notas[3][i]+"]\t");
        }

        int m = notas.length;
        int n = notas[0].length;
        double promedioest1 = 0;
        double promedioest2 = 0;
        double promedioest3 = 0;
        double promedioest4 = 0;

        System.out.println("Calculando promedios por estudiante...");
        
        for (int j = 0; j < n; j++) {
            double suma = 0;
            for (int i = 0; i < m; i++) {
                suma += notas[0][i];
            }
            promedioest1 = suma / m;
        }
        System.out.println("El Promedio de"+nombres[0][0]+" es: "+promedioest1);

        
        for (int j = 0; j < n; j++) {
            double suma = 0;
            for (int i = 0; i < m; i++) {
                suma += notas[1][i];
            }
            promedioest2 = suma / m;
        }
        System.out.println("El Promedio de"+nombres[1][0]+" es: "+promedioest2);
        
        
        for (int j = 0; j < n; j++) {
            double suma = 0;
            for (int i = 0; i < m; i++) {
                suma += notas[2][i];
            }
            promedioest3 = suma / m;
        }
        System.out.println("El Promedio de"+nombres[2][0]+" es: "+promedioest3);
        
        
        for (int j = 0; j < n; j++) {
            double suma = 0;
            for (int i = 0; i < m; i++) {
                suma += notas[3][i];
            }
            promedioest4 = suma / m;
        }
        System.out.println("El Promedio de "+nombres[3][0]+" es: "+promedioest4);


        System.out.println("Calculando estudiante con mejor promedio...");
        
        double proms[]={
            promedioest1,
            promedioest2,
            promedioest3,
            promedioest4
        };

        for (int i = 0; i < proms.length; i++) {
            System.out.println(proms[i]);
        }
        

        int mejor = 0;
        double mayor = proms[0];


        for (int i = 1; i < proms.length; i++) {
            if (proms[i] > mayor) {
                mayor = proms[i];
                mejor = i;
            }
        }
        System.out.println("\n");
        
        System.out.println("El mejor promedio fue: "+proms[mejor]);
        if (proms[mejor]==proms[0]) {
                System.out.println("Del estudiante: "+nombres[0][0]);
            }
            if (mejor==proms[1]) {
                System.out.println("Del estudiante: "+nombres[1][0]);
            }
            if (mejor==proms[2]) {
                System.out.println("Del estudiante: "+nombres[2][0]);
            }
            if (mejor==proms[3]) {
                System.out.println("Del estudiante: "+nombres[3][0]);
            }
            
            boolean aprueba[]=new boolean[4];

            for (int i = 0; i < proms.length; i++) {
                
                if (proms[i]>=3) {
                    aprueba[i]=true;
                }else{
                    aprueba[i]=false;
                }
                    
            }


            System.out.println("NOTA: True) Si Aprobó ; False) No Aprobó.");
            System.out.println("Nombre\t"+"Ex1:\t"+"Ex2\t"+"Ex3\t"+"Ex4\t"+"Aprueba?");
            
            for (int i = 0; i < proms.length; i++) {
                System.out.print("["+nombres[i][0]+"]\t");
                for (int j = 0; j < aprueba.length; j++) {
                    System.out.print("["+notas[i][j]+"]\t");
                }
                System.out.println("["+aprueba[i]+"]\t");
            }

        
        

        

    }}

