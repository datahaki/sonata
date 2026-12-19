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
    joint.stream() //
        .filter(relation -> !relation.link.equals(Link.NADA)) //
        .forEach(relation -> {
          int index = Math.floorMod(relation.pitchPost(), 12);
          tensor.set(RealScalar.ONE, index);
        });
    return tensor;
  }

  public static Tensor chromaLH(Joint joint) {
    Tensor tensor = Array.zeros(12 + 12);
    joint.stream() //
        .filter(relation -> !relation.link.equals(Link.NADA)) //
        .forEach(relation -> {
          int index = Math.floorMod(relation.pitchPost(), 12);
          tensor.set(RealScalar.ONE, 2 * index + (SET.contains(relation.link) ? 1 : 0));
        });
    return tensor;
  }
}
