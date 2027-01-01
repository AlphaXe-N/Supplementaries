
package net.alphaxe.supplementaries.client.model;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;

import java.util.List;

public class ModelPartProxy {

    public final ModelPart part;

    private final List<ModelPartProxy> children;

    public float scaleX = 1.0F;
    public float scaleY = 1.0F;
    public float scaleZ = 1.0F;

    private float pivotX;
    private float pivotY;
    private float pivotZ;

    private float pitch;
    private float yaw;
    private float roll;

    private boolean visible;

    public ModelPartProxy(ModelPart part) {
        this.part = part;

        this.children = part.getChildren()
                .values()
                .stream()
                .map(ModelPartProxy::new)
                .toList();

        update();
    }

    public void copy(ModelPartProxy other) {
        other.pivotX = pivotX;
        other.pivotY = pivotY;
        other.pivotZ = pivotZ;

        other.pitch = pitch;
        other.yaw = yaw;
        other.roll = roll;

        other.scaleX = scaleX;
        other.scaleY = scaleY;
        other.scaleZ = scaleZ;

        other.visible = visible;

        if (children.size() != other.children.size()) {
            throw new IllegalArgumentException(
                    "Proxies do not share the same children."
            );
        }

        for (int i = 0; i < children.size(); i++) {
            children.get(i).copy(other.children.get(i));
        }
    }

    public final void update() {
        pivotX = part.pivotX;
        pivotY = part.pivotY;
        pivotZ = part.pivotZ;

        pitch = part.pitch;
        yaw = part.yaw;
        roll = part.roll;

        ModelPartAccess access = (ModelPartAccess) (Object) part;

        scaleX = access.getXScale();
        scaleY = access.getYScale();
        scaleZ = access.getZScale();

        visible = part.visible;

        for (ModelPartProxy child : children) {
            child.update();
        }
    }

    public final void apply() {
        part.pivotX = pivotX;
        part.pivotY = pivotY;
        part.pivotZ = pivotZ;

        part.pitch = pitch;
        part.yaw = yaw;
        part.roll = roll;

        ((ModelPartAccess) (Object) part).setRenderScale(
                scaleX,
                scaleY,
                scaleZ
        );

        part.visible = visible;

        for (ModelPartProxy child : children) {
            child.apply();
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
