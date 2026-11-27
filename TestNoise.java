import java.util.Random;

class TestNoise {
  static int size = 16;
  static Random rnd;
  static double factor = 7;
  static double offset = 4096;
  static double[][] chunk1;
  static double[][] chunk2;
  static double[][] chunk3;
  static double[][] chunk4;

  static void genNoise() {
    chunk1 = new double[size][size];
    chunk2 = new double[size][size];
    chunk3 = new double[size][size];
    chunk4 = new double[size][size];
    for (int i = 0; i < size; i++) {
      for (int j = 0; j < size; j++) {
        chunk1[i][j] = Noise.noise((i + offset) / factor, (j + offset) / factor);
        chunk2[i][j] = Noise.noise((i + offset + size) / factor, (j + offset) / factor);
        chunk3[i][j] = Noise.noise((i + offset) / factor, (j + offset + size) / factor);
        chunk4[i][j] = Noise.noise((i + offset + size) / factor, (j + offset + size) / factor);
      }
    }
  }

  static void rndOff() {
    rnd = new Random();
    offset = (rnd.nextDouble() * 16384);
    if (offset > 4096) {
      offset -= (rnd.nextDouble() * 2048);
    }
    offset -= offset % size;
  }
  
  static void printNoise() {
    System.out.println(factor);
    System.out.println(offset);
    for (int j = 0; j < size; j++) {
      for (int i = 0; i < size; i++) {// b0 w1 R2 G3 Y4 B5 P6 C7 g8
        System.out.print(Debug.clr(1, clrSet(chunk1[i][j]), "█"));
      }
      System.out.print(" ");
      for (int i = 0; i < size; i++) {// b0 w1 R2 G3 Y4 B5 P6 C7 g8
        System.out.print(Debug.clr(1, clrSet(chunk2[i][j]), "█"));
      }
      System.out.println();
    }
    System.out.println();
    for (int j = 0; j < size; j++) {
      for (int i = 0; i < size; i++) {// b0 w1 R2 G3 Y4 B5 P6 C7 g8
        System.out.print(Debug.clr(1, clrSet(chunk3[i][j]), "█"));
      }
      System.out.print(" ");
      for (int i = 0; i < size; i++) {// b0 w1 R2 G3 Y4 B5 P6 C7 g8
        System.out.print(Debug.clr(1, clrSet(chunk4[i][j]), "█"));
      }
      System.out.println();
    }
  }

  static int clrSet(double value) {
    if            (-.6 > value && value >= -1) {
      return 8;
    } else if (-.4 > value && value >= -.6) {
      return 4;
    } else if (.6 > value && value >= -.4) {
      return 3;
    } else if (1 > value && value >= .6) {
      return 7;
    } else { return 2; }
  }
}