package mx.axiomsafio.menu.mixin;

import mx.axiomsafio.menu.MenuTextures;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Pantalla "Loading terrain..." al entrar a un servidor.
 * Igual que la de carga: se dibuja al final del render sin cancelar la lógica original.
 */
@Mixin(DownloadingTerrainScreen.class)
public abstract class DownloadingTerrainScreenMixin {
    @Inject(method = "render", at = @At("RETURN"))
    private void axiomsafio$render(DrawContext ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ctx.drawTexture(MenuTextures.CONNECT, 0, 0, ctx.getScaledWindowWidth(), ctx.getScaledWindowHeight(),
                0, 0, 739, 415, 739, 415);
    }
}
