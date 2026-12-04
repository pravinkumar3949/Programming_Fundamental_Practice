import javax.swing.plaf.synth.SynthOptionPaneUI;

public class Unary {
   public  static void main() {
       // sign converter
       int a = 5;
       int b = -a;
       System.out.println(b);
       // pre inc  operator
       int p = 4;
       System.out.println(++p);//5
       System.out.println(p);//5
       // post inc operator
       int q = 9;
       System.out.println(q++);//9
       System.out.println(q);//10
       // pre dic operator
       int y = 6;
       System.out.println(--y);//5
       System.out.println(y);//5
       // post inc operator
       int w = 6;
       System.out.println(w--);//6
       System.out.println(w);//5

    }
}
