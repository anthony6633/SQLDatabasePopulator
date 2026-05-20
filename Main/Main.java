import java.sql.Connection;
import java.sql.SQLException;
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

        infoGen generator = new infoGen();
        System.out.println("Inserting equipment data...");
        equipmentDAO eqDAO = new equipmentDAO();


        try(BufferedReader reader = new BufferedReader(new FileReader("electronics.txt")))
        {
            String line;
            while((line = reader.readLine()) != null)
            {
                
                    String name = line.trim();
                    int healthScore = generator.generateHealthScore();
                    int voltageRating = generator.generateVoltageRating();
                    equipment eq = new equipment(name, healthScore, voltageRating);
                    eqDAO.insertEquipment(eq); 
                    System.out.println("Inserted: " + eq.printEquipment());

            }

        }
        catch(IOException e)
        {
            e.printStackTrace();
        }   

        

    }

       
    
}