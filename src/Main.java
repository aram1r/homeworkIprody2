import java.util.Arrays;

//Комментарий для ветки Examination
public class Main{
    public static void main(String[] args) {
        changeMassive(new int[] {1,0,1,1,0,0,0,0,0,1});
        System.out.println(" ");
        fillMassive();
        System.out.println(" ");
        System.out.println(Arrays.toString(upscaleMassive(new int[]{1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1})));
        fillDiagonalesInMassive(new int[5][5]);

        System.out.println(Arrays.toString(fillMassiveOfRandomLength(10, 5)));
        System.out.println(" ");
        findMaxValueInMassive(new int[]{1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1});
        System.out.println(" ");
        System.out.println(findBalancePointInMassive(new int[]{6, 2, 1, 3, 5}));
    }

    //1
    public static void changeMassive(int [] massive) {
        for (int i = 0; i < massive.length; i++) {
            System.out.print((massive[i] = massive[i] == 0 ? 1 : 0) + " ");
        }
    }

    //2
    public static void fillMassive() {
        int [] massive = new int[100];
        for (int i = 0; i < massive.length; i++) {
            System.out.printf(( massive[i] = i++) + " ");
        }
    }

    //3
    public static int[] upscaleMassive(int [] massive) {
        int[] massiveCopy = new int[massive.length];
        for (int i = 0; i < massive.length; i++) {
            if (massive[i] < 6) {
                massiveCopy[i] = massive[i]*2;
            } else {
                massiveCopy[i] = massive[i];
            }
        }
        return massiveCopy;
    }

    //4
    public static void fillDiagonalesInMassive(int [][] massive) {
        //Заполняем основную диагональ
        for (int i = 0, j =0; i < massive.length; i++, j++) {
            if (i == j) {
                massive[i][j] = 1;
            }
        }
        printDoubleMassive(massive);


        massive = new int[5][5];
        //Заполнение второстепенной диагонали
        for (int i = 0, j=massive[i].length-1; i < massive.length; i++, j--) {
            if ((massive.length - 1 - i) == j) {
                massive[i][j] = 1;
            }
        }

        printDoubleMassive(massive);
        massive = new int[5][5];
        //Заполнение боковой диагонали
        for (int i = 1, j = 0; i < massive.length; i++, j++) {
            if (i == j+1) {
                massive[i][j] = 1;
            }
        }
        printDoubleMassive(massive);
    }

    private static void printDoubleMassive(int[][] massive) {
        System.out.print("\n");
        for (int[] ints : massive) {
            for (int anInt : ints) {
                System.out.printf(anInt + " ");
            }
            System.out.print("\n");
        }
    }

    //5
    private static int[] fillMassiveOfRandomLength(int len, int initialValue) {
        int[] massive = new int[len];
        Arrays.fill(massive, initialValue);
        return massive;
    }

    //6
    public static void findMaxValueInMassive (int[] massive) {
        int maxValue = 0;
        for (int i : massive) {
            if (i > maxValue) {
                maxValue = i;
            }
        }
        System.out.println(maxValue);
    }

    //7
    public static boolean findBalancePointInMassive (int[] massive) {
        int total = 0;
        for (int i : massive) {
            total+=i;
        }
        int right = 0, left = total;
        for (int i = massive.length-1; i >= 0; i--) {
            right += massive[i];
            if (left == right) {
                return true;
            } else {
                left -= massive[i];
            }
        }
        return false;
    }
}