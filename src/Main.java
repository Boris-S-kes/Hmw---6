public class Main {
    public static void main(String[] args) {
        System.out.println( " Hello world! " );
        for (int i = 0; i <= 10; i = i + 1 ) {
            System.out.println(i);
        }
        System.out.println("task 2 ");
            for (int q = 10; q >= 1; q = q - 1 ) {
                System.out.println(q);
            }
              System.out.println( "task 3 ");
                for ( int e = 2; e <= 17; e = e + 2) {
                    System.out.println(e);
                }
                System.out.println("task 4 ");
                for ( int w = 10; w >=-10; w = w -1 ) {
                    System.out.println(w);
                }
                System.out.println(" tack 5 ");
                for (int v = 1904; v <= 2096; v = v + 4) {
                    System.out.println(  v + " год является високосным. ");
                }
                System.out.println(" track 6 ");
                for (int a = 0; a <= 98; a = a + 7) {
                    System.out.println(a);
                }
                System.out.println(" track 7 ");
                for (int s = 1; s <= 512; s = s * 2 ) {
                    System.out.println(s);
                }
                System.out.println(" track 8 ");
                int salary = 29000;
                int total = 0;
                for (int d = 0; d < 12; d = d + 1) {
                    total = total + salary;
                    System.out.println(" Месяц " + d + " сумма накоплений равна " + total + " рублей " );
                }
                System.out.println(" track 9 ");
                int capital = 29000;
                double total2 = 0;
                for ( int f = 0; f <= 12; f++) {
                     double proCent = total2 * 1.1;
                     total2 = capital + proCent;
                    System.out.println(" Месяц " + f + " сумма накоплений равна " + total2 + " рублей");
                }
                System.out.println(" TRACK 10 ");
                int num = 2;
                for ( int y = 1; y <= 10; y++) {
                    System.out.println( num +"*" + y + "=" + num * y);
                }


            }
          }





