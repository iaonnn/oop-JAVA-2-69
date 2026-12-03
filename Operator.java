public class Operator {
    public static void main(String[] args) {
        int a = 10;
        int b = 4;

        //ตัวดำเนินการทางคณิตศาสตร์
        System.out.println(a+b);
        System.out.println("a+b="+(a+b));
        System.out.println(a+"+"+b+"="+(a+b));
        System.out.println(a+"-"+b+"="+(a-b));
        System.out.println(a+"*"+b+"="+(a*b));
        System.out.println(a+"/"+b+"="+(a/b));
        System.out.println(a+"%"+b+"="+(a%b));

        //ตัวดำเนินการเปรียบเทียบ
        System.out.println(a+"=="+b+"="+(a==b));
        System.out.println(a+"!="+b+"="+(a!=b));
        System.out.println(a+"<"+b+"="+(a<b));
        System.out.println(a+"<="+b+"="+(a<=b));
        System.out.println(a+">"+b+"="+(a>b));
        System.out.println(a+">="+b+"="+(a>=b));

        double c=4.0,d=6.0;
        System.out.println((a==b)||(c==d));
        
    }
}
