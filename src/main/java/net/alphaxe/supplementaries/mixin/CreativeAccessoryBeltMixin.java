
package net.alphaxe.supplementaries.mixin;

import dev.emi.trinkets.CreativeTrinketSlot;
import dev.emi.trinkets.TrinketSlot;
import dev.emi.trinkets.api.SlotType;
import dev.emi.trinkets.api.TrinketInventory;
import net.alphaxe.supplementaries.Supplementaries;
import net.alphaxe.supplementaries.client.cosmetic.CosmeticVisibilityManager;
import net.alphaxe.supplementaries.client.cosmetic.CreativeAccessoryBeltPositions;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.item.ItemGroup;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreativeInventoryScreen.class)
public abstract class CreativeAccessoryBeltMixin {

    private static final int BUTTON_SIZE = 16;

    private static final int BUTTON_OFFSET_X = -1;
    private static final int BUTTON_OFFSET_Y = 1;

    private static final Identifier EYE_TEXTURE =
            Identifier.of(Supplementaries.MOD_ID,
                    "textures/gui/cosmetic/eye.png");

    private static final Identifier EYE_HIDDEN_TEXTURE =
            Identifier.of(Supplementaries.MOD_ID,
                    "textures/gui/cosmetic/eye_hidden.png");

    private void supplementaries$drawCreativeVisibilityButtons(
            DrawContext context
    ) {
        CreativeInventoryScreen screen =
                (CreativeInventoryScreen) (Object) this;

        if (!screen.isInventoryTabSelected()) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        HandledScreenAccessor accessor = (HandledScreenAccessor) this;

        for (Slot slot : accessor.supplementaries$getHandler().slots) {
            if (!(slot instanceof CreativeTrinketSlot)) continue;
            if (!(slot instanceof TrinketSlot)) continue;
            if (!(slot.inventory instanceof TrinketInventory inventory)) continue;
            if (!CreativeAccessoryBeltPositions.isVisible(slot)) continue;

            SlotType type = inventory.getSlotType();

            var key = new CosmeticVisibilityManager.SlotKey(
                    type.getGroup(),
                    type.getName(),
                    slot.getIndex()
            );

            boolean hidden = CosmeticVisibilityManager.isHidden(
                    client.player.getUuid(), key
            );

            Identifier texture = hidden
                    ? EYE_HIDDEN_TEXTURE
                    : EYE_TEXTURE;

            context.drawTexture(
                    RenderPipelines.GUI_TEXTURED,
                    texture,
                    accessor.supplementaries$getX()
                            + slot.x + 16 - BUTTON_SIZE / 2
                            + BUTTON_OFFSET_X,
                    accessor.supplementaries$getY()
                            + slot.y - BUTTON_SIZE / 2
                            + BUTTON_OFFSET_Y,
                    0, 0,
                    BUTTON_SIZE, BUTTON_SIZE,
                    16, 16
            );
        }
    }

    @Inject(
            method = "isClickOutsideBounds",
            at = @At("HEAD"),
            cancellable = true
    )
    private void supplementaries$allowCreativeBeltClicks(
            double mouseX,
            double mouseY,
            int left,
            int top,
            CallbackInfoReturnable<Boolean> cir
    ) {
        CreativeInventoryScreen screen =
                (CreativeInventoryScreen) (Object) this;

        if (!screen.isInventoryTabSelected()) return;

        HandledScreenAccessor accessor = (HandledScreenAccessor) this;

        double localX = mouseX - accessor.supplementaries$getX();
        double localY = mouseY - accessor.supplementaries$getY();

        boolean insideBelt =
                localX >= CreativeAccessoryBeltPositions.BELT_X
                        && localX < CreativeAccessoryBeltPositions.BELT_X + 18
                        && localY >= CreativeAccessoryBeltPositions.SLOT_START_Y - 2
                        && localY < CreativeAccessoryBeltPositions.SLOT_START_Y
                        + CreativeAccessoryBeltPositions.VIEWPORT_HEIGHT;

        boolean insideScrollArea =
                CreativeAccessoryBeltPositions.isInsideScrollArea(
                        localX, localY
                );

        boolean insideGui =
                CreativeAccessoryBeltPositions.isInsideGuiArea(
                        localX, localY
                );

        if (insideBelt || insideScrollArea || insideGui) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "setSelectedTab", at = @At("TAIL"))
    private void supplementaries$layoutCreativeBelt(
            ItemGroup group,
            CallbackInfo ci
    ) {
        if (group.getType() != ItemGroup.Type.INVENTORY) return;

        CreativeInventoryScreen screen =
                (CreativeInventoryScreen) (Object) this;

        CreativeAccessoryBeltPositions.layout(
                screen.getScreenHandler()
        );
    }

    // Draw background after the vanilla creative inventory texture.
    @Inject(method = "drawBackground", at = @At("HEAD"))
    private void supplementaries$drawCreativeScrollBackground(
            DrawContext context,
            float delta,
            int mouseX,
            int mouseY,
            CallbackInfo ci
    ) {
        HandledScreenAccessor accessor = (HandledScreenAccessor) this;
        CreativeInventoryScreen screen =
                (CreativeInventoryScreen) (Object) this;

        if (!screen.isInventoryTabSelected()) return;

        if (CreativeAccessoryBeltPositions.getTotalSlots(
                accessor.supplementaries$getHandler()
        ) <= 0) return;

        CreativeAccessoryBeltPositions.drawScrollBackground(
                context,
                accessor.supplementaries$getX(),
                accessor.supplementaries$getY()
        );
    }
    /**

    // Draw slider above slots and buttons.
    @Inject(method = "render", at = @At("TAIL"))
    private void supplementaries$drawCreativeScroller(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta,
            CallbackInfo ci
    ) {
        HandledScreenAccessor accessor = (HandledScreenAccessor) this;

        CreativeInventoryScreen screen =
                (CreativeInventoryScreen) (Object) this;

        if (!screen.isInventoryTabSelected()) return;

        if (CreativeAccessoryBeltPositions.getTotalSlots(
                accessor.supplementaries$getHandler()
        ) <= 0) return;

        CreativeAccessoryBeltPositions.drawScroller(
                context,
                accessor.supplementaries$getHandler(),
                accessor.supplementaries$getX(),
                accessor.supplementaries$getY()
        );
        supplementaries$drawCreativeVisibilityButtons(context);
    }
    **/
}
