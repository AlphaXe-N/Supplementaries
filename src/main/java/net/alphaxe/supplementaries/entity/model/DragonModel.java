
package net.alphaxe.supplementaries.entity.model;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.alphaxe.supplementaries.client.model.ModelPartProxy;
import net.alphaxe.supplementaries.entity.renderer.state.DragonRenderState;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModel;

import java.util.NoSuchElementException;

public class DragonModel extends EntityModel<DragonRenderState> {

    public static final int NECK_SIZE = 10;
    public static final int TAIL_SIZE = 10;
    public static final int VERTS_NECK = 7;
    public static final int VERTS_TAIL = 12;
    public static final int HEAD_OFS = -16;

    public final ModelPart head;
    public final ModelPart neck;
    public final ModelPart neckScale;
    public final ModelPart tail;
    public final ModelPart tailHornLeft;
    public final ModelPart tailHornRight;
    public final ModelPart jaw;
    public final ModelPart body;
    public final ModelPart back;

    // [0] right fore, [1] right hind, [2] left fore, [3] left hind
    // [0] thigh, [1] crus, [2] foot, [3] toe
    public final ModelPart[][] legs = new ModelPart[4][4];

    // [0] right, [1] left
    public final ModelPart[] wingArms;
    public final ModelPart[] wingForearms;

    // [0] finger 1, [1] finger 2, [2] finger 3, [3] finger 4
    public final ModelPart[][] wingFingers = new ModelPart[2][4];

    public final ModelPartProxy[] neckProxy = new ModelPartProxy[VERTS_NECK];
    public final ModelPartProxy[] tailProxy = new ModelPartProxy[VERTS_TAIL];

    public float size = 1.0F;

    public DragonModel(ModelPart root) {
        super(root);

        body = root.getChild("body");
        back = body.getChild("back");

        neck = root.getChild("neck");
        neckScale = neck.getChild("neck_scale");

        head = root.getChild("head");
        jaw = head.getChild("jaw");

        tail = root.getChild("tail");
        tailHornRight = getNullableChild(tail, "right_tail_spike");
        tailHornLeft = getNullableChild(tail, "left_tail_spike");

        ModelPart rightWingArm = root.getChild("right_wing_arm");
        ModelPart leftWingArm = root.getChild("left_wing_arm");

        ModelPart rightWingForearm =
                rightWingArm.getChild("right_wing_forearm");
        ModelPart leftWingForearm =
                leftWingArm.getChild("left_wing_forearm");

        wingArms = new ModelPart[]{rightWingArm, leftWingArm};
        wingForearms = new ModelPart[]{rightWingForearm, leftWingForearm};

        for (int i = 1; i <= 4; i++) {
            wingFingers[0][i - 1] =
                    rightWingForearm.getChild("right_wing_finger_" + i);

            wingFingers[1][i - 1] =
                    leftWingForearm.getChild("left_wing_finger_" + i);
        }

        String[] parts = {"thigh", "crus", "foot", "toe"};

        for (int i = 0; i < legs.length; i++) {
            String side = i < 2 ? "right_" : "left_";
            String type = i % 2 == 0 ? "fore_" : "hind_";

            ModelPart parent = root;

            for (int j = 0; j < parts.length; j++) {
                parent = legs[i][j] =
                        parent.getChild(side + type + parts[j]);
            }
        }

        for (int i = 0; i < neckProxy.length; i++) {
            neckProxy[i] = new ModelPartProxy(neck);
        }

        for (int i = 0; i < tailProxy.length; i++) {
            tailProxy[i] = new ModelPartProxy(tail);
        }

        if (tailHornRight != null && tailHornLeft != null) {
            tailHornRight.visible = false;
            tailHornLeft.visible = false;
        }
    }

    public static TexturedModelData getTexturedModelData(Properties properties) {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        buildBody(root);
        buildNeck(root);
        buildHead(root);
        buildTail(root, properties);
        buildWings(root);
        buildLegs(root, properties);

        return TexturedModelData.of(modelData, 256, 256);
    }

