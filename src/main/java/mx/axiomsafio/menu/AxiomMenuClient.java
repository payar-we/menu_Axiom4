package mx.axiomsafio.menu;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.option.GameOptionsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.sound.SoundCategory;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class AxiomMenuClient implements ClientModInitializer {
    public static final String SERVER_IP = "axiomsafio.mcsh.gg";
    private static final SoundEvent DECK_THE_HALLS = SoundEvent.of(Identifier.of("axiomsafio", "deck_the_halls"));
    private static SoundInstance music;

    @Override
    public void onInitializeClient() {
        ClientLifecycleEvents.CLIENT_STARTED.register(AxiomMenuClient::addServer);

        // Música "Deck the Halls" en bucle en el menú principal, opciones y créditos.
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            Screen screen = client.currentScreen;
            boolean musicScreen = screen != null && (screen instanceof TitleScreen
                    || screen instanceof OptionsScreen
                    || screen instanceof GameOptionsScreen
                    || screen instanceof CreditsScreen
                    || screen.getClass().getSimpleName().equals("CreditsAndAttributionScreen"));
            // Respeta el control "Música" de Opciones: en 0 no suena nada.
            boolean musicAudible = client.options.getSoundVolume(SoundCategory.MUSIC) > 0.0f;
            if (musicScreen && musicAudible) {
                if (music == null || !client.getSoundManager().isPlaying(music)) {
                    client.getMusicTracker().stop();
                    music = PositionedSoundInstance.music(DECK_THE_HALLS);
                    client.getSoundManager().play(music);
                }
            } else if (music != null) {
                client.getSoundManager().stop(music);
                music = null;
            }
        });
    }

    private static void addServer(MinecraftClient client) {
        ServerList list = new ServerList(client);
        list.loadFile();
        boolean exists = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).address.equalsIgnoreCase(SERVER_IP)) {
                exists = true;
                break;
            }
        }
        if (!exists) {
            list.add(new ServerInfo("Axiom Studio", SERVER_IP, ServerInfo.ServerType.OTHER), false);
            list.saveFile();
        }
    }
}
