import java.math.BigDecimal;

public class BigDecimalDemo {
    public static void main(String[] args) {
        System.out.println("double:     " + (0.04 - 0.03));
        System.out.println("BigDecimal: " + new BigDecimal("0.04").subtract(new BigDecimal("0.03")));
        System.out.println("from double:" + new BigDecimal(0.03));

        BigDecimal a = new BigDecimal("456576345675.4546376");
        BigDecimal b = new BigDecimal("547634565352.986785764");
        System.out.println("add      " + b.add(a));
        System.out.println("subtract " + b.subtract(a));
        System.out.println("multiply " + b.multiply(a));
        System.out.println("negate   " + b.negate());

        BigDecimal v = new BigDecimal("123.45");
        System.out.println("unscaled=" + v.unscaledValue() + " scale=" + v.scale());
    }
}
