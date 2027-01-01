
package net.alphaxe.supplementaries.util;

import java.util.Arrays;

public class CircularBuffer {

    private final float[] buffer;
    private int index = 0;

    public CircularBuffer(int size) {
        if (size < 2) {
            throw new IllegalArgumentException("Buffer size must be at least 2");
        }

        buffer = new float[size];
    }

    public void fill(float value) {
        Arrays.fill(buffer, value);
        index = 0;
    }

    public void update(float value) {
        index = (index + 1) % buffer.length;
        buffer[index] = value;
    }

    public float get(float partialTicks, int offset) {
        int first = Math.floorMod(index - offset - 1, buffer.length);
        int second = Math.floorMod(index - offset, buffer.length);

        float delta = Math.clamp(partialTicks, 0.0F, 1.0F);

        return buffer[first] + (buffer[second] - buffer[first]) * delta;
    }

    public float get(float partialTicks, int offset1, int offset2) {
        return get(partialTicks, offset2) - get(partialTicks, offset1);
    }
}
