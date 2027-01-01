
package net.alphaxe.supplementaries.client;

import net.alphaxe.supplementaries.entity.dragon.TameableDragon;
import net.alphaxe.supplementaries.entity.model.DragonModel;
import net.alphaxe.supplementaries.util.CircularBuffer;
import net.alphaxe.supplementaries.util.LerpedFloat;
import net.minecraft.util.math.MathHelper;

public class DragonAnimator {

    private static final int JAW_OPENING_TIME_FOR_ATTACK = 5;

    private final TameableDragon dragon;

    // Entity parameters
    private float partialTicks;
    private float moveTime;
    private float moveSpeed;
    private float lookYaw;
    private float lookPitch;

    private double prevRenderYawOffset;
    private double yawAbs;

    // Timing variables
    private float animBase;
    private float cycleOfs;
    private float anim;
    private float ground;
    private float flutter;
    private float walk;
    private float sit;
    private float jaw;
    private float speed;

    // Interpolation
    private final LerpedFloat animTimer = new LerpedFloat();
    private final LerpedFloat groundTimer =
            new LerpedFloat.Clamped(1, 0, 1);
    private final LerpedFloat flutterTimer = LerpedFloat.unit();
    private final LerpedFloat walkTimer = LerpedFloat.unit();
    private final LerpedFloat sitTimer = LerpedFloat.unit();
    private final LerpedFloat jawTimer = LerpedFloat.unit();
    private final LerpedFloat speedTimer =
            new LerpedFloat.Clamped(1, 0, 1);

    // Movement trails
    private boolean initTrails;

    private final CircularBuffer yTrail = new CircularBuffer(8);
    private final CircularBuffer yawTrail = new CircularBuffer(16);
    private final CircularBuffer pitchTrail = new CircularBuffer(16);

    // Animation flags
    private boolean onGround;
    private boolean openJaw;
    private boolean wingsDown;

    // Wing animation
    private final float[] wingArm = new float[3];
    private final float[] wingForearm = new float[3];

    private final float[] wingArmFlutter = new float[3];
    private final float[] wingForearmFlutter = new float[3];

    private final float[] wingArmGlide = new float[3];
    private final float[] wingForearmGlide = new float[3];

    private final float[] wingArmGround = new float[3];
    private final float[] wingForearmGround = new float[3];

    // Leg animation
    private final float[] xGround = {0, 0, 0, 0};

    private final float[][] xGroundStand = {
            {0.8F, -1.5F, 1.3F, 0},
            {-0.3F, 1.5F, -0.2F, 0}
    };

    private final float[][] xGroundSit = {
            {0.3F, -1.8F, 1.8F, 0},
            {-0.8F, 1.8F, -0.9F, 0}
    };

    private final float[][][] xGroundWalk = {{
            {0.4F, -1.4F, 1.3F, 0},
            {0.1F, 1.2F, -0.5F, 0}
    }, {
            {1.2F, -1.6F, 1.3F, 0},
            {-0.3F, 2.1F, -0.9F, 0.6F}
    }, {
            {0.9F, -2.1F, 1.8F, 0.6F},
            {-0.7F, 1.4F, -0.2F, 0}
    }};

    private final float[] xGroundWalk2 = {0, 0, 0, 0};

    private final float[] yGroundStand = {-0.25F, 0.25F};
    private final float[] yGroundSit = {0.1F, 0.35F};
    private final float[] yGroundWalk = {-0.1F, 0.1F};

    private final float[][] xAirAll = {
            {0, 0, 0, 0},
            {0, 0, 0, 0}
    };

    private final float[] yAirAll = {-0.1F, 0.1F};

    public DragonAnimator(TameableDragon dragon) {
        this.dragon = dragon;
    }

    public void setPartialTicks(float partialTicks) {
        this.partialTicks = partialTicks;
    }

    public void setMovement(float moveTime, float moveSpeed) {
        this.moveTime = moveTime;
        this.moveSpeed = moveSpeed;
    }

    public void setLook(float lookYaw, float lookPitch) {
        this.lookYaw = MathHelper.clamp(lookYaw, -120.0F, 120.0F);
        this.lookPitch = MathHelper.clamp(lookPitch, -90.0F, 90.0F);
    }

