package domein;

public class Gebouw
{
    private final String naam;
    private int levenspunten;
    private final boolean grondstofgebouw;

    public Gebouw(String naam, int levenspunten, boolean grondstofgebouw)
    {
        controleerNaam(naam);
        controleerLevenspunten(levenspunten);
        this.naam = naam;
        this.levenspunten = levenspunten;
        this.grondstofgebouw = grondstofgebouw;
    }

    private void controleerNaam(String naam)
    {
        if (naam == null || naam.isBlank())
            throw new IllegalArgumentException("Naam moet ingevuld zijn");
    }

    private void controleerLevenspunten(int levenspunten)
    {
        if (levenspunten <= 0)
            throw new IllegalArgumentException("Levenspunten moeten strikt positief zijn");
    }

    public String getNaam() { return naam; }
    public int getLevenspunten() { return levenspunten; }
    public boolean isGrondstofgebouw() { return grondstofgebouw; }

    public void ontvangSchade(int schade)
    {
        levenspunten = Math.max(0, levenspunten - schade);
    }

    public boolean isVernietigd()
    {
        return levenspunten == 0;
    }

    @Override
    public String toString()
    {
        return String.format("%s (%d levenspunten)", naam, levenspunten);
    }
}
