package h3;

public class H3_main {

    public static void main(String[] args) {

        Mensch m1 = new Mensch();

        m1.setName("Elsa");
        m1.setGebJahr(2010);
        m1.setAlter();

        System.out.println("Name: " + m1.getName());
        System.out.println("Geburtsjahr: " + m1.getGebJahr());
        System.out.println("Alter: " + m1.getAlter());
    }
}

class Mensch {

    public String name;
    public int gebJahr;
    public int alter;

    public void setName(String neuerName) {
        name = neuerName;
    }

    public void setGebJahr(int jahr) {
        gebJahr = jahr;
    }

    public void setAlter() {
        alter = 2025 - gebJahr;
    }

    public String getName() {
        return name;
    }

    public int getGebJahr() {
        return gebJahr;
    }

    public int getAlter() {
        return alter;
    }
}



