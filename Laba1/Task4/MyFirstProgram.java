package Laba1.Task4;
import java.util.*;
class MyFirstClass {
    public static void main(String[] args){
        MySecondClass msc = new MySecondClass(7);
        msc.Set(0);
        double mean = msc.Mean();
        System.out.println(mean);
        msc.arrPrint();
    }
}
class MySecondClass{
    Scanner scan = new  Scanner(System.in);
    Random rnd = new Random();
    private int[] ints;
    public MySecondClass(int size){
        ints = new int[size];
        for(int i = 0; i<ints.length;i++){
            ints[i] = rnd.nextInt(100);
        }
    }
    public int Get(int index){
        return ints[index];
    }
    public void Set(int index){
        System.out.print("Введите число: ");
        int newNum = scan.nextInt();
        ints[index] = newNum;
    }
    public double Mean(){
        double sum = 0.0;
        for(int i = 0; i<ints.length;i++){
            sum+=ints[i];
        }
        return sum/(ints.length);
    }
    public void arrPrint(){
        for(int i = 0;i<ints.length;i++){
            System.out.print(ints[i]+" ");
        }
    }
}
