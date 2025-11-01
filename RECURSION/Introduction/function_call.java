package RECURSION.Introduction;

public class function_call {
    public static void main (String[] args){

        // Q. Create a function that prints the first 5 numbers. 
        // Without repeating the function call and multiple lines in a functions 

        // to hum ab jyada functions hi bana sakte hai jisse 1 to 5 numbers hum print kr sake.
        
        /*
            VERY IMPORTANT :
            
            ⭐ JB BHI HUM FUNCTIONS BANATE HAI TOH USKA DATA STACK MEMORY MAI SAVE HOTA HAI !!
            ⭐ JB BHI FUNCTION KA KAAM KHATAM HO JATA HAI TB VO STACK MEMORY SE BAHAR AATA HAI !!!

            🔴 TOH NEECHE WALE EXAMPLE MAI main FUNCTION JO HAI VO number1(1) KO CALL KRKE 1 VALUE ASSIGN KR RHA HAI >
            🔴 USKE BAAD number1 FUNCTION MAI HUMNE number2 KO CALL KIYA HAI JO 2 value PRINT KREGA AUR number3 FUNCTION KO CALL KREGA !!
            🔴 AUR SIMILARLLY SARE FUNTIONS CALL HONGE AUR 1 2 3 4 5 VALUES PRINT KRENGE BUTTTTT!!!!!!!!!!!!!!!!!!!!
                JAISE number5 FUNCTION KI BAARI AATI HAI VO DEKHTA HAI KI USKO KISKO CALL NHI KARNA HAI 
                MATLAB USKA KAAM HO GYA HAI TOH WO JAHA PE CALL HUA THA WAHA PE WAPAS JAAKE APNA CODE KA FLOW CHOOD DEGA 
                MATALB number4 KE PASS FIR number4 BHI DEKHEGA KI USKA BHI KAAM HO GYA HAI UKO KAAM KISNE DIYA THA 
                number3 FUNCTION NE TOH YE JAHA PE CALL HUA THA WAHA PE JAAKE APNA FLOW CHHOD DEGA AUR STACK MEMORY SE BAHAR AAJAEGA !!!
                
              ✅  SIMILARLY , SAARE FUNCTIONS JO HAI VO STACK MEMORY SE BAHAR AAJAENGE .
         */
        number1(1);
        
    }
    // ISKI BODY SAME HAI KAAM BHI EK HI HAI BS NAAM ALAG HAI 
    static void number1 (int n){
        System.out.println(n);
        number2(2);
    }
    // ISKI BODY SAME HAI KAAM BHI EK HI HAI BS NAAM ALAG HAI 
    static void number2 (int n){
        System.out.println(n);
        number3(3);
    }
    // ISKI BODY SAME HAI KAAM BHI EK HI HAI BS NAAM ALAG HAI 
    static void number3 (int n){
        System.out.println(n);
        number4(4);
    }
    // ISKI BODY SAME HAI KAAM BHI EK HI HAI BS NAAM ALAG HAI 
    static void number4 (int n){
        System.out.println(n);
        number5(5);
    }
    // YAHA PE THODASA CHANGE HAI (SPECIAL CASE)

    static void number5 (int n){
        System.out.println(n);

        // ⭐ AGAR SABKA KAAM SAME HI HAI TOH ALAG ALAG FUNCTIONS KYU BANANA HAI 
        // FUNCTION KO USSKI KE ANDAR CALL KRTE HAI 
        // USKO HI RECURSION KEHTE HAI ....

        // 👉 INSTED ALL ABOVE DO THIS : 👇

       /*
        static void number (int n){
            System.out.println(n);
            number( n + 1 );
    
        */
    

    }

}
