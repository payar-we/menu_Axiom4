package mx.axiomsafio.menu.mixin;

import mx.axiomsafio.menu.MenuTextures;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.client.gui.screen.option.GameOptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * En Opciones: fondo del árbol y todos los botones con estilo navideño (candy).
 * Los botones siguen siendo los de vanilla (clics y lógica), solo cambia cómo se dibujan.
 */
@Mixin(Screen.class)
public abstract class ScreenMixin {
    private static final float HOVER_SCALE = 1.12f;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void axiomsafio$render(DrawContext ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        Object self0 = this;
        boolean optionsFamily = self0 instanceof OptionsScreen
                || self0 instanceof GameOptionsScreen
                || self0 instanceof PackScreen
                || self0.getClass().getSimpleName().equals("CreditsAndAttributionScreen");
        if (!optionsFamily) {
            return;
        }
        Screen self = (Screen) (Object) this;
        ctx.drawTexture(MenuTextures.TREE_BG, 0, 0, self.width, self.height, 0, 0, 739, 415, 739, 415);
        for (Element e : self.children()) {
            if (e instanceof ButtonWidget w) {
                drawCandy(ctx, w, mouseX, mouseY);
            } else if (e instanceof SliderWidget w) {
                drawCandy(ctx, w, mouseX, mouseY);
            } else if (e instanceof Drawable d) {
                d.render(ctx, mouseX, mouseY, delta);
            }
        }
        ci.cancel();
    }

    /** Pantallas de conexión y de error al entrar al servidor: solo cambia el fondo; el texto y el botón siguen igual. */
    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void axiomsafio$renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        String name = this.getClass().getSimpleName();
        if (name.equals("ConnectScreen") || name.equals("DisconnectedScreen")) {
            Screen self = (Screen) (Object) this;
            ctx.drawTexture(MenuTextures.TREE_BG, 0, 0, self.width, self.height, 0, 0, 739, 415, 739, 415);
            ci.cancel();
        }
    }

    private static void drawCandy(DrawContext ctx, ClickableWidget w, int mouseX, int mouseY) {
        if (!w.visible) {
            return;
        }
        boolean hover = w.isHovered();
        float scale = hover ? HOVER_SCALE : 1.0f;
        float cx = w.getX() + w.getWidth() / 2f;
        float cy = w.getY() + w.getHeight() / 2f;
        ctx.getMatrices().push();
        ctx.getMatrices().translate(cx, cy, 0);
        ctx.getMatrices().scale(scale, scale, 1f);
        ctx.getMatrices().translate(-cx, -cy, 0);
        ctx.drawTexture(hover ? MenuTextures.CANDY_PANEL_HOVER : MenuTextures.CANDY_PANEL,
                w.getX(), w.getY(), w.getWidth(), w.getHeight(), 0, 0, 160, 48, 160, 48);
        int color = w.active ? 0xFFFFFF : 0xA0A0A0;
        ctx.drawCenteredTextWithShadow(MinecraftClient.getInstance().textRenderer, w.getMessage(),
                (int) cx, (int) (cy - 4), color);
        ctx.getMatrices().pop();
    }
}
