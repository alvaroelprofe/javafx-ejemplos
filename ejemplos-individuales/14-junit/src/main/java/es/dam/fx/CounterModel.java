package es.dam.fx;
public final class CounterModel {
    private int value;
    public int value() {
        return value;
    }
    public void change(int delta) {
        value = Math.clamp(value + delta, 0, 100);
    }
}
