import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;



public class Main {
    public static void main(String[] args) {


        try (Connection conn = DatabaseConnection.getConnection()) {

            if (conn != null) {
                System.out.println("Connected to MySQL successfully.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        equipmentDAO eqDAO = new equipmentDAO();

        List<equipment> equipmentList = eqDAO.getAllEquipment();

        for(equipment eq : equipmentList) {
            System.out.println(eq.printEquipment());
        }
        // System.out.println("Total equipment: " + count);
        equipment eqT = new equipment("Test Equipment", 85, 120);
        System.out.println("CRTICAL HEALTH EQUIPMENT:");
        List<equipment> criticalHealthEquipment = eqT.getCriticalHealthEquipment(equipmentList);
        // for(equipment eq : criticalHealthEquipment) {
        //     System.out.println(eq.printEquipment());
        // }
        System.out.println("\nTOTAL CRITICAL HEALTH EQUIPMENT: " + criticalHealthEquipment.size());

        System.out.println("CRITICAL HEALTH EQUIPMENT SORTED BY HEALTH SCORE:");
        eqT.getEquipmentSorted(criticalHealthEquipment);
        for(equipment eq : criticalHealthEquipment) {
                System.out.println(eq.printEquipment());
            }
        //BEGIN Insert equipment data from text file------------------------

        // infoGen generator = new infoGen();
        // System.out.println("Inserting equipment data...");
        // equipmentDAO eqDAO = new equipmentDAO();


        // try(BufferedReader reader = new BufferedReader(new FileReader("electronics.txt")))
        // {
        //     String line;
        //     while((line = reader.readLine()) != null)
        //     {
                
        //             String name = line.trim();
        //             int healthScore = generator.generateHealthScore();
        //             int voltageRating = generator.generateVoltageRating();
        //             equipment eq = new equipment(name, healthScore, voltageRating);
        //             eqDAO.insertEquipment(eq); 
        //             System.out.println("Inserted: " + eq.printEquipment());

        //     }

        // }
        // catch(IOException e)
        // {
        //     e.printStackTrace();
        // }   

        //END Insert equipment data from text file------------------------

        //BEGIN create objects list from database------------------------


        

    }

       
    
}