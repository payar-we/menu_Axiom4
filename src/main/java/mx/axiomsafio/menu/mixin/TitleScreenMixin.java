package mx.axiomsafio.menu.mixin;

import mx.axiomsafio.menu.AxiomMenuClient;
import mx.axiomsafio.menu.CreditsScreen;
import mx.axiomsafio.menu.ImageButton;
import mx.axiomsafio.menu.MenuLayout;
import mx.axiomsafio.menu.MenuTextures;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
    /** Tamaño de los botones del menú principal respecto al diseño original. */
    private static final float BUTTON_SCALE = 0.9f;

    protected TitleScreenMixin() {
        super(Text.empty());
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void axiomsafio$init(CallbackInfo ci) {
        this.clearChildren();
        MinecraftClient client = MinecraftClient.getInstance();
        Screen self = this;

        ServerInfo server = new ServerInfo("Axiom Studio", AxiomMenuClient.SERVER_IP, ServerInfo.ServerType.OTHER);
        ServerAddress address = ServerAddress.parse(AxiomMenuClient.SERVER_IP);

        this.addDrawableChild(button(MenuLayout.JUGAR, MenuTextures.BTN_JUGAR,
                () -> ConnectScreen.connect(self, client, address, server, false, null)));
        this.addDrawableChild(button(MenuLayout.OPCIONES, MenuTextures.BTN_OPCIONES,
                () -> client.setScreen(new OptionsScreen(self, client.options))));
        this.addDrawableChild(button(MenuLayout.SALIR, MenuTextures.BTN_SALIR,
                client::scheduleStop));
        this.addDrawableChild(button(MenuLayout.CREDITOS, MenuTextures.BTN_CREDITOS,
                () -> client.setScreen(new CreditsScreen(self))));
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void axiomsafio$render(DrawContext ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ctx.drawTexture(MenuTextures.TITLE_BG, 0, 0, this.width, this.height, 0, 0, 1152, 648, 1152, 648);
        drawHi(ctx, MenuTextures.AXIOM, MenuLayout.AXIOM, 400, 55);
        drawAt(ctx, MenuTextures.GIFT, MenuLayout.GIFT);
        drawAt(ctx, MenuTextures.TITLE, MenuLayout.TITLE);
        drawHi(ctx, MenuTextures.CAT, MenuLayout.CAT, 84, 80);
        drawAt(ctx, MenuTextures.WING, MenuLayout.WING);

        for (Element e : this.children()) {
            if (e instanceof Drawable d) d.render(ctx, mouseX, mouseY, delta);
        }
        ci.cancel();
    }

    private float sx() { return this.width / (float) MenuLayout.BASE_W; }
    private float sy() { return this.height / (float) MenuLayout.BASE_H; }

    /** Dibuja una textura de alta resolución (texW x texH) ocupando el rectángulo del layout. */
    private void drawHi(DrawContext ctx, Identifier tex, int[] l, int texW, int texH) {
        int x = Math.round(l[0] * sx());
        int y = Math.round(l[1] * sy());
        int w = Math.round(l[2] * sx());
        int h = Math.round(l[3] * sy());
        ctx.drawTexture(tex, x, y, w, h, 0, 0, texW, texH, texW, texH);
    }

    private void drawAt(DrawContext ctx, Identifier tex, int[] l) {
        int x = Math.round(l[0] * sx());
        int y = Math.round(l[1] * sy());
        int w = Math.round(l[2] * sx());
        int h = Math.round(l[3] * sy());
        ctx.drawTexture(tex, x, y, w, h, 0, 0, l[2], l[3], l[2], l[3]);
    }

    private ImageButton button(int[] l, Identifier tex, Runnable action) {
        float w = l[2] * sx() * BUTTON_SCALE;
        float h = l[3] * sy() * BUTTON_SCALE;
        float cx = (l[0] + l[2] / 2f) * sx();
        float cy = (l[1] + l[3] / 2f) * sy();
        return new ImageButton(
                Math.round(cx - w / 2), Math.round(cy - h / 2),
                Math.round(w), Math.round(h),
                tex, l[2], l[3], action);
    }
}
