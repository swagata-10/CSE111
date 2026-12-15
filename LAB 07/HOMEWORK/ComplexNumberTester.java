public class ComplexNumberTester {
    public static void main(String[] args) {
        ComplexNumber cn1 = new ComplexNumber();
        System.out.println(cn1.details());
        System.out.println("----------------");
        ComplexNumber cn2 = new ComplexNumber(5.0, 7.0);
        System.out.println(cn2.details());
    }
}

class RealNumber {
    public double realValue;
    public RealNumber() {
        this(0.0);
    }
    public RealNumber(double realValue) {
        this.realValue = realValue;
    }
    public String getReal(){
        return "RealPart: " + realValue;
    }
}

class ComplexNumber extends RealNumber{
    double img;

    ComplexNumber() {
        super(1.0);
        img = 1.0;
    }

    ComplexNumber(double a, double b) {
        super(5);
        img = b;
    }

    String details() {
        System.out.println(getReal());
        System.out.print("Imaginary Part: " + img);
        return "";
    }
}