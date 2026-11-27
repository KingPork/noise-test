class Main {
  static boolean exit = false;
  public static void main(String[] args) {
    while(!exit) {
      exit = Debug.command();
    }
  }
}