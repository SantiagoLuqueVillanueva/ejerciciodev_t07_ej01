public class App {
    public static void main(String[] args) throws Exception {
        int [] ind = new int [12];

        int [] num = new int [12];

        for (int i = 0; i < ind.length; i++) {
            System.out.print((ind[i] = i) + " ");
        }

        System.out.println();

        num[0] = 39;
        num[1] = -2;
        num[4] = 0;
        num[6] = 14;
        num[8] = 5;
        num[9] = 120;

        for (int i = 0; i < num.length; i++) {
            System.out.print((num[i]) + " ");
        }


    }
}
