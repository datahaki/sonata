// code by jph
package ch.alpine.sonata.enc;

import java.nio.file.Path;

import ch.alpine.sonata.enc.ly.LilypondParam;
import ch.alpine.sonata.scr.Score;
import ch.alpine.tensor.ext.PathName;

public enum ScoreIO {
  ;
  public static Score read(Encoding encoding, Path path) {
    try {
      return encoding.getScore(path);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  public static Score read(Path path) {
    return read(Encodings.INSTANCE.getEncoding(path).orElseThrow(), path);
  }

  // ---
  /** @param path extension determines {@link Encoding}
   * @param score
   * @param exportOptions */
  public static Path write(Path path, Score score, LilypondParam exportOptions) {
    return write(Encodings.INSTANCE.getEncoding(path).orElseThrow(), path.getParent(), PathName.of(path).title(), score, exportOptions);
  }

  public static Path write(Path path, Score score) {
    return write(Encodings.INSTANCE.getEncoding(path).orElseThrow(), path.getParent(), PathName.of(path).title(), score, null);
  }

  public static Path write(Encoding encoding, Path directory, String title, Score score, Object object) {
    return encoding.putScore(directory, title, score, object);
  }
}
