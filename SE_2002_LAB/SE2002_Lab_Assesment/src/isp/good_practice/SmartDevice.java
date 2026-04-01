public interface Printable{
    void print();
}

public interface Scannable{
    void scan();
}

public interface Faxable{
    void fax();
}

class SimplePrinter implements Printable {
    public void print() { System.out.println("Printing..."); }
}