// code by jph
package ch.alpine.sonata;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Test;

import sys.mat.Ratio;

class DivisionsTest {
  @RepeatedTest(9)
  void testAll(RepetitionInfo repetitionInfo) {
    int c1 = repetitionInfo.getCurrentRepetition();
    IO.println(Divisions.all(c1));
  }

  @Test
  void testCases() {
    Divisions.forMeter(4 * 2 * 3, 12 * 2 * 3, new Ratio(6, 8)).forEach(System.out::println);
    IO.println("---");
    // ---
    Divisions.forMeter(4, 16 + 8, new Ratio(3, 2)).forEach(System.out::println);
    Divisions.forMeter(4, 16 + 8, new Ratio(6, 4)).forEach(System.out::println);
    IO.println("---");
    // ---
    Divisions.forMeter(8, 32, new Ratio(1, 1)).forEach(System.out::println);
    Divisions.forMeter(8, 32, new Ratio(2, 2)).forEach(System.out::println);
    Divisions.forMeter(8, 32, new Ratio(4, 4)).forEach(System.out::println);
    IO.println("---");
    {
      IO.println("out 1");
      Divisions.forMeter(6, 48, new Ratio(8, 4)).forEach(System.out::println);
      IO.println("out 2");
      IO.println(Divisions.best(6, 48, "8/4"));
      IO.println(Divisions.best(8, 64, "8/4"));
      Meter myMeter = Meter.of(new Ratio(8, 4), 8, 64); // in order to standardize input
      IO.println(myMeter);
      Divisions.all(64).forEach(System.out::println);
      Divisions.all(64).stream() //
          .map(myD -> Meter.of(8, myD)) //
          .forEach(System.out::println);
    }
    {
      // Division myDivision = Division.fromFactorList(Arrays.asList(new Integer[] {}));
      // IO.println("here " + myDivision.myList);
      IO.println("--- THIS IS IT");
      for (Division myDivision : Divisions.all(12))
        IO.println(myDivision.getFactorList() + " " + Meter.of(8, myDivision));
      // ---
      IO.println("---");
      for (Division myDivision : Divisions.all(12))
        IO.println(myDivision.getFactorList() + " " + Meter.of(4, myDivision));
      IO.println("---");
      for (Division myDivision : Divisions.all(48))
        IO.println(myDivision.getFactorList() + " " + Meter.of(12, myDivision));
      for (Division myDivision : Divisions.all(9))
        IO.println(myDivision.getFactorList() + " " + Meter.of(2, myDivision));
      IO.println("---");
      for (Division myDivision : Divisions.all(32)) {
        IO.println(Meter.of(8, myDivision).toString());
      }
      // IO.println(myDivision.meterString(6));
    }
  }
}
