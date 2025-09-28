public class SeasonTest {
    Month months;

    public SeasonTest(Month months) {
        this.months = months;
    }

    public void tellmeSeason() {
       switch (months){
           case Month.December:
           case Month.January:
           case Month.February:
               System.out.println("Season is Winter.");
               break;
           case Month.March:
           case Month.May:
           case Month.April:
               System.out.println("Season is Spring");
               break;
           case Month.June:
           case Month.July:
           case Month.August:
               System.out.println("Season is Summer");
               break;
           case Month.September:
           case Month.October:
           case Month.November:
               System.out.println("Season is Fall/Autumn");
               break;


       }

    }
}
