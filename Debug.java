import java.util.Scanner;

class Debug {
  static int stateNum = 0;
  static void print(String tex, char type) {
    switch(type) {
      case 'e':
        System.out.println(clr(1, 2, "!") + "- " + clr(0, 2, tex));
        break;
      case 'i':
        System.out.println(" | " + clr(0, 8, tex));
        break;
      case 's':
        System.out.println(clr(1, 4, "=") + "- " + clr(0, 4, tex));
        break;
      default:
        break;
    }
  }

  static boolean command() {
    Scanner scan = new Scanner(System.in);
    try {
      System.out.print("- ");
      String[] cmd = scan.nextLine().split(" ");
      switch (cmd[0]) {
        case "t":
          stateNum++;
          stateNum = (stateNum == 4) ? 0 : stateNum;
          TestNoise.currState = TestNoise.states[stateNum];
          System.out.println(TestNoise.currState);
          break;
        case "g":
          TestNoise.genNoise();
          TestNoise.printNoise();
          break;
        case "gr":
          TestNoise.rndOff();
          TestNoise.genNoise();
          TestNoise.printNoise();
          break;
        case "s":
          TestNoise.size = Integer.parseInt(cmd[1]);
          break;
        case "oc":
          TestNoise.octaves = Integer.parseInt(cmd[1]);
          break;
        case "f":
          TestNoise.factor = Double.parseDouble(cmd[1]);
          break;
        case "tf":
          TestNoise.tFactor = Double.parseDouble(cmd[1]);
          break;
        case "hf":
          TestNoise.hFactor = Double.parseDouble(cmd[1]);
          break;
        case "r":
          TestNoise.rndOff();
          System.out.println(TestNoise.offset);
          break;
        case "of":
          TestNoise.offset = Double.parseDouble(cmd[1]);
          System.out.println(TestNoise.offset);
          break;
        case "e":
          return true;
        default:
            print("Command misinput", 'e');
            break;
      }           
    } catch(Exception e) {
      print("Command bugging at", 'e');
      e.printStackTrace();
    }
    return false;
  }

  static String nil = "\033[0m";
  static String clr(int bold, int c, String tex) {
    // normal 0 bold 1 // b0 w1 R2 G3 Y4 B5 P6 C7 g8
    String clrCode = "\033[" + bold + ";";
    switch (c) {
      case 0:  // black
        clrCode += "30m";
        break;
      default: // white
        clrCode += "37m";
        break;
      case 2:  // red
        clrCode += "31m";
        break;
      case 3:  // green
        clrCode += "32m";
        break;
      case 4:  // yellow
        clrCode += "33m";
        break;
      case 5:  // blue
        clrCode += "34m";
        break;
      case 6:  // purple
        clrCode += "35m";
        break;
      case 7:  // cyan
        clrCode += "36m";
        break;
      case 8:  // gray
        clrCode += "90m";
        break;
    }
    return clrCode + tex + nil;
  }
}