package mx.axiomsafio.menu.mixin;

import mx.axiomsafio.menu.ImageButton;
import mx.axiomsafio.menu.MenuTextures;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Menú de pausa (Esc): solo tres botones navideños.
 * VOLVER AL JUEGO (estilo JUGAR), OPCIONES (estilo OPCIONES), DESCONECTARSE (estilo CRÉDITOS, al menú principal).
 */
@Mixin(targets = "net.minecraft.client.gui.screen.GameMenuScreen")
public abstract class GameMenuScreenMixin extends Screen {
    private static final float SCALE = 0.75f;

    protected GameMenuScreenMixin() {
        super(Text.empty());
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void axiomsafio$init(CallbackInfo ci) {
        this.clearChildren();
        MinecraftClient client = MinecraftClient.getInstance();
        Screen self = this;

        int cx = this.width / 2;
        int y = (int) (this.height * 0.28f);
        int gap = 16;

        int w1 = Math.round(283 * SCALE), h1 = Math.round(80 * SCALE);
        this.addDrawableChild(new ImageButton(cx - w1 / 2, y, w1, h1,
                MenuTextures.BTN_JUGAR, 283, 80,
                () -> client.setScreen(null)));
        y += h1 + gap;

        int w2 = Math.round(421 * SCALE), h2 = Math.round(80 * SCALE);
        this.addDrawableChild(new ImageButton(cx - w2 / 2, y, w2, h2,
                MenuTextures.BTN_OPCIONES, 421, 80,
                () -> client.setScreen(new OptionsScreen(self, client.options))));
        y += h2 + gap;

        int w3 = Math.round(224 * SCALE), h3 = Math.round(56 * SCALE);
        this.addDrawableChild(new ImageButton(cx - w3 / 2, y, w3, h3,
                MenuTextures.BTN_CREDITOS, 224, 56,
                () -> client.disconnect(new TitleScreen())));
    }
}
