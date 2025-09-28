import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Driver {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        Polynomial p = new Polynomial();
        System.out.println("p(3) = " + p.evaluate(3));

        double[] c1 = {6, 5};
        int[] e1 = {0, 3};
        Polynomial p1 = new Polynomial(c1, e1);

        double[] c2 = {-2, -9};
        int[] e2 = {1, 4};
        Polynomial p2 = new Polynomial(c2, e2);

        Polynomial s = p1.add(p2);
        System.out.println("s(0.1) = " + s.evaluate(0.1));
        if (s.hasRoot(1)) {
            System.out.println("1 is a root of s");
        } else {
            System.out.println("1 is not a root of s");
        }

        Polynomial q = p1.multiply(p2);
        System.out.println("q(0.1) = " + q.evaluate(0.1));

        File file = new File("testedpoly.txt");
        Polynomial fPoly = new Polynomial(file);
        System.out.println("fPoly(2) = " + fPoly.evaluate(2));

        String outputPath = "filetosave.txt";
        fPoly.saveToFile(outputPath);
        System.out.println("Polynomial saved to " + outputPath);
    }
}
