// code by jph
package ch.alpine.sonata;

enum DynamicDemo {
  ;
  static void main() {
    for (Dynamic d : Dynamic.values())
      IO.println(d + "\t" + d.velocity);
  }
}
