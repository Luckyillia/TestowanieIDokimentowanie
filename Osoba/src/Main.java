public class Main {
    public static void main(String[] args) {
//        int begin = 0;
//        int end = 511;
//        int b = 0;
//        Scanner sc = new Scanner(System.in);
//        for (int i = 0; i < 10; i++) {
//            int sr = (begin + end)/2;
//            System.out.println("Czy twoja liczba mniejsza od (t lub n): "+sr);
//            char inp = sc.nextLine().charAt(0);
//            if(inp == 't'){
//               end = sr - 1;
//            }else {
//                begin = sr;
//            }
//        }
//        System.out.print(end);
//
//        System.out.print("Podaj dlugosc tablicy: ");
//        int size = sc.nextInt();
//        int max = 0;
//        int sum = 0;
//        int inp = 0;
//        double avg;
//        int[] arr = new int[size];
//        System.out.println(" ");
//        for (int i = 0; i < size; i++) {
//            System.out.print("Podaj element: ");
//            inp = sc.nextInt();
//            arr[i] = inp;
//        }
//        max = arr[0];
//        for (int j = size-1; j >= 0; j--) {
//            if(max <= arr[j]){
//                max = arr[j];
//            }
//            sum += arr[j];
//            System.out.print(arr[j] + " | ");
//        }
//        avg = (double) sum / size;
//        System.out.println(" ");
//        System.out.println("Maxymalna liczba wpisana to: "+ max);
//        System.out.println("Srednia to: "+ avg);
//
//
//        int[] array = new int[size];
//        System.out.println(" ");
//
//        for (int i = 0; i < size; i++) {
//            System.out.print("Podaj element do drugej: ");
//             inp = sc.nextInt();
//            array[i] = inp;
//        }
//        for (int j = 0; j < size; j++) {
//            System.out.print(arr[j] + " | ");
//        }
//        System.out.println(" ");
//        for (int j = 0; j < size; j++) {
//            System.out.print(array[j] + " | ");
//        }
//
//        boolean active = true;
//        for (int i = 0; i < size; i++) {
//            if(arr[i] != array[i]){
//                active = false;
//                break;
//            }
//        }
//        if(active){
//            System.out.print("Tablice takie same!");
//        }else{
//            System.out.print("Tablice nie sa takie same!");
//        }
        Osoba o1 = new Osoba(21,7,2007,"Illia","Zaichenko");
        Osoba o2 = new Osoba(1,1,2005,"Janina","Nowak");
        System.out.println(o1);
        System.out.println(o2);
    }
}