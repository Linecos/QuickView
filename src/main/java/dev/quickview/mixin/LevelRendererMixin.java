package dev.quickview.mixin;

import dev.quickview.QuickViewManager;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {

    //? if <26.2 {
    //? if >=1.21.10 {
    @ModifyVariable(method = "cullTerrain", at = @At("HEAD"), argsOnly = true, index = 3)
    private boolean quickview$treatViewAsSpectator(boolean spectator) {
        return spectator || QuickViewManager.getInstance().isNativeViewActive();
    }
    //?} else {
    @ModifyVariable(method = "setupRender", at = @At("HEAD"), argsOnly = true, index = 4)
    private boolean quickview$treatViewAsSpectator(boolean spectator) {
        return spectator || QuickViewManager.getInstance().isNativeViewActive();
    }
    //?}
    //?}
}
