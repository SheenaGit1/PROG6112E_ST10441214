/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prog6112eq1;

/**
 *
 * @author lab_services_student
 */
public class PROG6112EQ1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) { 
        // TODO code application logic here
//        int[] PSYear1 = {300,150,700};
//        int[] PSYear2 = {250,200,600};
//        int[][] PSAll = {PSYear1,PSYear2};
        int[][] PSArray = {{300,150,700},{250,200,600}};
        //creating instance of productsales class
        ProductSales PSInstance = new ProductSales();
        //calling methods from the class and displaying
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("-----------------------------------------------");
        System.out.println("Total sales: "+ PSInstance.TotalSales(PSArray));
        System.out.println("Average sales: "+(int) Math.round(PSInstance.AverageSales(PSArray)));
        System.out.println("Maximum sales: "+ PSInstance.MaxSale(PSArray));
        System.out.println("Minimum sales: "+ PSInstance.MinSale(PSArray));
        System.out.println("-----------------------------------------------");
               
        
    }
    
}
