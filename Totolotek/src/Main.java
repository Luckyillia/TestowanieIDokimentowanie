import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int size = 6;
        Scanner sc = new Scanner(System.in);
        Totolotek k = new Totolotek(size);
        k.wprowadzLiczby(50);
        k.wyswietlWprowadzoneLiczby();
        k.wylosujLiczby(50);
        k.wyswietlWylosowaneLiczby();
        System.out.println("Trafiles w tyle liczb: " + k.ileTrafiono());
        int[] arr = k.trafiena();
        System.out.println("Trafione liczby:");
        for (int i = 0; i < k.ileTrafiono(); i++) {
            if(i != (k.ileTrafiono()-1)){
                System.out.print(arr[i]+", ");
            }else{
                System.out.println(arr[i]);
            }
        }
    }
}