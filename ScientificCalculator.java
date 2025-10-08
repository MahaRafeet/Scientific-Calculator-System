public class ScientificCalculator {
    private double lastResult;

    public double getLastResult() {
        return lastResult;
    }

    public void setLastResult(double lastResult) {
        this.lastResult = lastResult;
    }

    public double add(double a, double b) {
        lastResult = a + b;
        return lastResult;
    }

    public double subtract(double a, double b) {
        lastResult = a - b;
        return lastResult;
    }

    public double multiply(double a, double b) {
        lastResult = a * b;
        return lastResult;
    }

    public double divide(double a, double b) {
        lastResult = a / b;
        return lastResult;
    }

    public double power(double base, double exponent) {
        lastResult = Math.pow(base, exponent);
        return lastResult;
    }

    public double squareRoot(double value) {
        if (value < 0) {
            System.out.println("Error, Logarithm undefined");
            lastResult = Double.NaN;
        } else {
            lastResult = Math.sqrt(value);
        }
        return lastResult;
    }

    public double sine(double angleInDegrees) {
        double angleInRadians = Math.toRadians(angleInDegrees);
        lastResult = Math.sin(angleInRadians);
        return lastResult;
    }

    public double cosine(double angleInDegrees) {
        double angleInRadians = Math.toRadians(angleInDegrees);
        lastResult = Math.cos(angleInRadians);
        return lastResult;
    }

    public double tangent(double angleInDegrees) {
        //check case angle 90 and 270 where sin is undefined
        if (angleInDegrees % 180 == 90) {
            System.out.println("Undefined");
            lastResult = Double.NaN;
        } else {
            double angleInRadians = Math.toRadians(angleInDegrees);
            lastResult = Math.tan(angleInRadians);
        }
        return lastResult;
    }

    public double logarithm(double value) {
        if (value <= 0) {
            System.out.println("Error, Logarithm undefined for value <=0 ");
            lastResult = Double.NaN;
        } else {
            lastResult = Math.log10(value);
        }
        return lastResult;
    }

    public double naturalLog(double value) {
        if (value <= 0) {
            System.out.println("Undefined");
            lastResult = Double.NaN;
        } else {
            lastResult = Math.log(value);
        }
        return lastResult;
    }


}
