/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog6112eq1;

/**
 *
 * @author lab_services_student
 */
public class ProductSales implements IProduct{

    @Override
    public int TotalSales(int[][] productSales) {
        int totsales = 0;
        for (int[] productSale : productSales) {
            for (int j = 0; j < productSales[0].length; j++) {
                totsales += productSale[j];
            }
        }
        return totsales;
    }

    @Override
    public double AverageSales(int[][] productSales) {
        double avgsales = Double.valueOf(TotalSales(productSales)) / Double.valueOf(productSales.length * productSales[0].length);
        return avgsales;
    }

    @Override
    public int MaxSale(int[][] productSales) {
        int result = 0;
        for (int[] productSale : productSales) {
            for (int j = 0; j < productSales[0].length; j++) {
                if (productSale[j] > result) {
                    result = productSale[j];
                }
            }
        }
        return result;
    }

    @Override
    public int MinSale(int[][] productSales) {
        int result = productSales[0][0];
        for (int[] productSale : productSales) {
            for (int j = 0; j < productSales[0].length; j++) {
                if (productSale[j] < result) {
                    result = productSale[j];
                }
            }
        }
        return result;
    }
    
//    public static int[] Flatten(int[][] productSales) {
//        for (int i = 0; i < productSales.length; i++) {
//            
//        }
//    }
}
