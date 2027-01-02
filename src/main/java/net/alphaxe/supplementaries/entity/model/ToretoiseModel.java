package net.alphaxe.supplementaries.entity.model;

import net.alphaxe.supplementaries.entity.renderer.state.ToretoiseRenderState;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModel;

public class ToretoiseModel extends EntityModel<ToretoiseRenderState> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart slamPivot;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;
    private final ModelPart rightBackLeg;
    private final ModelPart leftBackLeg;

    public ToretoiseModel(ModelPart root) {
        super(root);

        this.root = root;

        slamPivot = root.getChild("slam_pivot");
        body = slamPivot.getChild("body");
        head = slamPivot.getChild("head");
        leftFrontLeg = slamPivot.getChild("leftFrontLeg");
        rightFrontLeg = slamPivot.getChild("rightFrontLeg");
        leftBackLeg = slamPivot.getChild("leftBackLeg");
        rightBackLeg = slamPivot.getChild("rightBackLeg");
    }




    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        // Pivot for Quark's angry slam animation
        ModelPartData slamPivot = root.addChild(
                "slam_pivot",
                ModelPartBuilder.create(),
                ModelTransform.origin(0.0F, 16.0F, 16.0F)
        );

        // Body
        ModelPartData body = slamPivot.addChild(
                "body",
                ModelPartBuilder.create()
                        .uv(0, 0)
                        .cuboid(-11.0F, 0.0F, -13.0F, 22.0F, 12.0F, 26.0F),
                ModelTransform.origin(0.0F, -8.0F, -16.0F)
        );

        // Head
        ModelPartData head = slamPivot.addChild(
                "head",
                ModelPartBuilder.create()
                        .uv(0, 38)
                        .cuboid(-4.0F, -4.0F, -8.0F, 8.0F, 5.0F, 8.0F),
                ModelTransform.origin(0.0F, 0.0F, -29.0F)
        );

        // Mouth
        head.addChild(
                "mouth",
                ModelPartBuilder.create()
                        .uv(66, 38)
                        .cuboid(-4.5F, -2.5F, -8.0F, 9.0F, 4.0F, 8.0F),
                ModelTransform.origin(0.0F, 1.0F, -1.0F)
        );

        // Front left leg
        slamPivot.addChild(
                "leftFrontLeg",
                ModelPartBuilder.create()
                        .uv(34, 38)
                        .mirrored()
                        .cuboid(-4.0F, -2.0F, -4.0F, 8.0F, 10.0F, 8.0F),
                ModelTransform.of(
                        10.0F, 0.0F, -28.0F,
                        0.0F, -0.7853981633974483F, 0.0F
                )
        );

        // Back right leg
        slamPivot.addChild(
                "rightBackLeg",
                ModelPartBuilder.create()
                        .uv(34, 38)
                        .cuboid(-4.0F, -2.0F, -4.0F, 8.0F, 10.0F, 8.0F),
                ModelTransform.of(
                        -10.0F, 0.0F, -4.0F,
                        0.0F, 0.7853981633974483F, 0.0F
                )
        );

        // Front right leg
        slamPivot.addChild(
                "rightFrontLeg",
                ModelPartBuilder.create()
                        .uv(34, 38)
                        .cuboid(-4.0F, -2.0F, -4.0F, 8.0F, 10.0F, 8.0F),
                ModelTransform.of(
                        -10.0F, 0.0F, -28.0F,
                        0.0F, 0.7853981633974483F, 0.0F
                )
        );

        // Back left leg
        slamPivot.addChild(
                "leftBackLeg",
                ModelPartBuilder.create()
                        .uv(34, 38)
                        .mirrored()
                        .cuboid(-4.0F, -2.0F, -4.0F, 8.0F, 10.0F, 8.0F),
                ModelTransform.of(
                        10.0F, 0.0F, -4.0F,
                        0.0F, -0.7853981633974483F, 0.0F
                )
        );

        // Coal ore formations
        addOre(body, "CoalOre1", 36, 56, 0, -7, -6, 3, 3, 3);
        addOre(body, "CoalOre2", 42, 56, 7, -2, -10, 6, 6, 6);
        addOre(body, "CoalOre3", 66, 50, -2, -7, -4, 7, 7, 7);
        addOre(body, "CoalOre4", 60, 64, -15, 0, 1, 4, 6, 6);

        // Iron ore formations
        addOre(body, "IronOre1", 36, 89, 1, -3, 1, 8, 3, 8);
        addOre(body, "IronOre2", 32, 81, -7, -2, -11, 6, 2, 6);
        addOre(body, "IronOre3", 30, 76, -9, -1, 6, 4, 1, 4);

        // Lapis ore formations
        addOre(body, "LapisOre1", 0, 51, -5, -8, 0, 8, 8, 0);
        addOre(body, "LapisOre2", 0, 53, -1, -8, -4, 0, 8, 8);
        addOre(body, "LapisOre3", 18, 51, -10, -8, 8, 8, 8, 0);
        addOre(body, "LapisOre4", 18, 53, -6, -8, 4, 0, 8, 8);

        // Redstone ore formations
        addOre(body, "RedstoneOre1", 0, 83, -8, -12, -6, 5, 12, 5);
        addOre(body, "RedstoneOre2", 0, 74, 6, -6, -1, 3, 6, 3);
        addOre(body, "RedstoneOre3", 12, 76, -7, -4, 2, 2, 4, 2);
        addOre(body, "RedstoneOre4", 20, 87, 1, -9, -9, 4, 9, 4);
        addOre(body, "RedstoneOre5", 15, 77, -1, -5, 5, 5, 5, 5);

        return TexturedModelData.of(modelData, 128, 128);
    }



    private static void addOre(
            ModelPartData parent,
            String name,
            int textureX,
            int textureY,
            float x,
            float y,
            float z,
            float width,
            float height,
            float depth
    ) {
        parent.addChild(
                name,
                ModelPartBuilder.create()
                        .uv(textureX, textureY)
                        .cuboid(x, y, z, width, height, depth),
                ModelTransform.NONE
        );
    }

    @Override
    public void setAngles(ToretoiseRenderState state) {
        resetTransforms();

        float animSpeed = 30.0F;
        float animPause = 12.0F;

        float actualFrames = state.limbSwingAnimationProgress * 10.0F;

        float doubleAnimSpeed = animSpeed * 2.0F;
        float animBuff = animSpeed - animPause;

        float scale = 0.02F;

        float bodyTrans = (float) (
                Math.sin(actualFrames / doubleAnimSpeed * Math.PI) + 1.0F
        ) * scale;

        float rideMultiplier = 0.0F;

        if (state.rideTime > 0) {
            rideMultiplier = Math.min(30.0F, state.rideTime) / 30.0F;
        }

        bodyTrans *= 1.0F - rideMultiplier;

        // Main body movement
        root.originY += bodyTrans * 16.0F;
        root.roll += (bodyTrans - scale) * 0.5F;

        // Angry animation
// Angry animation
        float progress = state.slamAnimationProgress;

        if (progress > 0.0F) {
            float angle;

            if (progress < 0.65F) {
                // Anticipation
                float t = progress / 0.65F;
                t = t * t * (3.0F - 2.0F * t);
                angle = -20.0F * t;

            } else if (progress < 0.80F) {
                // Slam
                float t = (progress - 0.65F) / 0.15F;
                t = t * t * (3.0F - 2.0F * t);
                angle = -20.0F + 20.0F * t;

            } else {
                // Recovery
                float t = (progress - 0.80F) / 0.20F;
                t = t * t * (3.0F - 2.0F * t);
                angle = 0.0F;
            }

            slamPivot.pitch = (float) Math.toRadians(angle);
        }

        // Head movement
        head.originY += bodyTrans * 16.0F;
        head.originZ += rideMultiplier * 4.8F;
        head.pitch = bodyTrans * 2.0F;

        // Leg movement
        animateLeg(leftFrontLeg, actualFrames, animBuff, doubleAnimSpeed, rideMultiplier);
        animateLeg(rightFrontLeg, actualFrames + animSpeed, animBuff, doubleAnimSpeed, rideMultiplier);
        animateLeg(leftBackLeg, actualFrames + animSpeed * 0.5F, animBuff, doubleAnimSpeed, rideMultiplier);
        animateLeg(rightBackLeg, actualFrames + animSpeed * 1.5F, animBuff, doubleAnimSpeed, rideMultiplier);
    }

    private void animateLeg(
            ModelPart leg,
            float frames,
            float animBuff,
            float doubleAnimSpeed,
            float rideMultiplier
    ) {
        float time = Math.min(animBuff, frames % doubleAnimSpeed);

        float trans = ((float) (
                Math.sin(time / animBuff * Math.PI) + 1.0F
        ) / -2.0F) * 0.12F + 0.06F;

        float rotTime = frames % doubleAnimSpeed;

        float rot = ((float) (
                Math.sin(rotTime / doubleAnimSpeed * Math.PI) + 1.0F
        )) * -0.25F;

        trans *= 1.0F - rideMultiplier;
        rot *= 1.0F - rideMultiplier;

        trans += rideMultiplier * -0.2F;

        leg.originY += trans * 16.0F;
        leg.pitch = rot;
    }
}