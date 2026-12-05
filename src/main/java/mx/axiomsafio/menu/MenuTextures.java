package mx.axiomsafio.menu;

import net.minecraft.util.Identifier;

public final class MenuTextures {
    private static Identifier gui(String name) {
        return Identifier.of("axiomsafio", "textures/gui/" + name + ".png");
    }

    public static final Identifier TITLE_BG = gui("title_bg");
    public static final Identifier TREE_BG = gui("tree_bg");
    public static final Identifier CANDY_PANEL = gui("candy_panel");
    public static final Identifier CANDY_PANEL_HOVER = gui("candy_panel_hover");
    public static final Identifier BTN_VOLVER = gui("btn_volver");
    public static final Identifier BTN_JUGAR = gui("btn_jugar");
    public static final Identifier BTN_OPCIONES = gui("btn_opciones");
    public static final Identifier BTN_SALIR = gui("btn_salir");
    public static final Identifier BTN_CREDITOS = gui("btn_creditos");
    public static final Identifier AXIOM = gui("axiom_banner");
    public static final Identifier GIFT = gui("gift");
    public static final Identifier TITLE = gui("title_text");
    public static final Identifier CAT = gui("logo_cat");
    public static final Identifier WING = gui("logo_wing");
    public static final Identifier CREDITS_PANEL = gui("credits_panel");
    public static final Identifier SPLASH = gui("splash_loading");
    public static final Identifier CONNECT = gui("connect_loading");

    private MenuTextures() {}
}
