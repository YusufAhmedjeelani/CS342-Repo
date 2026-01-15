import java.lang.Math;
public class MeansCalculations {

    public static double arithmeticMean(double[] values){
        //TODO calculate the arithmetic mean of values and return the double.
        double sum = 0.0;
        for(double val : values){
            sum += val;
        } //Add all values to sum
        return sum / values.length;
    }
    public static double geometricMean(double[] values){
        //TODO calculate the geometric mean of values and return the double.
        double x = 1;
        double y = (double) 1 / values.length;
        for(double val : values){
            x *= val;
        }
        return Math.pow(x, y);
    }
    public static double weightedArithmeticMean(double[] values, double[] weights ){
        //TODO calculate the weighted arithmetic mean of values with weights and return the double.

        double numerator = 0.0;
        double denominator = 0.0;

        for(int i = 0; i < values.length; i++){
            numerator += values[i] * weights[i]; //Multiplies then adds the values for numerator
            denominator += weights[i]; //Adds all the weights values for denominator
        }
        return numerator / denominator; //Return the fraction
    }
    public static double[] movingGeometricMean(double[] values){
        //TODO calculate the array of geometric means for values. The array you return should have the same length as the input array

        double[] returnArray = new double[values.length];

        double val = 1.0;
        for(int i = 0; i < values.length; i++){
            val *= values[i];
            returnArray[i] = Math.pow(val,1.0 / (i +1));
        }
        return returnArray; //returns an array?
    }



}
