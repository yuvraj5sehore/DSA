// Online Java Compiler (Editor)
// Write and run Java online using this editor.


import java.util.HashMap;
class Main {
    public static void main(String[] args) {
         HashMap<String,Integer>hm = new HashMap<>();


        //insert O(1)
        hm.put("india",100);
        hm.put("chine",150);
        hm.put("US",50);


        System.out.println(hm);

        //get operation O(1)
        int population = hm.get("india");
        System.out.println(population);
        
        System.out.println(hm.get("indonesia")); //null


        //containskey O(1)
        System.out.println(hm.containsKey("india")); // true
        System.out.println(hm.containsKey("indonesia"));  //false

        //Remove  O(1)
        System.out.println(hm.remove("india"));
        System.out.println(hm);
        
        //size()
        System.out.println(hm.size());

        // Is Empty
        hm.clear();  // clear funcition
        System.out.println(hm.isEmpty());
    }
}