package Conditional_Statements;

public class ex4_nestedIf
{
    public static void main(String[] args) {

        int amount=3900;

        //300>=500
        if(amount>=500)             //outer if
        {
            System.out.println("no delivery charges applied");

            if (amount>3000)      //nested or inner if
            {
                System.out.println("Additional Rs 400 discount");
            }
            else
            {
                System.out.println("No additional discount");
            }
        }
        else
        {
            System.out.println("Rs 99 delivery charges applied");
        }
    }
}
