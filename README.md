# H7 Extra oefening: Clash of Clans-troepen

Dec 6, 2026 · @Hanne

## Inleiding

Je bouwt een leger van troepen uit Clash of Clans die een gebouw aanvallen. Elke troep valt op zijn eigen manier aan, maar het leger behandelt ze allemaal als een `Troep`. Je werkt enkel in de domeinlaag; een testapplicatie in de package `cui` krijg je.

Na deze oefening kan je:

- een subklasse maken met `extends` en de constructor van de superklasse aanroepen met `super(...)`
- een methode overriden (specialisatie) en een nieuwe methode toevoegen (uitbreiding)
- met `super.methode()` de versie uit de superklasse hergebruiken
- werken met twee niveaus van overerving
- een lijst van superklasse-referenties polymorf doorlopen
- met `instanceof` veilig naar een subtype casten

## Opdrachten

Werk de klassen uit in de package `domein`, in deze volgorde. De klasse `Gebouw` is al gegeven: `ontvangSchade` trekt de schade af van de levenspunten (nooit onder 0) en `isGrondstofgebouw` geeft aan of het gebouw grondstoffen bevat, zoals een goudmijn.

### DCD diagram

![dcd.png](dcd.png)

### Stap 1: Troep

- Attribuut `niveau` (int): een troep heeft een niveau van 1 tot en met 10. Controleer dit in een `public final` setter en gooi anders een `IllegalArgumentException`.
- Constructor met het niveau als parameter.
- `berekenSchade(Gebouw doel)`: een gewone troep doet `5 × niveau` schade.
- `valAan(Gebouw doel)`: berekent de schade, geeft ze door aan het doel met `ontvangSchade` en geeft een verslag terug, bijvoorbeeld `Troep (niveau 3) valt Kanon aan: 15 schade`.
- `toString()`: `Troep (niveau 3)`. Gebruik `getClass().getSimpleName()`, zodat een subklasse automatisch haar eigen naam toont.

### Stap 2: Barbaar

- Constructor: roept de constructor van Troep aan.
- Specialisatie: een barbaar doet `10 × niveau` schade.
- Uitbreiding: `strijdkreet()` geeft `Barbaar (niveau 2) roept: Waaaagh!` terug.

### Stap 3: SuperBarbaar

- Erft van **Barbaar**, niet rechtstreeks van Troep.
- Specialisatie: een superbarbaar doet dubbel zoveel schade als een gewone barbaar van hetzelfde niveau. Gebruik `super.berekenSchade(doel)`: als de schade van een barbaar later verandert, past de superbarbaar zich vanzelf aan.

### Stap 4: Boogschutter

- Extra attribuut `aantalPijlen` (int, niet negatief), met een getter. Er is geen setter: controleer de waarde met een private controlemethode in de constructor.
- Constructor met niveau en aantal pijlen.
- Specialisatie: een boogschutter doet `7 × niveau` schade.
- Specialisatie van `valAan`: zonder pijlen geeft de boogschutter `Boogschutter (niveau 3) heeft geen pijlen meer` terug en doet hij geen schade. Anders verbruikt hij één pijl en valt hij aan zoals elke troep. Hergebruik daarvoor `super.valAan(doel)`.

### Stap 5: Goblin

- Specialisatie: een goblin doet `6 × niveau` schade, maar dubbel zoveel op een grondstofgebouw.
- Merk op: je schrijft hier geen eigen `valAan`. Toch gebruikt de `valAan` uit Troep de juiste schade. Waarom?

### Stap 6: Leger

- Een leger houdt één lijst van troepen bij (`List<Troep>`), aangemaakt in de constructor.
- `voegTroepToe(Troep troep)`: voegt de troep toe als ze niet `null` is.
- `geefAantalTroepen()`: het aantal troepen in het leger.
- `valAan(Gebouw doel, int aantalRondes)`: in elke ronde valt elke troep het doel één keer aan. Zodra het doel vernietigd is, valt er niemand meer aan. Geef een lijst van regels terug: `Ronde 1`, de verslagen van de troepen, en op het einde `Goudmijn is vernietigd!` of `Kanon staat nog overeind: Kanon (96 levenspunten)`.
- `geefStrijdkreten()`: de strijdkreten van alle barbaren in het leger, elk op een eigen regel. Gebruik `instanceof`. Komt de superbarbaar ook in de lijst?

### Testapplicatie

De klasse `LegerApplicatie` in de package `cui` krijg je in het startproject:

```java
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
```

Verwachte uitvoer:

```text
Het leger telt 4 troepen.

Strijdkreten:
Barbaar (niveau 2) roept: Waaaagh!
SuperBarbaar (niveau 1) roept: Waaaagh!

Aanval op Goudmijn (150 levenspunten)
Ronde 1
Barbaar (niveau 2) valt Goudmijn aan: 20 schade
Boogschutter (niveau 3) valt Goudmijn aan: 21 schade
Goblin (niveau 2) valt Goudmijn aan: 24 schade
SuperBarbaar (niveau 1) valt Goudmijn aan: 20 schade
Ronde 2
Barbaar (niveau 2) valt Goudmijn aan: 20 schade
Boogschutter (niveau 3) heeft geen pijlen meer
Goblin (niveau 2) valt Goudmijn aan: 24 schade
SuperBarbaar (niveau 1) valt Goudmijn aan: 20 schade
Ronde 3
Barbaar (niveau 2) valt Goudmijn aan: 20 schade
Goudmijn is vernietigd!

Aanval op Kanon (200 levenspunten)
Ronde 1
Barbaar (niveau 2) valt Kanon aan: 20 schade
Boogschutter (niveau 3) heeft geen pijlen meer
Goblin (niveau 2) valt Kanon aan: 12 schade
SuperBarbaar (niveau 1) valt Kanon aan: 20 schade
Ronde 2
Barbaar (niveau 2) valt Kanon aan: 20 schade
Boogschutter (niveau 3) heeft geen pijlen meer
Goblin (niveau 2) valt Kanon aan: 12 schade
SuperBarbaar (niveau 1) valt Kanon aan: 20 schade
Kanon staat nog overeind: Kanon (96 levenspunten)
```

## Voorspelvragen

Beantwoord eerst op papier, controleer daarna in IntelliJ. Ga telkens uit van `Gebouw goudmijn = new Gebouw("Goudmijn", 150, true);` en `Gebouw kanon = new Gebouw("Kanon", 200, false);`. Zeg bij elke vraag wat er geprint wordt, of dat er een compilatiefout of een fout tijdens het uitvoeren is.

1. `Troep t = new SuperBarbaar(3);` en dan `IO.println(t.berekenSchade(kanon));`
2. `Troep t = new SuperBarbaar(3);` en dan `IO.println(t);`
3. `Troep t = new Barbaar(1);` en dan `IO.println(t.strijdkreet());`
4. `Troep t = new Goblin(1);` en dan `Barbaar b = (Barbaar) t;`
5. `Troep t = new Boogschutter(1, 0);` en dan `IO.println(t.valAan(goudmijn));`
6. `Troep t = new Goblin(3);` en dan `IO.println(t.berekenSchade(goudmijn));`
7. Waarom moet de klasse Goblin geen eigen `valAan` hebben om op een goudmijn dubbele schade te doen? (stap 5)
8. Je voegt een nieuwe troep `Reus` toe die `4 × niveau` schade doet. Wat moet er veranderen aan de klasse `Leger`?

