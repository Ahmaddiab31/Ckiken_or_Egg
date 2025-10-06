import java.util.Scanner;
import java.lang.*;

public class ChikenOrEgg implements Runnable {
    //Ссылка на объект потока
    Thread thread;
    public ChikenOrEgg (int W,int S) throws InterruptedException {
        Thread thread1 = new Thread(this, " Курица ");
        Thread thread2 = new Thread(this, " Яйцо ");
// Создание объекта потока
        switch(W){
            case 1:
                if(S==1){
                    thread1.setPriority(Thread. MIN_PRIORITY);
                }
                thread1.start();
                break;
            case 2:
                if(S==2){
                    thread2.setPriority(Thread. MIN_PRIORITY);
                }
// Запуск потока
                thread2.start();
                break;
            case 3:
                if(S==1) {

                    Thread.sleep(2000);
                    System.out.println("Курица win");
                }
                if(S==2){
                    Thread.sleep(2000);
                    System.out.println("Яйцо win");
                }


        }}

    @Override
    public void run () {
        try {
            System.out.println("Дочерний поток запущен");
            Thread.sleep(1000);

            for (int i=0;i<100;i++){

                System.out.println(Thread.currentThread().getName() );

            }

        }catch (InterruptedException e) {

        }
    }}
