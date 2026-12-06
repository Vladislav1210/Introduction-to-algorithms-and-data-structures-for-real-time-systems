package ru.mirea.block5.lab24.task02;

public class Main {
    interface Chair { void sit(); }
    static class VictorianChair implements Chair {
        public void sit() { System.out.println("Викторианский стул"); }
    }
    static class MultifunctionalChair implements Chair {
        public void sit() { System.out.println("Многофункциональный стул"); }
        public int sum(int a,int b) { return a+b; }
    }
    static class MagicChair implements Chair {
        public void sit() { System.out.println("Магический стул"); }
        public void doMagic() { System.out.println("Магия!"); }
    }
    interface AbstractChairFactory {
        VictorianChair createVictorianChair();
        MultifunctionalChair createMultifunctionalChair();
        MagicChair createMagicChair();
    }
    static class ChairFactory implements AbstractChairFactory {
        public VictorianChair createVictorianChair() { return new VictorianChair(); }
        public MultifunctionalChair createMultifunctionalChair() { return new MultifunctionalChair(); }
        public MagicChair createMagicChair() { return new MagicChair(); }
    }
    static class Client { public void sit(Chair chair) { chair.sit(); } }
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();
        client.sit(factory.createVictorianChair());
        client.sit(factory.createMultifunctionalChair());
        client.sit(factory.createMagicChair());
    }
}
