import java.util.Random;

class TestNoise {
  static char currState = 'n';
  static char[] states = { 'n', 'c', 't', 'h'};

  static int size = 16;
  static Random rnd;
  static int octaves = 5;
  static double factor = 7;
  static double offset = 4096;

  static double tFactor = 48;
  static double hFactor = 32;
  static double[][] tempaMap;
  static double[][] humidMap;

  static double[][] chunk1;
  static double[][] chunk2;
  static double[][] chunk3;
  static double[][] chunk4;

  static void genNoise() {
    tempaMap = new double[size * 2][size * 2];
    humidMap = new double[size * 2][size * 2];
    chunk1 = new double[size][size];
    chunk2 = new double[size][size];
    chunk3 = new double[size][size];
    chunk4 = new double[size][size];
    if (currState != 'n') {
      for (int i = 0; i < (2 * size); i++) {
        for (int j = 0; j < (2 * size); j++) {
          tempaMap[i][j] = Noise.noiseOctaves(i + offset, j + offset, tFactor, octaves);
          humidMap[i][j] = Noise.noiseOctaves(i + (offset * 3), j + (offset * 3), hFactor, octaves);
        }
      }
    } else {
      for (int i = 0; i < size; i++) {
        for (int j = 0; j < size; j++) {
          chunk1[i][j] = Noise.noiseOctaves(i + offset, j + offset, factor, octaves);
          chunk2[i][j] = Noise.noiseOctaves(i + offset + size, j + offset, factor, octaves);
          chunk3[i][j] = Noise.noiseOctaves(i + offset, j + offset + size, factor, octaves);
          chunk4[i][j] = Noise.noiseOctaves(i + offset + size, j + offset + size, factor, octaves);
        }
      }
    }
  }

  static void rndOff() {
    rnd = new Random();
    offset = (rnd.nextDouble() * 16384);
    if (offset > 4096) {
      offset -= (rnd.nextDouble() * 2048);
    }
  }
  
  static void printNoise() {
    switch(currState) {
      case 'n':
        System.out.println(factor);
        System.out.println(offset);
        for (int j = 0; j < size; j++) {
          for (int i = 0; i < size; i++) {
            System.out.print(Debug.clr(1, clrSet(chunk1[i][j]), "█"));
          }
          System.out.print(" ");
          for (int i = 0; i < size; i++) {
            System.out.print(Debug.clr(1, clrSet(chunk2[i][j]), "█"));
          }
          System.out.println();
        }
        System.out.println();
        for (int j = 0; j < size; j++) {
          for (int i = 0; i < size; i++) {
            System.out.print(Debug.clr(1, clrSet(chunk3[i][j]), "█"));
          }
          System.out.print(" ");
          for (int i = 0; i < size; i++) {
            System.out.print(Debug.clr(1, clrSet(chunk4[i][j]), "█"));
          }
          System.out.println();
        }
        break;
      case 'c':
        System.out.println(tFactor);
        System.out.println(hFactor);
        System.out.println(offset);
        for (int j = 0; j < (2 * size); j++) {
          for (int i = 0; i < (2 * size); i++) {
            System.out.print(Debug.clr(1, climaSet(tempaMap[i][j], humidMap[i][j]), "█"));
          }
          System.out.println();
        }
        break;
      case 't':
        System.out.println(tFactor);
        System.out.println(offset);
        for (int j = 0; j < (2 * size); j++) {
          for (int i = 0; i < (2 * size); i++) {
            System.out.print(Debug.clr(1, tempaSet(tempaMap[i][j]), "█"));
          }
          System.out.println();
        }
        break;
      case 'h':
        System.out.println(hFactor);
        System.out.println(offset);
        for (int j = 0; j < (2 * size); j++) {
          for (int i = 0; i < (2 * size); i++) {
            System.out.print(Debug.clr(1, humidSet(humidMap[i][j]), "█"));
          }
          System.out.println();
        }
        break;
    }
  }
  // b0 w1 R2 G3 Y4 B5 P6 C7 g8
  static int clrSet(double value) {
    if            (-.6 > value && value >= -1) {
      return 8;
    } else if (-.4 > value && value >= -.6) {
      return 4;
    } else if (.6 > value && value >= -.4) {
      return 3;
    } else if (1 >= value && value >= .6) {
      return 7;
    } else { return 2; }
  }

  static int tempaSet(double value) {
    if       (-.8 > value && value >= -1) {
      return 5;
    } else if (.5 > value && value >= -.8) {
      return 4;
    } else if (1 >= value && value >= .5) {
      return 2;
    } else { return 1; }
  }
  static int humidSet(double value) {
    if       (-.5 > value && value >= -1) {
      return 2;
    } else if (.4 > value && value >= -.5) {
      return 4;
    } else if (1 >= value && value >= .4) {
      return 3;
    } else { return 1; }
  }

  static int climaSet(double tempa, double humid) {
    int t = tempaSet(tempa);
    int h = humidSet(humid);
    if (t == 2) {
      if (h == 3) {
      return 6;
      } else if (h == 4) {
      return 4;
      } else {
      return 4;
      }
    } else if (t == 4) {
      if (h == 3) {
      return 2;
      } else if (h == 4) {
      return 3;
      } else {
      return 3;
      }
    } else {
      if (h == 3) {
      return 5;
      } else if (h == 4) {
      return 7;
      } else {
      return 1;
      }
    }
  }
}