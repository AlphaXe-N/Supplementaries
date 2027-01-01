
package net.alphaxe.supplementaries.client.model;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;

import java.util.List;

public class ModelPartProxy {

    public final ModelPart part;

    private final List<ModelPart> parts;

    private final float[][] transforms;

    private final boolean[] visibility;

    public ModelPartProxy(ModelPart part) {
        this.part = part;
        this.parts = part.traverse();

        this.transforms = new float[parts.size()][9];
        this.visibility = new boolean[parts.size()];

        update();
    }

    public void copy(ModelPartProxy other) {
        if (parts.size() != other.parts.size()) {
            throw new IllegalArgumentException(
                    "Proxies do not share the same model structure."
            );
        }

        for (int i = 0; i < parts.size(); i++) {
            System.arraycopy(
                    transforms[i], 0,
                    other.transforms[i], 0,
                    transforms[i].length
            );

            other.visibility[i] = visibility[i];
        }
    }

    public final void update() {
        for (int i = 0; i < parts.size(); i++) {
            ModelPart current = parts.get(i);

            float[] transform = transforms[i];

            transform[0] = current.originX;
            transform[1] = current.originY;
            transform[2] = current.originZ;

            transform[3] = current.pitch;
            transform[4] = current.yaw;
            transform[5] = current.roll;

            transform[6] = current.xScale;
            transform[7] = current.yScale;
            transform[8] = current.zScale;

            visibility[i] = current.visible;
        }
    }

    public final void apply() {
        for (int i = 0; i < parts.size(); i++) {
            ModelPart current = parts.get(i);

            float[] transform = transforms[i];

            current.setOrigin(
                    transform[0],
                    transform[1],
                    transform[2]
            );

            current.setAngles(
                    transform[3],
                    transform[4],
                    transform[5]
            );

            current.xScale = transform[6];
            current.yScale = transform[7];
            current.zScale = transform[8];

            current.visible = visibility[i];
        }
    }

    public void render(
            MatrixStack matrices,
            VertexConsumer vertices,
            int packedLight,
            int packedOverlay,
            int color
    ) {
        apply();

        part.render(
                matrices,
                vertices,
                packedLight,
                packedOverlay,
                color
        );
    }
}
