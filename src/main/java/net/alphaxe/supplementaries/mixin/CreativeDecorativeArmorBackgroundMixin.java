package net.alphaxe.supplementaries.mixin;

import net.alphaxe.supplementaries.inventory.DecorativeArmorSlots;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.ItemGroup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeInventoryScreen.class)
public abstract class CreativeDecorativeArmorBackgroundMixin
        extends HandledScreen<CreativeInventoryScreen.CreativeScreenHandler> {

    @Shadow
    private static ItemGroup selectedTab;

    protected CreativeDecorativeArmorBackgroundMixin() {
        super(null, null, null);
    }

    @Inject(method = "drawBackground", at = @At("RETURN"))
    private void supplementaries$drawCreativeDecorativeArmorBackground(
            DrawContext context,
            float delta,
            int mouseX,
            int mouseY,
            CallbackInfo ci
    ) {
        if (selectedTab == null ||
                selectedTab.getType() != ItemGroup.Type.INVENTORY) {
            return;
        }

        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                DecorativeArmorSlots.CREATIVE_BACKGROUND_TEXTURE,
                this.x + DecorativeArmorSlots.CREATIVE_BACKGROUND_X,
                this.y + DecorativeArmorSlots.CREATIVE_BACKGROUND_Y,
                0, 0,
                DecorativeArmorSlots.CREATIVE_BACKGROUND_WIDTH,
                DecorativeArmorSlots.CREATIVE_BACKGROUND_HEIGHT,
                DecorativeArmorSlots.CREATIVE_BACKGROUND_WIDTH,
                DecorativeArmorSlots.CREATIVE_BACKGROUND_HEIGHT
        );
    }
}