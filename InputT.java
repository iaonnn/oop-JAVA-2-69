import java.util.Scanner; // class รับค่าข้อมูลทางคีบอร์ด
public class InputT {
    public static void main(String[] args) {
        //การรับค่าทางคีย์บอร์ด
        Scanner scan = new Scanner(System.in); 
        System.out.print("ใส่ชื่อของคุณ :");
        String name = scan.nextLine();

        System.out.print("ใส่นามสกุลของคุณ :");
        String sur = scan.nextLine();
        
        System.out.println("ชื่อของคุณคือ "+name);
        System.out.println("นามสกุลของคุณคือ "+name);











        /*//Global Variable
        String a = "Name";

        //System.out.println(a);
        {
        //Local Variable
            String b = "Surname";
            System.out.println(a);
            //System.out.println(b);
        }
        System.out.println(b);

        //เล็ก>ใหญ่
        int a = 10;
        double b = a;
        System.out.println(a);
        System.out.println(b);

        //ใหญ่ > เล็ก
        double c = 20.0;
        int d=(int)c;
        System.out.println(c);
        System.out.println(d);

        //String > int
        String e = "300";
        int f;
        f=Integer.parseInt(e);
        f = f + 60;
        System.out.println(f);*/
    }
    

}
