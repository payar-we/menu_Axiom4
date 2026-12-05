package mx.axiomsafio.menu;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

/** Botón que dibuja una imagen y crece un poco cuando el mouse está encima. */
public class ImageButton extends PressableWidget {
    private static final float HOVER_SCALE = 1.12f;

    private final Identifier texture;
    private final int texW;
    private final int texH;
    private final Runnable action;

    public ImageButton(int x, int y, int w, int h, Identifier texture, int texW, int texH, Runnable action) {
        super(x, y, w, h, Text.empty());
        this.texture = texture;
        this.texW = texW;
        this.texH = texH;
        this.action = action;
    }

    @Override
    public void onPress() {
        action.run();
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {
    }

    @Override
    protected void renderWidget(DrawContext context, int mouseX, int mouseY, float delta) {
        boolean hover = this.isHovered();
        float scale = hover ? HOVER_SCALE : 1.0f;
        float cx = getX() + getWidth() / 2f;
        float cy = getY() + getHeight() / 2f;
        context.getMatrices().push();
        context.getMatrices().translate(cx, cy, 0);
        context.getMatrices().scale(scale, scale, 1f);
        context.getMatrices().translate(-cx, -cy, 0);
        context.drawTexture(texture, getX(), getY(), getWidth(), getHeight(), 0, 0, texW, texH, texW, texH);
        context.getMatrices().pop();
    }
}
