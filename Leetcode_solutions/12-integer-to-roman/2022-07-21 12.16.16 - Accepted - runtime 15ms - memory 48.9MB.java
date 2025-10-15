class Solution {
    public String intToRoman(int num) {
        
        
        LinkedHashMap<String, Integer> mp = new LinkedHashMap<String, Integer>();
       
        mp.put("M", 1000);
        mp.put("CM",900);
        mp.put("D", 500);
        mp.put("CD", 400);
        mp.put("C", 100);
        mp.put("XC",90);
        mp.put("L", 50);
        mp.put("XL", 40);
        mp.put("X", 10);
        mp.put("IX",9);
        mp.put("V", 5);
        mp.put("IV",4);
        mp.put("I", 1);
        StringBuilder s = new StringBuilder();
        
        for(Map.Entry<String, Integer> i : mp.entrySet()){
            while(num>=i.getValue()){
                num=num-i.getValue();
                s.append(i.getKey());
            }
        }
        return s.toString();
    }
}