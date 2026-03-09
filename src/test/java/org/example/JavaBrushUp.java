package org.example;

public class JavaBrushUp {

    public static void main(String[] args) {

        char letter = 'r';
        String name = "Danny";
        int age = 28;
        double weight = 90.35;
        boolean married = false;

//        System.out.println("Hello my name is "+name +", My weight is "+weight +", my age is ,"+age +" and Im not married");
//        System.out.printf("Hello my name is %s, My weight is %.2f, my age is %d and I'm married this is %b ",name, weight,age,married);

        int [] arr = {1,2,3,4,5,6,7,20,7,20};
//        System.out.println(arr[2]);

        for(int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
        }

        for(int n : arr) {
            if(n%2==0) {
                System.out.println(n);
            }
        }

    }


}
