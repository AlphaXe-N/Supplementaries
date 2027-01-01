
package net.alphaxe.supplementaries.util;

import net.minecraft.util.math.MathHelper;

import java.util.Arrays;

public class CircularBuffer {

    private final float[] buffer;
    private int index = 0;

    public CircularBuffer(int size) {
        buffer = new float[size];
    }

    public void fill(float value) {
        Arrays.fill(buffer, value);
    }

    public void update(float value) {
        index++;
        index %= buffer.length;
        buffer[index] = value;
    }

    public float get(float x, int offset) {
        int i = index - offset;
        int len = buffer.length - 1;

        return MathHelper.lerp(
                MathHelper.clamp(x, 0.0F, 1.0F),
                buffer[i - 1 & len],
                buffer[i & len]
        );
    }

    public float get(float x, int offset1, int offset2) {
        return get(x, offset2) - get(x, offset1);
    }
}
