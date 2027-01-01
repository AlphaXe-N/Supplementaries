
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
    }

    protected void animWings(DragonModel model) {
    }

    protected void animTail(DragonModel model) {
    }

    protected void animLegs(DragonModel model) {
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
