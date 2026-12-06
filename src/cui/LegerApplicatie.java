package cui;

import domein.Barbaar;
import domein.Boogschutter;
import domein.Gebouw;
import domein.Goblin;
import domein.Leger;
import domein.SuperBarbaar;

public class LegerApplicatie
{
    public static void main()
    {
        new LegerApplicatie().speelAanval();
    }

    private void speelAanval()
    {
        Leger leger = new Leger();
        leger.voegTroepToe(new Barbaar(2));
        leger.voegTroepToe(new Boogschutter(3, 1));
        leger.voegTroepToe(new Goblin(2));
        leger.voegTroepToe(new SuperBarbaar(1));

        IO.println(String.format("Het leger telt %d troepen.%n", leger.geefAantalTroepen()));

        IO.println("Strijdkreten:");
        IO.print(leger.geefStrijdkreten());
        IO.println();

        Gebouw goudmijn = new Gebouw("Goudmijn", 150, true);
        IO.println(String.format("Aanval op %s", goudmijn));
        for (String regel : leger.valAan(goudmijn, 3))
            IO.println(regel);
        IO.println();

        Gebouw kanon = new Gebouw("Kanon", 200, false);
        IO.println(String.format("Aanval op %s", kanon));
        for (String regel : leger.valAan(kanon, 2))
            IO.println(regel);
    }
}
