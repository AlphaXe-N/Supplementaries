
package net.alphaxe.supplementaries.entity.renderer.state;

import net.alphaxe.supplementaries.client.DragonAnimator;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

public class DragonRenderState extends LivingEntityRenderState {

    public DragonAnimator animator;

    public Identifier texture;
    public Identifier glowTexture;
    public Identifier saddleTexture;

    public float ageScale = 1.0F;

    public boolean saddled;
    public boolean dying;
}