    /**
     * Applies the current animation to the dragon model.
     */
    public void animate(DragonModel model) {
        anim = animTimer.get(partialTicks);
        ground = groundTimer.get(partialTicks);
        flutter = flutterTimer.get(partialTicks);
        walk = walkTimer.get(partialTicks);
        sit = sitTimer.get(partialTicks);
        jaw = jawTimer.get(partialTicks);
        speed = speedTimer.get(partialTicks);

        animBase = anim * (float) Math.PI * 2.0F;
        cycleOfs = MathHelper.sin(animBase - 1.0F) + 1.0F;

        boolean newWingsDown = cycleOfs > 1.0F;

        if (newWingsDown && !wingsDown && flutter != 0.0F) {
            // Wingbeat callback will be connected to the dragon's sound/event
            // handling in the renderer integration batch.
        }

        wingsDown = newWingsDown;

        model.back.visible = !dragon.isSaddled();

        cycleOfs = (cycleOfs * cycleOfs + cycleOfs * 2.0F) * 0.05F;

        cycleOfs *= MathHelper.clampedLerp(0.5F, 1.0F, flutter);
        cycleOfs *= MathHelper.clampedLerp(1.0F, 0.5F, ground);

        animHeadAndNeck(model);
        animTail(model);
        animWings(model);
        animLegs(model);
    }

    /**
     * Updates animation timers and movement trails.
     * Call once per entity tick, not once per rendered frame.
     */
    public void tick() {
        setOnGround(!dragon.isFlying());

        if (!initTrails) {
            yTrail.fill((float) dragon.getY());
            yawTrail.fill(dragon.bodyYaw);
            pitchTrail.fill(getModelPitch());
            prevRenderYawOffset = dragon.bodyYaw;
            initTrails = true;
        }

        if (dragon.getHealth() <= 0.0F) {
            animTimer.sync();
            groundTimer.sync();
            flutterTimer.sync();
            walkTimer.sync();
            sitTimer.sync();
            jawTimer.sync();
            speedTimer.sync();
            return;
        }

        var velocity = dragon.getVelocity();

        float xD = (float) velocity.x;
        float yD = (float) velocity.y;
        float zD = (float) velocity.z;

        float speedMax = 0.05F;
        float speedEnt = xD * xD + zD * zD;
        float speedMulti = MathHelper.clamp(speedEnt / speedMax, 0.0F, 1.0F);

        // Main animation timer
        float animAdd = 0.035F;

        if (!onGround) {
            animAdd += (1.0F - speedMulti) * animAdd;
        }

        animTimer.add(animAdd);

        // Ground transition
        float groundVal = groundTimer.get();

        if (onGround) {
            groundVal *= 0.95F;
            groundVal += 0.08F;
        } else {
            groundVal -= 0.1F;
        }

        groundTimer.set(groundVal);

        // Flutter transition
        boolean flutterFlag =
                !onGround &&
                        (dragon.horizontalCollision ||
                                yD > -0.1F ||
                                speedEnt < speedMax);

        flutterTimer.add(flutterFlag ? 0.1F : -0.1F);

        // Walking transition
        boolean walkFlag =
                moveSpeed > 0.1F &&
                        !dragon.isInSittingPose();

        walkTimer.add(walkFlag ? 0.1F : -0.1F);

        // Sitting transition
        float sitVal = sitTimer.get();

        sitVal += dragon.isInSittingPose() ? 0.1F : -0.1F;
        sitVal *= 0.95F;

        sitTimer.set(sitVal);

        // Speed transition
        boolean speedFlag =
                speedEnt > speedMax ||
                        dragon.isNearGround();

        speedTimer.add(speedFlag ? 0.05F : -0.05F);

        // Body rotation trail
        double yawDiff = dragon.bodyYaw - prevRenderYawOffset;
        prevRenderYawOffset = dragon.bodyYaw;

        if (yawDiff < 180.0D && yawDiff > -180.0D) {
            yawAbs += yawDiff;
        }

        yTrail.update((float) dragon.getY());
        yawTrail.update((float) -yawAbs);
        pitchTrail.update(getModelPitch());
    }

