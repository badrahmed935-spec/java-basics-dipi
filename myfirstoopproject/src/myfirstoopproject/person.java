/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myfirstoopproject;

/**
 *
 * @author USER
 */
public class person {
    String name;
    Double age ;
    String address;
    String nationality;
    public person(){
    
}
    public person(String n,Double a,String ad,String na ){
        name=n;
        age=a;
        address=ad;
        nationality=na;
        
    }
    public void setName(String n){
        name=n;
    }
        public void setAge(Double a){
            age=a;
        }
            public void setAddress(String ad){
                address=ad;
            }
                    public void setNationality(String na){
               nationality =na;
            }
                    public String getName(){
                        return name;
                    }
                          public Double getAge(){
                        return age ;
                    }
                                public String getAddress(){
                        return address;
                    }
                                      public String getNationality(){
                        return nationality;
                    }
                                      

}
