class SevenWonders {
    void show() {
        System.out.println("Wonder");
    }
}

class TajMahal extends SevenWonders {
    void show() {
        System.out.println("Taj Mahal");
    }
}

class GreatWall extends SevenWonders {
    void show() {
        System.out.println("Great Wall");
    }
}

class Petra extends SevenWonders {
    void show() {
        System.out.println("Petra");
    }
}

class Colosseum extends SevenWonders {
    void show() {
        System.out.println("Colosseum");
    }
}

class MachuPicchu extends SevenWonders {
    void show() {
        System.out.println("Machu Picchu");
    }
}

class ChichenItza extends SevenWonders {
    void show() {
        System.out.println("Chichen Itza");
    }
}

class ChristRedeemer extends SevenWonders {
    void show() {
        System.out.println("Christ the Redeemer");
    }
}

public class Main {
    public static void main(String[] args) {

        SevenWonders w;

        w = new TajMahal();
        w.show();

        w = new GreatWall();
        w.show();

        w = new Petra();
        w.show();

        w = new Colosseum();
        w.show();

        w = new MachuPicchu();
        w.show();

        w = new ChichenItza();
        w.show();

        w = new ChristRedeemer();
        w.show();
    }
}