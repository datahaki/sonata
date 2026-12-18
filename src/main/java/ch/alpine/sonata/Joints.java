// code by jph
package ch.alpine.sonata;

import java.util.Set;

import ch.alpine.tensor.RealScalar;
import ch.alpine.tensor.Tensor;
import ch.alpine.tensor.alg.Array;

public enum Joints {
  ;
  private static final Set<Link> SET = Set.of(Link.LIVE, Link.JUMP);

  public static Tensor chroma(Joint joint) {
    Tensor tensor = Array.zeros(12);
    joint.stream().filter(r -> !r.link.equals(Link.NADA)).forEach(r -> {
      int index = Math.floorMod(r.pitchPost(), 12);
      tensor.set(RealScalar.ONE, index);
    });
    return tensor;
  }

  public static Tensor oneHotLH(Joint joint) {
    Tensor tensor = Array.zeros(12 + 12);
    joint.stream().filter(r -> !r.link.equals(Link.NADA)).forEach(r -> {
      int index = Math.floorMod(r.pitchPost(), 12);
      tensor.set(RealScalar.ONE, index + index + (SET.contains(r.link) ? 0 : 1));
    });
    return tensor;
  }
}