    // The remaining animation methods are added in batch 2.
    protected void animHeadAndNeck(DragonModel model) {
        model.neck.setOrigin(0, 14, -8);
        model.neck.setAngles(0, 0, 0);

        float health = dragon.getHealthFraction();

        for (int i = 0; i < model.neckProxy.length; i++) {
            float vertMulti = (i + 1) / (float) model.neckProxy.length;

            float baseRotX = MathHelper.cos(i * 0.45F + animBase) * 0.15F;
            baseRotX *= MathHelper.clampedLerp(0.2F, 1.0F, flutter);
            baseRotX *= MathHelper.clampedLerp(1.0F, 0.2F, sit);

            float ofsRotX =
                    MathHelper.sin(vertMulti * (float) Math.PI * 0.9F) * 0.75F;

            model.neck.pitch = baseRotX;
            model.neck.pitch *= terpSmoothStep(1.0F, 0.5F, walk);
            model.neck.pitch += (1.0F - speed) * vertMulti;
            model.neck.pitch -=
                    MathHelper.clampedLerp(0, ofsRotX, ground * health);

            model.neck.yaw =
                    (float) Math.toRadians(lookYaw) * vertMulti * speed;

            float scale = MathHelper.clampedLerp(1.6F, 1.0F, vertMulti);
            model.neck.xScale = scale;
            model.neck.yScale = scale;
            model.neck.zScale = 0.6F;

            model.neckScale.visible = i % 2 != 0 || i == 0;

            model.neckProxy[i].update();

            float neckSize =
                    DragonModel.NECK_SIZE * model.neck.zScale - 1.4F;

            model.neck.originX -=
                    MathHelper.sin(model.neck.yaw)
                            * MathHelper.cos(model.neck.pitch) * neckSize;

            model.neck.originY +=
                    MathHelper.sin(model.neck.pitch) * neckSize;

            model.neck.originZ -=
                    MathHelper.cos(model.neck.yaw)
                            * MathHelper.cos(model.neck.pitch) * neckSize;
        }

        model.head.pitch =
                (float) Math.toRadians(lookPitch) + (1.0F - speed);

        model.head.yaw = model.neck.yaw;
        model.head.roll = model.neck.roll * 0.2F;

        model.head.setOrigin(
                model.neck.originX,
                model.neck.originY,
                model.neck.originZ
        );

        model.jaw.pitch = jaw * 0.75F;
        model.jaw.pitch +=
                (1.0F - MathHelper.sin(animBase)) * 0.1F * flutter;
    }

