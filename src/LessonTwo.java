public class LessonTwo {
    static void main(String[] args) {
// задание 13
      /*  int factorial = 1;
        int i = 1;
        while (i <=5) {
            factorial *= i;
            i++;

        }
        System.out.println(factorial);
*/
// задание 14
/*    long mult = 1;
    int i = 1;
    do {
        mult *= i;
        i++;
    }
        while (i<=25);

        System.out.println(mult);
    */
//  задание 15

/*        long num = 7893823445l;
        long sum = 0;
        do {
            sum += num % 10;
            num /= 10;
        }
        while (num > 0);
        System.out.println(sum);
*/
//  задание 16
/*       int count = 0;
        for (int i = 50; i <= 70; i++) {
            boolean simple = true;
            for (int searchSimple = 2; searchSimple <= i / 2; searchSimple++) {
                if (i % searchSimple == 0) {
                    simple = false;
                    break;
                }
            }

                if (simple) {
                count++;
                if (count == 2) {
                    System.out.println(i);
                    break;
                }
           }
        }
*/
//  задание 17
/*        for (int i = 1; i <=100 ; i++) {
            if (i % 7 == 0) {
                System.out.println(i + " Hope");
            }

        }
*/
//  задание 18
    int randomNumber= 48641831;
    int groupNumber = 0;
    while (randomNumber > 0) {
        int group = randomNumber % 1000;
        System.out.print(group + " ");
                    randomNumber /= 1000;
            }
int kmfk = 12241;
        int fdf = ((kmfk % 100) / 10) % 10;
        System.out.println(fdf);





    }
}