    private static void buildBody(ModelPartData root) {
        ModelPartData body = root.addChild(
                "body",
                ModelPartBuilder.create()
                        .uv(0, 0)
                        .cuboid(-12, 0, -16, 24, 24, 64)
                        .uv(0, 32)
                        .cuboid(-1, -6, 10, 2, 6, 12)
                        .cuboid(-1, -6, 30, 2, 6, 12),
                ModelTransform.origin(0, 4, 8)
        );

        body.addChild(
                "back",
                ModelPartBuilder.create()
                        .uv(0, 32)
                        .cuboid(-1, -6, -10, 2, 6, 12),
                ModelTransform.NONE
        );
    }

    private static void buildNeck(ModelPartData root) {
        ModelPartData neck = root.addChild(
                "neck",
                ModelPartBuilder.create()
                        .uv(112, 88)
                        .cuboid(-5, -5, -5,
                                NECK_SIZE, NECK_SIZE, NECK_SIZE),
                ModelTransform.NONE
        );

        neck.addChild(
                "neck_scale",
                ModelPartBuilder.create()
                        .uv(0, 0)
                        .cuboid(-1, -7, -3, 2, 4, 6),
                ModelTransform.NONE
        );
    }

    private static void buildHead(ModelPartData root) {
        ModelPartData head = root.addChild(
                "head",
                ModelPartBuilder.create()
                        .uv(56, 88)
                        .cuboid(-6, -1, -8 + HEAD_OFS, 12, 5, 16)
                        .uv(0, 0)
                        .cuboid(-8, -8, 6 + HEAD_OFS, 16, 16, 16)
                        .uv(48, 0)
                        .cuboid(-5, -3, -6 + HEAD_OFS, 2, 2, 4)
                        .mirrored()
                        .cuboid(3, -3, -6 + HEAD_OFS, 2, 2, 4),
                ModelTransform.NONE
        );

        addHorns(head);

        head.addChild(
                "jaw",
                ModelPartBuilder.create()
                        .uv(0, 88)
                        .cuboid(-6, 0, -16, 12, 4, 16),
                ModelTransform.origin(0, 4, 8 + HEAD_OFS)
        );
    }

    private static void addHorns(ModelPartData head) {
        int hornThickness = 3;
        int hornLength = 12;

        float offset = -(hornThickness / 2.0F);

        float x = -5;
        float y = -8;
        float z = 0;

        float pitch = 0.523599F;
        float yaw = -0.523599F;

        head.addChild(
                "horn1",
                ModelPartBuilder.create()
                        .uv(28, 32)
                        .cuboid(offset, offset, offset,
                                hornThickness, hornThickness, hornLength),
                ModelTransform.of(x, y, z, pitch, yaw, 0)
        );

        head.addChild(
                "horn2",
                ModelPartBuilder.create()
                        .uv(28, 32)
                        .mirrored()
                        .cuboid(offset, offset, offset,
                                hornThickness, hornThickness, hornLength),
                ModelTransform.of(-x, y, z, pitch, -yaw, 0)
        );
    }

    private static void buildTail(ModelPartData root, Properties properties) {
        ModelPartData tail = root.addChild(
                "tail",
                ModelPartBuilder.create()
                        .uv(152, 88)
                        .cuboid(-5, -5, -5,
                                TAIL_SIZE, TAIL_SIZE, TAIL_SIZE),
                ModelTransform.NONE
        );

        ModelPartBuilder scale = ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-1, -8, -3, 2, 4, 6);

        if (properties.middleTailScales()) {
            tail.addChild("middle_tail_scale", scale, ModelTransform.NONE);
        } else {
            tail.addChild(
                    "left_tail_scale",
                    scale,
                    ModelTransform.of(0, 0, 0, 0, 0, 0.785398F)
            );

            tail.addChild(
                    "right_tail_scale",
                    scale,
                    ModelTransform.of(0, 0, 0, 0, 0, -0.785398F)
            );
        }