    protected void animWings(DragonModel model) {
        float animationSpeed = sit > 0.0F ? 0.6F : 1.0F;

        float a1 = animBase * animationSpeed * 0.35F;
        float a2 = animBase * animationSpeed * 0.5F;
        float a3 = animBase * animationSpeed * 0.75F;

        if (ground < 1.0F) {
            // Fluttering
            wingArmFlutter[0] =
                    0.125F - MathHelper.cos(animBase) * 0.2F;
            wingArmFlutter[1] = 0.25F;
            wingArmFlutter[2] =
                    (MathHelper.sin(animBase) + 0.125F) * 0.8F;

            wingForearmFlutter[0] = 0.0F;
            wingForearmFlutter[1] = -wingArmFlutter[1] * 2.0F;
            wingForearmFlutter[2] =
                    -(MathHelper.sin(animBase + 2.0F) + 0.5F) * 0.75F;

            // Gliding
            wingArmGlide[0] =
                    -0.25F
                            - MathHelper.cos(animBase * 2.0F)
                            * MathHelper.cos(animBase * 1.5F) * 0.04F;

            wingArmGlide[1] = 0.25F;
            wingArmGlide[2] =
                    0.35F + MathHelper.sin(animBase) * 0.05F;

            wingForearmGlide[0] = 0.0F;
            wingForearmGlide[1] = -wingArmGlide[1] * 2.0F;
            wingForearmGlide[2] =
                    -0.25F
                            + (MathHelper.sin(animBase + 2.0F) + 0.5F)
                            * 0.05F;
        }

        if (ground > 0.0F) {
            // Standing
            wingArmGround[0] = 0.0F;
            wingArmGround[1] =
                    1.4F - MathHelper.sin(a1) * MathHelper.sin(a2) * 0.02F;

            wingArmGround[2] =
                    0.8F + MathHelper.sin(a2) * MathHelper.sin(a3) * 0.05F;

            // Walking
            wingArmGround[1] +=
                    MathHelper.sin(moveTime * 0.5F) * 0.02F * walk;

            wingArmGround[2] +=
                    MathHelper.cos(moveTime * 0.5F) * 0.05F * walk;

            wingForearmGround[0] = 0.0F;
            wingForearmGround[1] = -wingArmGround[1] * 2.0F;
            wingForearmGround[2] = 0.0F;
        }

        slerpArrays(wingArmGlide, wingArmFlutter, wingArm, flutter);
        slerpArrays(
                wingForearmGlide,
                wingForearmFlutter,
                wingForearm,
                flutter
        );

        slerpArrays(wingArm, wingArmGround, wingArm, ground);
        slerpArrays(
                wingForearm,
                wingForearmGround,
                wingForearm,
                ground
        );

        mirrorRotate(
                model.wingArms[0],
                model.wingArms[1],
                wingArm[0],
                wingArm[1],
                wingArm[2]
        );

        mirrorRotate(
                model.wingForearms[0],
                model.wingForearms[1],
                wingForearm[0],
                wingForearm[1],
                wingForearm[2]
        );

        float[] yFold = {2.7F, 2.8F, 2.9F, 3.0F};
        float[] yUnfold = {0.1F, 0.9F, 1.7F, 2.5F};

        float rotX = 0.0F;
        float rotYOfs = MathHelper.sin(a1) * MathHelper.sin(a2) * 0.03F;
        float rotYMulti = 1.0F;

        for (int i = 0; i < model.wingFingers[0].length; i++) {
            rotX += 0.005F;

            mirrorRotate(
                    model.wingFingers[0][i],
                    model.wingFingers[1][i],
                    rotX,
                    terpSmoothStep(
                            yUnfold[i],
                            yFold[i] + rotYOfs * rotYMulti,
                            ground
                    ),
                    0.0F
            );

            rotYMulti -= 0.2F;
        }
    }

    protected void animTail(DragonModel model) {
        model.tail.setOrigin(0, 16, 62);
        model.tail.setAngles(0, 0, 0);

        float rotYStand = 0.0F;
        float rotXAir = 0.0F;
        float rotYAir = 0.0F;

        for (int i = 0; i < model.tailProxy.length; i++) {
            float vertMulti = (i + 1) / (float) model.tailProxy.length;

            float amp = 0.1F + i / (model.tailProxy.length * 2.0F);

            float rotXStand =
                    (i - model.tailProxy.length * 0.6F) * -amp * 0.4F;

            rotXStand +=
                    (MathHelper.sin(animBase * 0.2F)
                            * MathHelper.sin(animBase * 0.37F)
                            * 0.4F * amp - 0.1F) * (1.0F - sit);

            float rotXSit = rotXStand * 0.8F;

            rotYStand =
                    (rotYStand + MathHelper.sin(i * 0.45F + animBase * 0.5F))
                            * amp * 0.4F;

            float rotYSit =
                    MathHelper.sin(vertMulti * (float) Math.PI)
                            * (float) Math.PI * 1.2F - 0.5F;

            rotXAir -=
                    MathHelper.sin(i * 0.45F + animBase)
                            * 0.04F
                            * MathHelper.clampedLerp(0.3F, 1.0F, flutter);

            model.tail.pitch =
                    MathHelper.clampedLerp(rotXStand, rotXSit, sit);

            model.tail.yaw =
                    MathHelper.clampedLerp(rotYStand, rotYSit, sit);

            model.tail.pitch =
                    MathHelper.clampedLerp(rotXAir, model.tail.pitch, ground);

            model.tail.yaw =
                    MathHelper.clampedLerp(rotYAir, model.tail.yaw, ground);

            float angleLimit = 160.0F * vertMulti;

            float yawOfs = MathHelper.clamp(
                    yawTrail.get(partialTicks, 0, i + 1) * 2.0F,
                    -angleLimit,
                    angleLimit
            );

            float pitchOfs = MathHelper.clamp(
                    pitchTrail.get(partialTicks, 0, i + 1) * 2.0F,
                    -angleLimit,
                    angleLimit
            );

            model.tail.pitch += (float) Math.toRadians(pitchOfs);
            model.tail.pitch -= (1.0F - speed) * vertMulti * 2.0F;
            model.tail.yaw += (float) Math.toRadians(180.0F - yawOfs);

            if (model.tailHornRight != null
                    && model.tailHornLeft != null) {
                boolean atIndex =
                        i > model.tailProxy.length - 7
                                && i < model.tailProxy.length - 3;

                model.tailHornLeft.visible = atIndex;
                model.tailHornRight.visible = atIndex;
            }

            float scale =
                    MathHelper.clampedLerp(1.5F, 0.3F, vertMulti);

            model.tail.xScale = scale;
            model.tail.yScale = scale;
            model.tail.zScale = scale;

            model.tailProxy[i].update();

            float tailSize =
                    DragonModel.TAIL_SIZE * model.tail.zScale - 0.7F;

            model.tail.originY +=
                    MathHelper.sin(model.tail.pitch) * tailSize;

            model.tail.originZ -=
                    MathHelper.cos(model.tail.yaw)
                            * MathHelper.cos(model.tail.pitch) * tailSize;

            model.tail.originX -=
                    MathHelper.sin(model.tail.yaw)
                            * MathHelper.cos(model.tail.pitch) * tailSize;
        }
    }

