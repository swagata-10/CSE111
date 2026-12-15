public class TournamentTester {
  public static void main(String[] args) {
    Cricket_Tournament ct1 = new Cricket_Tournament();
    System.out.println(ct1.info());
    System.out.println("-----------------------");
    
    Cricket_Tournament ct2 = new Cricket_Tournament("IPL", 10, "t20");
    System.out.println(ct2.info());
    System.out.println("-----------------------");
    
    Tennis_Tournament tt = new Tennis_Tournament("Roland Garros", 128);
    System.out.println(tt.info());
  }
}

class Tournament {
  private String name;
  public Tournament() {
    this.name = "Default";
  }
  public Tournament(String name) {
    this.name = name;
  }
  public String getName(){
    return "Tournament Name: "+name;
  }
}

class Cricket_Tournament extends Tournament {
    int count;
    String type;

    Cricket_Tournament() {
        count = 0;
        this.type = "No type";
    }

    Cricket_Tournament(String name, int count, String type) {
        super(name);
        this.count = count;
        this.type = type;
    }

    String info() {
        return String.format("Cricket " + getName() + "\nNumber of Teams: %d\nType: %s", count, type);
    }
}

class Tennis_Tournament extends Tournament {
    int num;

    Tennis_Tournament(String name, int num) {super(name); this.num = num;}
    String info() {
        System.out.println("Tennis " + super.getName());
        System.out.print("Number of Players: " + num);
        return "";
    }
}

