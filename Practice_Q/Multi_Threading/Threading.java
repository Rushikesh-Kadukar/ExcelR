package Multi_Threading;

class Mynumber implements Runnable{
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.print(i+",");
        }
    }
}

class MyChar extends Thread{
    public void run(){
        for(char i='A';i<='J';i++){
            System.out.print(i+",");
        }
    }
}


public class Threading{
    public static void main(String[] args){
        Mynumber mynumber=new Mynumber();
        Thread mythread=new Thread(mynumber);
        MyChar mycharecter=new MyChar();

        mythread.start();
        mycharecter.start();

    }
}