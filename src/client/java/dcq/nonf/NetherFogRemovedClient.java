package dcq.nonf;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.include.com.google.gson.Gson;
import org.spongepowered.include.com.google.gson.GsonBuilder;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class NetherFogRemovedClient implements ClientModInitializer {
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("dcq.fog_render.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static int mode = 0; private static KeyMapping key;
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("dcq", "fog_render"));
    @Override public void onInitializeClient() { load();
        key = KeyBindingHelper.registerKeyBinding(new KeyMapping("Fog Mode", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_DELETE,CATEGORY));
        ClientTickEvents.END_CLIENT_TICK.register(client -> { while (key.consumeClick()) {if(mode==2){mode=0;}else{mode=mode+1;}save();}});
    }
    public static void load() {
        try { if (!Files.exists(CONFIG_PATH)) { save(); return; }
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                mode = GSON.fromJson(reader, int.class);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
    public static void save() {
        try { Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {GSON.toJson(mode,int.class,writer);}
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}