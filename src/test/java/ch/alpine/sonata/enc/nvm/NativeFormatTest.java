// code by jph
package ch.alpine.sonata.enc.nvm;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Path;
import java.util.NavigableMap;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import ch.alpine.bridge.math.SI;
import ch.alpine.bridge.midi.MidiInstrument;
import ch.alpine.sonata.Torrent;
import ch.alpine.sonata.enc.ScoreIO;
import ch.alpine.sonata.scr.Score;
import ch.alpine.tensor.Unprotect;
import ch.alpine.tensor.chq.ExactScalarQ;
import ch.alpine.tensor.ext.Serialization;

class NativeFormatTest {
  @TempDir
  Path tempDir;

  @Test
  void testNvm() {
    Path file = Unprotect.resourcePath("io/nvm/bwv0528_2.nvm");
    Score score = ScoreIO.read(file);
    assertEquals(score.voices(), 3);
    Serialization.copy(score);
    NavigableMap<Integer, Torrent> navigableMap = score.voices.get(0).navigableMap;
    assertEquals(navigableMap.keySet(), Set.of(0, 50, 362, 482, 654));
  }

  @Test
  void testInstr() {
    Score score = ScoreIO.read(Unprotect.resourcePath("io/nvm/bwv0528_2.nvm"));
    ExactScalarQ.require(score.bpm);
    assertEquals(score.bpm, SI.PER_MINUTE.equipWithUnit(99));
    assertEquals(score.voices.get(0).midiInstrument, MidiInstrument.GRAND_PIANO);
    score.voices.get(0).midiInstrument = MidiInstrument.VIOLIN;
    score.voices.get(1).midiInstrument = MidiInstrument.TRUMPET;
    score.voices.get(2).midiInstrument = MidiInstrument.NYLON_GUITAR;
    Path file = tempDir.resolve("test.nvm");
    score.bpm = SI.PER_MINUTE.equipWithUnit(117);
    ScoreIO.write(file, score);
    Score score2 = ScoreIO.read(file);
    assertEquals(score2.voices.get(0).midiInstrument, MidiInstrument.VIOLIN);
    assertEquals(score2.voices.get(1).midiInstrument, MidiInstrument.TRUMPET);
    assertEquals(score2.voices.get(2).midiInstrument, MidiInstrument.NYLON_GUITAR);
    ExactScalarQ.require(score2.bpm);
    assertEquals(score2.bpm, SI.PER_MINUTE.equipWithUnit(117));
  }
}