    protected void animLegs(DragonModel model) {
        if (ground < 1.0F) {
            float footAirOfs = cycleOfs * 0.1F;
            float footAirX = 0.75F + cycleOfs * 0.1F;

            xAirAll[0][0] = 1.3F + footAirOfs;
            xAirAll[0][1] =
                    -(0.7F * speed + 0.1F + footAirOfs);
            xAirAll[0][2] = footAirX;
            xAirAll[0][3] = footAirX * 0.5F;

            xAirAll[1][0] = footAirOfs + 0.6F;
            xAirAll[1][1] = footAirOfs + 0.8F;
            xAirAll[1][2] = footAirX;
            xAirAll[1][3] = footAirX * 0.5F;
        }

        for (int i = 0; i < model.legs.length; i++) {
            var thigh = model.legs[i][0];
            var crus = model.legs[i][1];
            var foot = model.legs[i][2];
            var toe = model.legs[i][3];

            thigh.setOrigin(
                    thigh.originX,
                    thigh.originY,
                    i % 2 == 0 ? 4.0F : 46.0F
            );

            float[] xAir = xAirAll[i % 2];

            slerpArrays(
                    xGroundStand[i % 2],
                    xGroundSit[i % 2],
                    xGround,
                    sit
            );

            xGround[3] =
                    -(xGround[0] + xGround[1] + xGround[2]);

            if (walk > 0.0F) {
                splineArrays(
                        moveTime * 0.2F,
                        i > 1,
                        xGroundWalk2,
                        xGroundWalk[0][i % 2],
                        xGroundWalk[1][i % 2],
                        xGroundWalk[2][i % 2]
                );

                xGroundWalk2[3] -=
                        xGroundWalk2[0]
                                + xGroundWalk2[1]
                                + xGroundWalk2[2];

                slerpArrays(xGround, xGroundWalk2, xGround, walk);
            }

            float yAir = yAirAll[i % 2];

            float yGround = terpSmoothStep(
                    yGroundStand[i % 2],
                    yGroundSit[i % 2],
                    sit
            );

            yGround = terpSmoothStep(
                    yGround,
                    yGroundWalk[i % 2],
                    walk
            );

            thigh.yaw = terpSmoothStep(yAir, yGround, ground);
            thigh.pitch = terpSmoothStep(xAir[0], xGround[0], ground);
            crus.pitch = terpSmoothStep(xAir[1], xGround[1], ground);
            foot.pitch = terpSmoothStep(xAir[2], xGround[2], ground);
            toe.pitch = terpSmoothStep(xAir[3], xGround[3], ground);

            if (i > 1) {
                thigh.yaw *= -1.0F;
            }
        }
    }

    private static void mirrorRotate(
            net.minecraft.client.model.ModelPart right,
            net.minecraft.client.model.ModelPart left,
            float xRot,
            float yRot,
            float zRot
    ) {
        right.pitch = xRot;
        right.yaw = yRot;
        right.roll = zRot;

        left.pitch = xRot;
        left.yaw = -yRot;
        left.roll = -zRot;
    }

