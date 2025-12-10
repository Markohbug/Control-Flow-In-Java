//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // simple control flow in java

    // comparison operators
    // ==, !=, >=, <=, <, >

    int x = 1;
int y = 1;
boolean  res = x == y;

if (res == true) {
    IO.println("Java is fun!!");
} else
    IO.println("Python");

if (res != true)
    IO.println("Java is fun and Python is fun!!!");
else
    IO.println("Printing in progress.....");

if (y <= x)
    IO.println("........... Yes.........");
else
    IO.println(".......NO.......");

if (y >= x)
    IO.println("Yes....Yes....");
else
    IO.println("NO.....NO.....");

   // Logical Operators
   // && >>> AND, || >>> OR,

   double temperature = 22;
   boolean isWarm = temperature > 20 && temperature < 30;
   if (isWarm == true)
   IO.println("It's cold outside don't be alone.");
   else
       IO.println("It is Hot, drink enough water");
// Ternary Operator
    int income = 100_000;
    int myIncome = Integer.parseInt(NumberFormat.getCurrencyInstance().format(income));

    String loanEligibility = myIncome > 50_000 ? "Eligible for loan" : "Not Eligible, try again in 2 years";

    // Switch Statement
    String siteAccess = "Admin";

    switch (siteAccess) {
        case "Moderator":
            IO.println("You do not have access!!!");
              break;
        case "Visitor":
            IO.println("https//:freind.com");
            break;
        case "Admin":
            IO.println("Access Granted! Enjoy");
            break;
        default:
            IO.println("CHECK OUR NEW PRODUCTS TODAY");

            
    }

}


