package h1;

public class zahl {
    // öffentliche, nicht-statische Attribute
    public boolean even;
    public boolean small;
    public boolean positive;
    public int num;

    // Methode setzt 'even' auf true, wenn num gerade ist
    public void setEven() {
        if (Math.abs(num) % 2 == 0) {
            even = true;
        } else {
            even = false;
        }
    }

    // Methode setzt 'positive' auf true, wenn num > 0
    public void setPositive() {
        if (num > 0) {
            positive = true;
        } else {
            positive = false;
        }
    }

    // Methode setzt 'small' auf true, wenn num < 100
    public void setSmall() {
        if (num < 100) {
            small = true;
        } else {
            small = false;
        }
    }
}
