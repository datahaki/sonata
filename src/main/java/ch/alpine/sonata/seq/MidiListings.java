// code by jph
package ch.alpine.sonata.seq;

import java.nio.file.Path;

import ch.alpine.bridge.midi.MidiListing;
import ch.alpine.tensor.ext.PathName;

public enum MidiListings {
  ;
  /** @param path
   * @throws Exception when file is not valid MIDI format */
  public static Path defaultExport(Path path) throws Exception {
    Path myListFile = PathName.of(path).withExtension("listing.txt");
    MidiListing.of(path).exportTo(myListFile);
    return myListFile;
  }

  /** @param file
   * @throws Exception when file is not valid MIDI format */
  public static Path defaultExportHtml(Path file) throws Exception {
    Path myListFile = PathName.of(file).withExtension("listing.html");
    MidiListing.of(file).exportToHtml(myListFile);
    return myListFile;
  }
}