    private static void slerpArrays(
            float[] a,
            float[] b,
            float[] result,
            float x
    ) {
        if (a.length != b.length || b.length != result.length) {
            throw new IllegalArgumentException(
                    "Animation arrays must have equal lengths."
            );
        }

        if (x <= 0.0F) {
            System.arraycopy(a, 0, result, 0, a.length);
            return;
        }

        if (x >= 1.0F) {
            System.arraycopy(b, 0, result, 0, b.length);
            return;
        }

        for (int i = 0; i < result.length; i++) {
            result[i] = terpSmoothStep(a[i], b[i], x);
        }
    }

    private static void splineArrays(
            float x,
            boolean shift,
            float[] result,
            float[]... nodes
    ) {
        int i1 = (int) x % nodes.length;
        int i2 = (i1 + 1) % nodes.length;
        int i3 = (i1 + 2) % nodes.length;

        float[] a1 = nodes[i1];
        float[] a2 = nodes[i2];
        float[] a3 = nodes[i3];

        float xn = x % nodes.length - i1;

        if (shift) {
            terpCatmullRomSpline(xn, result, a2, a3, a1, a2);
        } else {
            terpCatmullRomSpline(xn, result, a1, a2, a3, a1);
        }
    }

    private static final float[][] CR = {
            {-0.5F, 1.5F, -1.5F, 0.5F},
            {1.0F, -2.5F, 2.0F, -0.5F},
            {-0.5F, 0.0F, 0.5F, 0.0F},
            {0.0F, 1.0F, 0.0F, 0.0F}
    };

    private static void terpCatmullRomSpline(
            float x,
            float[] result,
            float[]... knots
    ) {
        int nknots = knots.length;
        int nspans = nknots - 3;

        if (nspans < 1) {
            throw new IllegalArgumentException(
                    "Spline has too few knots."
            );
        }

        x = MathHelper.clamp(x, 0.0F, 0.9999F) * nspans;

        int span = (int) x;

        if (span >= nknots - 3) {
            span = nknots - 3;
        }

        x -= span;

        for (int i = 0; i < result.length; i++) {
            float knot0 = knots[span][i];
            float knot1 = knots[span + 1][i];
            float knot2 = knots[span + 2][i];
            float knot3 = knots[span + 3][i];

            float c3 =
                    CR[0][0] * knot0
                            + CR[0][1] * knot1
                            + CR[0][2] * knot2
                            + CR[0][3] * knot3;

            float c2 =
                    CR[1][0] * knot0
                            + CR[1][1] * knot1
                            + CR[1][2] * knot2
                            + CR[1][3] * knot3;

            float c1 =
                    CR[2][0] * knot0
                            + CR[2][1] * knot1
                            + CR[2][2] * knot2
                            + CR[2][3] * knot3;

            float c0 =
                    CR[3][0] * knot0
                            + CR[3][1] * knot1
                            + CR[3][2] * knot2
                            + CR[3][3] * knot3;

            result[i] = ((c3 * x + c2) * x + c1) * x + c0;
        }
    }

    public float getModelPitch() {
        return getModelPitch(partialTicks);
    }

    public float getModelPitch(float partialTicks) {
        float pitchMovingMax = 90.0F;

        float pitchMoving = MathHelper.clamp(
                yTrail.get(partialTicks, 5, 0) * 10.0F,
                -pitchMovingMax,
                pitchMovingMax
        );

        return terpSmoothStep(60.0F, pitchMoving, speed);
    }

    public float getModelOffsetX() {
        return 0.0F;
    }

    public float getModelOffsetY() {
        return 1.5F - sit * 0.6F;
    }

    public float getModelOffsetZ() {
        return -1.5F;
    }

    public void setOnGround(boolean onGround) {
        this.onGround = onGround;
    }

    public void setOpenJaw(boolean openJaw) {
        this.openJaw = openJaw;
    }

    private static float terpSmoothStep(float a, float b, float x) {
        if (x <= 0.0F) return a;
        if (x >= 1.0F) return b;

        x = x * x * (3.0F - 2.0F * x);
        return a * (1.0F - x) + b * x;
    }
}
