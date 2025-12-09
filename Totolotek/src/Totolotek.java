import java.util.Random;
import java.util.Scanner;

public class Totolotek {
    private int[] wprowadzoneLiczby;
    private int[] wylosowaneLiczby;

    public Totolotek(int size) {
        this.wprowadzoneLiczby = new int[size];
        this.wylosowaneLiczby = new int[size];
    }

    public void wprowadzLiczby(int zakres) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Wprowadz 6 liczb unikalnych w zkresie od 1 do "+(zakres-1));
        boolean[] check = new boolean[zakres];
        for (int i = 0; i < wprowadzoneLiczby.length; i++) {
            int temp;
            do {
                System.out.println("Podaj liczbe");
                temp = sc.nextInt();
                if(temp >= zakres || temp < 0){
                    System.out.println("Liczba jest poza zakresem");
                    continue;
                }
                if(check[temp]){
                    System.out.println("Liczba juz jest podana");
                }
            } while (temp >= zakres || temp < 0 || check[temp]);
            this.wprowadzoneLiczby[i] = temp;
            check[temp] = true;
        }
    }
    public void wyswietlWprowadzoneLiczby() {
        for (int i = 0; i < wprowadzoneLiczby.length; i++) {
            if(i != (wprowadzoneLiczby.length-1)){
                System.out.print(wprowadzoneLiczby[i]+", ");
            }else{
                System.out.println(wprowadzoneLiczby[i]);
            }
        }
    }

    public void wylosujLiczby(int zakres) {
        Random ra = new Random();
        boolean[] check = new boolean[zakres];
        for (int i = 0; i < wylosowaneLiczby.length; i++) {
            int temp;
            do {
                temp = ra.nextInt(0,zakres);
            } while (check[temp]);
            this.wylosowaneLiczby[i] = temp;
            check[temp] = true;
        }
    }
    public void wyswietlWylosowaneLiczby() {
        for (int i = 0; i < wylosowaneLiczby.length; i++) {
            if(i != (wylosowaneLiczby.length-1)){
                System.out.print(wylosowaneLiczby[i]+", ");
            }else{
                System.out.println(wylosowaneLiczby[i]);
            }
        }
    }
    public int ileTrafiono(){
        int count = 0;
        for (int i = 0; i < wprowadzoneLiczby.length; i++) {
            for (int j = 0; j < wprowadzoneLiczby.length; j++) {
                if(wprowadzoneLiczby[i] == wylosowaneLiczby[j]){
                    count++;
                    break;
                }
            }
        }
        return count;
    }
    public int[] trafiena(){
        int[] trafione = new int[ileTrafiono()];
        int ile = 0;
        for (int i = 0; i < wprowadzoneLiczby.length; i++) {
            for (int j = 0; j < wprowadzoneLiczby.length; j++) {
                if(wprowadzoneLiczby[i] == wylosowaneLiczby[j]){
                    trafione[ile++] = wprowadzoneLiczby[i];
                    break;
                }
            }
        }
        return trafione;
    }
}
