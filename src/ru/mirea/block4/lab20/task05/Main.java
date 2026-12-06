package ru.mirea.block4.lab20.task05;
import java.util.Arrays;
public class Main {
    static class Matrix<T extends Number> {
        private final double[][] data;
        Matrix(T[][] values) {
            if (values.length == 0 || values[0].length == 0) throw new IllegalArgumentException("Empty matrix");
            data = new double[values.length][values[0].length];
            for (int i=0;i<values.length;i++) {
                if (values[i].length != data[0].length) throw new IllegalArgumentException("Invalid dimensions");
                for(int j=0;j<data[i].length;j++) data[i][j]=values[i][j].doubleValue();
            }
        }
        Double[][] add(Matrix<?> b) {
            if(data.length!=b.data.length || data[0].length!=b.data[0].length) throw new IllegalArgumentException("Different dimensions");
            Double[][] r=new Double[data.length][data[0].length];
            for(int i=0;i<r.length;i++) for(int j=0;j<r[i].length;j++) r[i][j]=data[i][j]+b.data[i][j];
            return r;
        }
        Double[][] multiply(Matrix<?> b) {
            if(data[0].length!=b.data.length) throw new IllegalArgumentException("Different dimensions");
            Double[][] r=new Double[data.length][b.data[0].length];
            for(int i=0;i<r.length;i++) for(int j=0;j<r[i].length;j++) { r[i][j]=0.0; for(int k=0;k<data[0].length;k++) r[i][j]+=data[i][k]*b.data[k][j]; }
            return r;
        }
        Double[][] scale(double factor) {
            Double[][] r=new Double[data.length][data[0].length];
            for(int i=0;i<r.length;i++) for(int j=0;j<r[i].length;j++) r[i][j]=data[i][j]*factor;
            return r;
        }
    }
    public static void main(String[] args) {
        var a=new Matrix<>(new Integer[][]{{1,2},{3,4}});
        var b=new Matrix<>(new Double[][]{{2.0,1.0},{1.0,2.0}});
        System.out.println(Arrays.deepToString(a.add(b)));
        System.out.println(Arrays.deepToString(a.multiply(b)));
        System.out.println(Arrays.deepToString(a.scale(2)));
    }
}
