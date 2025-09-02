/** Samuel Rincon Rodriguez y Marco Rodriguez **/
import java.util.Scanner;
class Menu {
    public static void main(String[] args) {
        int opcion;
        do {
            opcion = menuP();
            switch (opcion) {
                case 1: System.out.println("escogiste: Helado de chocolate"); break;
                case 2: System.out.println("escogiste: Helado de vainilla"); break;
                case 3: System.out.println("escogiste: Helado de mora"); break;
                case 4: System.out.println("escogiste: helado de maracuya"); break;
                case 5: System.out.println("escogiste: Helado de chicle"); break;
                case 6: System.out.println("programa terminado"); break;
            }
            if (opcion == 6) break;

            opcion = menuT();
            switch (opcion) {
                case 1: System.out.println("escogiste: Cono simple"); break;
                case 2: System.out.println("escogiste: Cono doble"); break;
                case 3: System.out.println("escogiste: Vaso pequeño"); break;
                case 4: System.out.println("escogiste: Vaso pequeño"); break;
                case 5: break; // volver al menú principal
            }
            if (opcion == 5) continue;

            opcion = menuS();
            switch (opcion) {
                case 1: System.out.println("escogiste: Salsa de kiwi"); break;
                case 2: System.out.println("escogiste: Salsa de fresa"); break;
                case 3: System.out.println("escogiste: Salsa de curuba"); break;
                case 4: break; // volver al menú principal
            }
            if (opcion == 4) continue;

            opcion = menuA();
            switch (opcion) {
                case 1:
                    System.out.println("escogiste: Galleta de corazon");
                    System.out.println("compra finalizada");
                    break;
                case 2:
                    System.out.println("escogiste: Chispitas");
                    System.out.println("compra finalizada");
                    break;
                case 3:
                    break; // volver al menú principal sin imprimir nada
            }

        } while (opcion != 6);
    }    

    public static int menuP(){
        Scanner entrada = new Scanner(System.in);
        int opcion=0;
        System.out.println("***Heladeria Holow Night***");
        System.out.println("*     Menu principal      *");
        System.out.println("* 1. Helado de chocolate  *");
        System.out.println("* 2. Helado de vainilla   *");
        System.out.println("* 3. Helado de mora       *");
        System.out.println("* 4. helado de maracuya   *");
        System.out.println("* 5. Helado de chicle     *");
        System.out.println("* 6.Terminar              *");
        System.out.println("***************************");
        opcion = entrada.nextInt();
        return opcion;
    }  

    public static int menuT(){
        Scanner entrada = new Scanner(System.in);
        int opcion=0;
        System.out.println("***Heladeria Holow Night***");
        System.out.println("*     Tipo de helado      *");
        System.out.println("* 1.Cono simple           *");
        System.out.println("* 2.Cono doble            *");
        System.out.println("* 3.Vaso pequeño          *");
        System.out.println("* 4.Vaso pequeño          *");
        System.out.println("* 5.Menu principal        *");
        System.out.println("***************************");
        opcion = entrada.nextInt();
        return opcion;
    }    

    public static int menuS(){
        Scanner entrada = new Scanner(System.in);
        int opcion=0;
        System.out.println("***Heladeria Holow Night***");
        System.out.println("*        Salsas           *");
        System.out.println("* 1.Salsa de kiwi         *");
        System.out.println("* 2.Salsa de fresa        *");
        System.out.println("* 3.Salsa de curuba       *");
        System.out.println("* 4.Menu principal        *");
        System.out.println("***************************");
        opcion = entrada.nextInt();
        return opcion;
    }

    public static int menuA(){
        Scanner entrada = new Scanner(System.in);
        int opcion=0;
        System.out.println("***Heladeria Holow Night***");
        System.out.println("*       Agregados         *");
        System.out.println("* 1.Galleta de corazon    *");
        System.out.println("* 2.Chispitas             *");
        System.out.println("* 3.Menu principal        *");
        System.out.println("***************************");
        opcion = entrada.nextInt();
        return opcion;
    }
}