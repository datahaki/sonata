// code by jph
package ch.alpine.sonata.enc;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import ch.alpine.bridge.col.HuePalette;
import ch.alpine.tensor.col.ColorDataLists;
import ch.alpine.tensor.ext.PathName;

public enum Encodings {
  INSTANCE;

  /** luma */
  public static final HuePalette LUMA = HuePalette.of(ColorDataLists._250.cyclic());
  // ---
  private final Map<String, Encoding> map = new HashMap<>();

  Encodings() {
    for (Encoding encoding : Encoding.values())
      encoding.extensions().stream().forEach(extension -> map.put(extension, encoding));
  }

  private static String getMarker(Path file) {
    return PathName.of(file).extension().toLowerCase();
  }

  public Optional<Encoding> getEncoding(Path file) {
    return Optional.ofNullable(map.get(getMarker(file)));
  }
}
