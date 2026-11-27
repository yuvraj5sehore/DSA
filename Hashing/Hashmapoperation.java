//Hashmap is a data structure which is used to store the data in key value pair


import java.util.HashMap;
class Main {
    public static void main(String[] args) {
         HashMap<String,Integer>hm = new HashMap<>();


        //insert O(1) to insert the key and value in hashmap
        hm.put("india",100);
        hm.put("chine",150);
        hm.put("US",50);


        System.out.println(hm);

        //get operation O(1) to get the value of key
        int population = hm.get("india");
        System.out.println(population);
        
        System.out.println(hm.get("indonesia")); //null


        //containskey O(1) to check the key is present or not
        System.out.println(hm.containsKey("india")); // true
        System.out.println(hm.containsKey("indonesia"));  //false

        //Remove  O(1)
        System.out.println(hm.remove("india"));
        System.out.println(hm);
        
        //size() to check the size of hashmap O(1)
        System.out.println(hm.size());

        // Is Empty To check the hashmap is empty or not O(1)
        hm.clear();  // clear funcition
        System.out.println(hm.isEmpty());
    }
}