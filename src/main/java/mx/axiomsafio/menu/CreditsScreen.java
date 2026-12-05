package mx.axiomsafio.menu;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/** Menú de créditos: fondo del árbol, panel de madera con nieve/luces y botón VOLVER estilo candy. */
public class CreditsScreen extends Screen {
    private final Screen parent;

    public CreditsScreen(Screen parent) {
        super(Text.literal("Créditos"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int bw = 193, bh = 40;
        this.addDrawableChild(new ImageButton(
                this.width / 2 - bw / 2, this.height - bh - 14, bw, bh,
                MenuTextures.BTN_VOLVER, bw, bh,
                () -> MinecraftClient.getInstance().setScreen(parent)));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.drawTexture(MenuTextures.TREE_BG, 0, 0, this.width, this.height, 0, 0, 739, 415, 739, 415);

        int ph = Math.min((int) (this.height * 0.9f), 520);
        int pw = ph * 580 / 544;
        int px = (this.width - pw) / 2;
        int py = (this.height - ph) / 2 - 10;
        ctx.drawTexture(MenuTextures.CREDITS_PANEL, px, py, pw, ph, 0, 0, 580, 544, 580, 544);

        for (Element e : this.children()) {
            if (e instanceof Drawable d) d.render(ctx, mouseX, mouseY, delta);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
