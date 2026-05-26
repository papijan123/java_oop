class A {
    private int x;

    private A(int x) {
        this.x = x;
    }

    A() {
        this(20);
    }

    void getX() {
        System.out.println("AX: " + this.x);
    }
}