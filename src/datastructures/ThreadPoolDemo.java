package datastructures;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolDemo {
    public ThreadPoolDemo(){};

    public static void printProcess(){

        //Tạo ThreadPool chứa tối đa 3 Threads
        ExecutorService executor = Executors.newFixedThreadPool(3);
        //Gửi 6 công việc vào Pool
        for(int i = 1; i <= 6; i++){
            int taskId = i;
            executor.submit(() -> {
                System.out.println("Đang xử lý Task " +taskId+ " bởi " + Thread.currentThread().getName());
                try{
                    Thread.sleep(1000); //Gỉa lập công việc tốn 1s
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
            });
        }
        executor.shutdown();
    }
}
