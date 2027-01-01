
package net.alphaxe.supplementaries.util;

public class LerpedFloat {

    protected float current;
    protected float previous;

    public LerpedFloat() {
        this(0.0F);
    }

    public LerpedFloat(float start) {
        current = previous = start;
    }

    public float get(float partialTicks) {
        float delta = Math.clamp(partialTicks, 0.0F, 1.0F);
        return previous + (current - previous) * delta;
    }

    public float get() {
        return current;
    }

    public void set(float value) {
        sync();
        current = value;
    }

    public void add(float value) {
        sync();
        current += value;
    }

    public void sync() {
        previous = current;
    }

    public float getPrevious() {
        return previous;
    }

    public static Clamped unit() {
        return new Clamped(0.0F, 1.0F);
    }

    public static class Clamped extends LerpedFloat {

        private final float min;
        private final float max;

        public Clamped(float start, float min, float max) {
            super(Math.clamp(start, min, max));

            this.min = min;
            this.max = max;
        }

        public Clamped(float min, float max) {
            this(0.0F, min, max);
        }

        @Override
        public void set(float value) {
            super.set(Math.clamp(value, min, max));
        }

        @Override
        public void add(float value) {
            super.add(value);
            current = Math.clamp(current, min, max);
        }

        public float getMin() {
            return min;
        }

        public float getMax() {
            return max;
        }
    }
}
