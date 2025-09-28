
public class Main {
    public static void main(String[] args) {
        SeasonTest winter= new SeasonTest(Month.February);
        winter.tellmeSeason();
        SeasonTest summer=new SeasonTest(Month.August);
        summer.tellmeSeason();
        SeasonTest spring = new SeasonTest(Month.March);
        spring.tellmeSeason();
        SeasonTest autumn= new SeasonTest(Month.November);
        autumn.tellmeSeason();

    }
}