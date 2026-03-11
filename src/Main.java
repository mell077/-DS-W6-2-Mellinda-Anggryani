import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //input sring
        Scanner sc = new Scanner(System.in);
        System.out.println("Masukkan umur daftar antriannya: ");
        String input = sc.nextLine();

        System.out.println("antiannya adalah: " + input);

        //split string input menjadi array of string
        String[] arrInput = input.split(" ");
        System.out.println("string arraynya: " + String.join(",", arrInput));

        //ubah array stringnya jadi integer
        int[] arrInt = new int[arrInput.length];
        for (int i = 0; i < arrInput.length; i++) {
            arrInt[i] = Integer.parseInt(arrInput[i]);
        }
        

        //buat priority queue
        Queue<Integer> quequeLolos = new PriorityQueue<>();
        Queue<Integer> quequeTidakLolos = new PriorityQueue<>();

        //masukkan data ke dalam Queue
        for (int i = 0; i < arrInt.length; i++) {
            System.out.println("memproses umur: " + arrInt[i]);
            if(arrInt[i] >= 20 && arrInt[i] <= 118) { // Ganti 27 jadi 20
            quequeLolos.add(arrInt[i]);
            System.out.println("umur " + arrInt[i] + " lolos");
        } else {
            quequeTidakLolos.add(arrInt[i]);
        }
    }

        //tampilan antrian
        System.out.println("Antrian yang lolos: ");
        Iterator<Integer> iteratorLolos = quequeLolos.iterator(); 
        while (iteratorLolos.hasNext()) {
            System.out.println(iteratorLolos.next());
        }

        //tampilan antrian 
        System.out.println("Antrian yang tidak lolos: ");
        Iterator<Integer> iteratorSisa = quequeTidakLolos.iterator(); 
        while (iteratorSisa.hasNext()) {
            System.out.println(iteratorSisa.next()); 
        }
    }
}