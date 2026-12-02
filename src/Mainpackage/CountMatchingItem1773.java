package Mainpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountMatchingItem1773 {
    public static int countMatch(List<List<String>> items, String ruleKey, String ruleValue){
       int count = 0;
        for(int i=0;i<items.size();i++){
           List<String> item = items.get(i);
           String type = item.get(0);
           String color = item.get(1);
           String name = item.get(2);

           String field;
           if(ruleKey.equals("type")){
               field = type;
           }
           else if(ruleKey.equals("color")){
               field = color;
           }
           else {
               field=name;
           }

           if(field.equals(ruleValue)){
               count++;
           }
       }
        return count;
    }
    public static void main(String[] args) {
         List<List<String>> items = new ArrayList<>();
         items.add(Arrays.asList("phone","blue","pixel"));
         items.add(Arrays.asList("computer","silver","lenova"));
         items.add(Arrays.asList("phone","gold","iphone"));

        System.out.println(countMatch(items,"color","silver"));
        System.out.println(countMatch(items,"type","phone"));

    }
}


