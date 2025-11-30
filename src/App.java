public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Vaya introduciendo números enteros y pulsando INTRO: ");
        int[] num = new int[12];
        for (int i = 0; i < num.length; i++) {
            num[i] = Integer.parseInt(System.console().readLine());
        }

        System.out.println("Array original:");
        for (int i = 0; i < num.length; i++) {
            System.out.printf("|%3d ", i);
        }
        System.out.println("|");
        System.out.println("-------------------------------------------------------------");
        for (int i = 0; i < num.length; i++) {
            System.out.printf("|%3d ", num[i]);
        }
        System.out.println("|");
        System.out.println();

        int[] numRotado = new int[12];
        for (int i = 0; i < num.length; i++) {
            if (i >0 && i<num.length)
                numRotado[i] = num[i -1];
            if (i==0)
                numRotado[i]=num[num.length-1];
        }

        System.out.println("Array rotado a la derecha una posicion:");
        for (int i = 0; i < num.length; i++) {
            System.out.printf("|%3d ", i);
        }
        System.out.println("|");
        System.out.println("-------------------------------------------------------------");
        for (int i = 0; i < num.length; i++) {
            System.out.printf("|%3d ", numRotado[i]);
        }
        System.out.println("|");
    }
}
