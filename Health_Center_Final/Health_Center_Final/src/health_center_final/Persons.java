
package health_center_final;


public class Persons {
    private String barangayID, mobile, lastName, firstName, sex, address, 
            complaint, medicalHistory, referal, service, madicine_supplyGiven;
    
    private int age, pulseRate, respirationRate, bloodPressure;
    
    private double weight, height, bodyTemp;
    
//    public Persons(String barangayID,String mobile, String lastName, String firstName, String sex, String address, String complaint,String medicalHistory, String referal, String service, String medicine_supplyGiven, int age, int pulseRate, int respirationRate, int bloodPressure
//    ,double weight, double height, double bodyTemp){
//        
//        this.barangayID = barangayID;
//        this.lastName = lastName;
//        this.firstName = firstName;
//        this.sex = sex;
//        this.address = address;
//        this.complaint = complaint;
//        this.medicalHistory = medicalHistory;
//        this.referal = referal;
//        this.service = service;
//        this.madicine_supplyGiven = medicine_supplyGiven;
//        this.age = age;
//        this.pulseRate = pulseRate;
//        this.respirationRate = respirationRate;
//        this.bloodPressure = bloodPressure;
//        this.weight = weight;
//        this.height = height;
//        this.bodyTemp = bodyTemp;
//        
//    }
    
  //setters
    public void setBarangayID (String BarangayID){
        this.barangayID = BarangayID; 
}
    public void setmobile (String mobile){
        this.mobile = mobile; 
}
    public void setlastname (String lastname){
        this.lastName = lastname; 
}
    public void setfirstname (String firstname){
        this.firstName = firstname; 
}
    public void setsex (String sex){
        this.sex = sex; 
}
    public void setaddress (String address){
        this.address = address; 
}
    public void setcomplaint (String complaint){
        this.complaint = complaint; 
}
    public void setmedicalHistory (String medicalHistory){
        this.medicalHistory = medicalHistory; 
}
    public void setreferal(String referal){
        this.referal = referal;
}
    public void setservice(String service){
        this.service = service;
    }
    
    public void setmadicine_supplyGiven (String madicine_supplyGiven){
        this.madicine_supplyGiven = madicine_supplyGiven;
    }
    
    
    public void setage (int age){
        this.age = age; 
    }
    public void setpulseRate (int pulseRate){
        this.pulseRate = pulseRate; 
    }
    public void setrespirationRate (int respirationRate){
        this.respirationRate = respirationRate; 
    }
    public void setbloodPressure (int bloodPressure){
        this.bloodPressure = bloodPressure; 
    }
    
 
 
    public void setweight (double weight){
        this.weight = weight; 
    }
    public void setheight (double height){
        this.height = height; 
    }
    public void setbodyTemp (double bodyTemp){
        this.bodyTemp = bodyTemp; 
    }
    
  //getters
  public String getBarangayID (){
        return barangayID; 
}
 public String getmobile (){
        return mobile; 
}
 public String getlastname (){
        return lastName; 
}
 public String getfirstname (){
        return firstName; 
}
 public String getsex (){
        return sex; 
}
 public String getaddress (){
        return address; 
}
 public String getcomplaint (){
        return complaint; 
}
 public String getmedicalHistory (){
        return medicalHistory; 
} 
 public String getreferal (){
        return referal;
 }
 public String getservice(){
        return service;
 }
 
 public String getmadicine_supplyGiven(){
        return madicine_supplyGiven;
 }
 
 
 
  public int getage (){
        return age; 
}
 public int getpulseRate (){
        return pulseRate; 
}
 public int getrespirationRate (){
        return respirationRate; 
}
 public int getbloodPressure (){
        return bloodPressure; 
}
 
 
 
 public double getweight (){
        return weight; 
}
 public double getheight (){
        return height; 
}
 public double getbodyTemp (){
        return bodyTemp; 
}
 
 
 

}
