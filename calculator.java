public class Calculator {
    
    /**
     * Adds two numbers
     */
    public double add(double a, double b, double c, double d) {
        return a + b + c + d;
    }
    
    /**
     * Subtracts b from a //comment
     */
    public double subtract(double a, double b) {
        return a - b;
    }
    
    /**
     * Multiplies two numbers
     */
    public double multiply(double a, double b, double c) {
        return a * b * c;
    }
    
    /**
     * Divides a by b
     * @throws ArithmeticException if b is zero
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
    
    /**
     * Returns the remainder of a divided by b
     */
    public double modulo(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a % b;
    }
    
    /**
     * Returns the power of a raised to b
     */
    public double power(double a, double b) {
        return Math.pow(a, b);
    }
    
    /**
     * Returns the square root of a
     */
    public double squareRoot(double a) {
        if (a < 0) {
            throw new ArithmeticException("Cannot take square root of negative number");
        }
        return Math.sqrt(a);
    }
}