        if (properties.tailHorns()) {
            addTailSpikes(tail);
        }
    }

    private static void addTailSpikes(ModelPartData tail) {
        int thickness = 3;
        int length = 32;

        float offset = -(thickness / 2.0F);
        float y = offset;
        float z = TAIL_SIZE / 2.0F;

        float pitch = -0.261799F;
        float yaw = -2.53073F;

        tail.addChild(
                "right_tail_spike",
                ModelPartBuilder.create()
                        .uv(0, 117)
                        .cuboid(offset, offset, offset,
                                thickness, thickness, length),
                ModelTransform.of(0, y, z, pitch, yaw, 0)
        );

        tail.addChild(
                "left_tail_spike",
                ModelPartBuilder.create()
                        .uv(0, 117)
                        .mirrored()
                        .cuboid(offset, offset, offset,
                                thickness, thickness, length),
                ModelTransform.of(0, y, z, pitch, -yaw, 0)
        );
    }

    private static void buildWings(ModelPartData root) {
        buildWing(root, false);
        buildWing(root, true);
    }

    private static void buildWing(ModelPartData root, boolean mirror) {
        String direction = mirror ? "left_" : "right_";

        ModelPartBuilder arm = ModelPartBuilder.create().mirrored(mirror);

        centerMirroredBox(
                arm.uv(0, 152), mirror,
                -28, -3, -3, 28, 6, 6
        );

        centerMirroredBox(
                arm.uv(116, 232), mirror,
                -28, 0, 2, 28, 0, 24
        );

        ModelPartBuilder forearm = ModelPartBuilder.create().mirrored(mirror);

        centerMirroredBox(
                forearm.uv(0, 164), mirror,
                -48, -2, -2, 48, 4, 4
        );

        ModelPartBuilder shortSkin = ModelPartBuilder.create().mirrored(mirror);

        centerMirroredBox(
                shortSkin.uv(0, 172), mirror,
                -70, -1, -1, 70, 2, 2
        );

        centerMirroredBox(
                shortSkin.uv(-49, 176), mirror,
                -70, 0, 1, 70, 0, 48
        );

        ModelTransform fingerPosition = mirrorXPos(-47, 0, 0, mirror);

        ModelPartBuilder lastFinger = ModelPartBuilder.create().mirrored(mirror);

        centerMirroredBox(
                lastFinger.uv(0, 172), mirror,
                -70, -1, -1, 70, 2, 2
        );

        centerMirroredBox(
                lastFinger.uv(-32, 224), mirror,
                -70, 0, 1, 70, 0, 32
        );

        ModelPartData armPart = root.addChild(
                direction + "wing_arm",
                arm,
                mirrorXPos(-10, 5, 4, mirror)
        );

        ModelPartData forearmPart = armPart.addChild(
                direction + "wing_forearm",
                forearm,
                mirrorXPos(-28, 0, 0, mirror)
        );

        for (int i = 1; i < 4; i++) {
            forearmPart.addChild(
                    direction + "wing_finger_" + i,
                    shortSkin,
                    fingerPosition
            );
        }

        forearmPart.addChild(
                direction + "wing_finger_4",
                lastFinger,
                fingerPosition
        );
    }

    private static void buildLegs(ModelPartData root, Properties properties) {
        buildLeg(root, false, properties.thinLegs(), false);
        buildLeg(root, true, properties.thinLegs(), false);
        buildLeg(root, false, properties.thinLegs(), true);
        buildLeg(root, true, properties.thinLegs(), true);
    }

    private static void buildLeg(
            ModelPartData root,
            boolean hind,
            boolean thin,
            boolean mirror
    ) {
        float baseLength = 26;

        String baseName =
                (mirror ? "left_" : "right_") +
                        (hind ? "hind_" : "fore_");

        float thighX = -11;
        float thighY = 18;
        float thighZ = 4;

        int thighThickness = 9 - (thin ? 2 : 0);
        int thighLength = (int) (baseLength * (hind ? 0.9F : 0.77F));

        if (hind) {
            thighThickness++;
            thighY -= 5;
        }

        float thighOffset = -(thighThickness / 2.0F);

        ModelPartData thigh = root.addChild(
                baseName + "thigh",
                ModelPartBuilder.create()
                        .uv(112, hind ? 29 : 0)
                        .cuboid(
                                thighOffset, thighOffset, thighOffset,
                                thighThickness, thighLength, thighThickness
                        ),
                mirrorXPos(thighX, thighY, thighZ, mirror)
        );

        float crusY = thighLength + thighOffset;

        int crusThickness = thighThickness - 2;
        int crusLength = (int) (baseLength * (hind ? 0.7F : 0.8F));

        if (hind) {
            crusThickness--;
            crusLength -= 2;
        }

        float crusOffset = -(crusThickness / 2.0F);

        ModelPartData crus = thigh.addChild(
                baseName + "crus",
                ModelPartBuilder.create()
                        .uv(hind ? 152 : 148, hind ? 29 : 0)
                        .cuboid(
                                crusOffset, crusOffset, crusOffset,
                                crusThickness, crusLength, crusThickness
                        ),
                mirrorXPos(0, crusY, 0, mirror)
        );

        float footY = crusLength + (crusOffset / 2.0F);

        int footWidth = crusThickness + 2 + (thin ? 2 : 0);
        int footHeight = 4;
        int footLength = (int) (baseLength * (hind ? 0.67F : 0.34F));

        float footOffsetX = -(footWidth / 2.0F);
        float footOffsetY = -(footHeight / 2.0F);
        float footOffsetZ = footLength * -0.75F;

        ModelPartData foot = crus.addChild(
                baseName + "foot",
                ModelPartBuilder.create()
                        .uv(hind ? 180 : 210, hind ? 29 : 0)
                        .cuboid(
                                footOffsetX, footOffsetY, footOffsetZ,
                                footWidth, footHeight, footLength
                        ),
                mirrorXPos(0, footY, 0, mirror)
        );

        int toeWidth = footWidth;
        int toeHeight = footHeight;
        int toeLength = (int) (baseLength * (hind ? 0.27F : 0.33F));

        float toeOffsetX = -(toeWidth / 2.0F);
        float toeOffsetY = -(toeHeight / 2.0F);
        float toeOffsetZ = -toeLength;

        float toeZ = footOffsetZ - (footOffsetY / 2.0F);

        foot.addChild(
                baseName + "toe",
                ModelPartBuilder.create()
                        .uv(hind ? 215 : 176, hind ? 29 : 0)
                        .cuboid(
                                toeOffsetX, toeOffsetY, toeOffsetZ,
                                toeWidth, toeHeight, toeLength
                        ),
                mirrorXPos(0, 0, toeZ, mirror)
        );
    }

    private static void centerMirroredBox(
            ModelPartBuilder builder,
            boolean mirror,
            float x, float y, float z,
            float width, float height, float depth
    ) {
        if (mirror) x = 0;
        builder.cuboid(x, y, z, width, height, depth);
    }

    private static ModelTransform mirrorXPos(
            float x,
            float y,
            float z,
            boolean mirror
    ) {
        if (mirror) {
            x = -x;
        }

        return ModelTransform.origin(x, y, z);
    }

    private static ModelPart getNullableChild(ModelPart parent, String name) {
        try {
            return parent.getChild(name);
        } catch (NoSuchElementException ignored) {
            return null;
        }
    }
    
    @Override
    public void setAngles(DragonRenderState state) {
        if (state.animator != null) {
            state.animator.animate(this);
        }
    }



    public record Properties(
            boolean middleTailScales,
            boolean tailHorns,
            boolean thinLegs
    ) {
        public static final Properties STANDARD =
                new Properties(true, false, false);

        public static final Codec<Properties> CODEC =
                RecordCodecBuilder.create(instance -> instance.group(
                        Codec.BOOL.optionalFieldOf(
                                "middle_tail_scales", true
                        ).forGetter(Properties::middleTailScales),

                        Codec.BOOL.optionalFieldOf(
                                "tail_horns", false
                        ).forGetter(Properties::tailHorns),

                        Codec.BOOL.optionalFieldOf(
                                "thin_legs", false
                        ).forGetter(Properties::thinLegs)
                ).apply(instance, Properties::new));
    }

}
