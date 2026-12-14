class Task1 extends Thread
{
    public void run()
    {
        for(int i=0;i<10;i++)
        {
            System.out.print("#");
        }
    }
   
}
class Task2 extends Thread
{
    public void run()
    {
        for(int i=0;i<10;i++)
        {
            System.out.print("%");
        }
    }
}
public class Multithreading
{
    public static void main(String[] args) {
      Task1 t1= new Task1();
      Task2 t2= new Task2();
      t1.start(); 
      t2.start();
    }
    
}