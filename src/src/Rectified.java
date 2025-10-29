import java.util.Scanner;

public class Rectified {
    static void main() {
    Scanner sc = new Scanner(System.in);


    /*
    CORREGIDO POR DENISE NAME
     */

        // clases
            double mates = sc.nextDouble();
            double catalan = sc.nextDouble();
            double fisica = sc.nextDouble();
            double quimica = sc.nextDouble();
            double biologia = sc.nextDouble();

        double notaFinalBachi = (mates + catalan + fisica + quimica + biologia) / 5;

        int notaTFG = sc.nextInt();

        String asgOptSl = "Fisica y quimica";

        // examen notas
            double examenFisica = 9;
            double examenQuimica = 8.5;

        double npAsgOptSl = (20 * 8.5 / 100) + (20 * 9 / 100);

        double nf = notaFinalBachi + ((double) (10 * 9) / 100) + npAsgOptSl;

        System.out.println(nf);

        if (nf >= 13){
            System.out.println("Accedes a la carrera de medicina, mates y física, ingenieria aeroespacial, biomedicina...");
        } else if (nf < 13) {
            System.out.println("Puedes acceder a enfermeria, criminologia, ingenieria informatica, veterinaria, derecho,...");
        } else if (nf == 5) {
            System.out.println("acc a ingenieria");
        } else {
            System.out.println("El que no vale, para ADE");

            // no se como calcular notas de bachi nunca he estado en bachi :D
        }
    }
}