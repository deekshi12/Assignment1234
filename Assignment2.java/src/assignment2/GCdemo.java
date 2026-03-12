package assignment2;

class GCdemo {

    public void finalize() {
        System.out.println("Garbage collected");
    }

    public static void main(String[] args) {

        GCdemo obj1 = new GCdemo();
        GCdemo obj2 = new GCdemo();

        obj1 = null;
        obj2 = null;

        System.gc();
    }
}