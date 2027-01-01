package net.alphaxe.supplementaries.entity.renderer.state;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;

public class ToretoiseRenderState extends LivingEntityRenderState {

    public int oreType;
    public int angeryTicks;
    public float interpolatedAngeryTicks;
    public int rideTime;
    public boolean hasOre;
    public float slamAnimationProgress;
}