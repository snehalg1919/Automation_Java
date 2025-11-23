package Conditional_Statements;

public class ex3_Else_if
{
    public static void main(String[] args) {

        int marks=63;

        if (marks>=65)
        {
            System.out.println("Distinction");
        }
        else if (marks>=60 & marks<65)
        {
            System.out.println("1st class");
        }
        else if (marks>=50 & marks<60)
        {
            System.out.println("2nd class");
        }
        else if (marks>=35 & marks<50)
        {
            System.out.println("Pass");
        }
        else if (marks<35)
        {
            System.out.println("fail");
        }

    }
}
