/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package health_center_final;
import java.io.*;
import java.util.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class IndividualRecords {
    
    private static ArrayList<Persons> persons = new ArrayList<>();
    
    public static void addRecord(Persons person){ //person = record
        persons.add(person); // the records kay iyang i add sa arraylist
        System.out.print(persons.size());
    }
    
    
    public static boolean removeRecord(String barangayID){
       try { 
        for (int i = 0; i < persons.size(); i ++){
                if (persons.get(i).getBarangayID().equals(barangayID)){
                     persons.remove(i);
                     return true;
                }
                        }
        
       }
       catch (Exception e)  {
           e.printStackTrace();
    
    }
        return false;
    }

    
    public static ArrayList<Persons> getRecord(){
        return persons;
    }
    
    public static void updateRecord(Persons updatedPerson){
        ArrayList <String> lines = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader
        (new FileReader("Health_Center_Records.txt"))){
            
            String line;
            
            while ((line = reader.readLine()) != null){
            
                String [] data = line.split("\t\t");
                
                if(data [0].equals(updatedPerson.getBarangayID())){
                
                    line = 
                                String.valueOf(updatedPerson.getBarangayID())+ "\t\t" + 
                                String.valueOf(updatedPerson.getmobile()) + "\t\t" + 
                                String.valueOf(updatedPerson.getlastname())+ "\t\t" +
                                String.valueOf(updatedPerson.getfirstname()) + "\t\t" +
                                String.valueOf(updatedPerson.getage()) + "\t\t" + 
                                String.valueOf(updatedPerson.getsex())+ "\t\t" +
                                String.valueOf(updatedPerson.getaddress())+ "\t\t" +
                                String.valueOf(updatedPerson.getcomplaint()) + "\t\t" + 
                                String.valueOf(updatedPerson.getmedicalHistory()) + "\t\t" + 
                            
                                String.valueOf(updatedPerson.getweight()) + "\t\t" + 
                                String.valueOf(updatedPerson.getheight()) + "\t\t" + 
                                String.valueOf(updatedPerson.getbodyTemp()) + "\t\t" + 
                                String.valueOf(updatedPerson.getpulseRate()) + "\t\t" + 
                                String.valueOf(updatedPerson.getbloodPressure()) + "\t\t"+
                                String.valueOf(updatedPerson.getrespirationRate()) + "\t\t"+
                            
                                String.valueOf(updatedPerson.getservice().toUpperCase()) + "\t\t" + 
                                String.valueOf(updatedPerson.getmadicine_supplyGiven())+ "\t\t" +
                                String.valueOf(updatedPerson.getreferal())+ "\t\t";
                
                }
                lines.add(line);
            
            
            }
        
        }
        catch (Exception e){
            e.printStackTrace();
        
        }
    
      try (BufferedWriter writer = new BufferedWriter(new FileWriter
        ("Health_Center_Records.txt"));){
          for (String s : lines ){
          writer.write(s);
          writer.newLine();
          }
          
          JOptionPane.showMessageDialog(null, "UPDATED SUCCESSFULLY!");
    }
      catch (Exception e){
          e.printStackTrace();
      
      
      }
    }
   
    
       public static String [] searchBarangayID(String searchID){
        try (BufferedReader reader = new BufferedReader(new 
        FileReader("Health_Center_Records.txt"))){
            
            String line;
            
            while ((line = reader.readLine()) != null){
                String [] data = line.split("\t\t");
                
                if (data[0].trim().equals(searchID.trim())){
                    return data; //that means found
                }
            
            }
      
        }
        catch (Exception e){
            e.printStackTrace();
        
        }
        
       
       return null;
        
    
    }
       
       
       
       public static void deleteRecord(String barangayID){ // delete record in file
           
           
           ArrayList <String> lines = new ArrayList<>();
           boolean found= false;
           
           try(BufferedReader reader = new BufferedReader(
                   new FileReader("Health_Center_Records.txt"))){
           
               String line;
               
               while ((line = reader.readLine()) != null){ //kuhaon and tibuok line
                   
                   String [] data = line.split("\t\t"); // gina indicate na anf line, i section/ split using \t\t. each section is called the data and are stored in an array = data
                   
                   if (!data[0].trim().equals(barangayID.trim())){
                       lines.add(line);
                        
                   }
                   else {
                       found = true;
                   }
               }
               
               //write the information back to the file
               
               try (BufferedWriter writer = new BufferedWriter(
                       new FileWriter("Health_Center_Records.txt"))){
                       
                   for (String data : lines){
                   writer.write(data);
                   writer.newLine();
                   
                   }
                   
                   if (found == true){
                       JOptionPane.showMessageDialog(null, "Recored deleted");
                   } else {
                       JOptionPane.showMessageDialog(null, "Record Not Found");
                   }
                       
                   
                      
                       } catch (Exception e){
                               e.printStackTrace();
                               }
               
               
               
           
           }catch(Exception e){
           
           }
       
       }
       
       
 
   
}
