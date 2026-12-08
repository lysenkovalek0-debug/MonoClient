
package monoclient;

import monoclient.modules.TargetFinder;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;

import org.lwjgl.glfw.GLFW;

public class MonoClient implements ClientModInitializer {

    public static final String NAME = "MonoClient";
    public static final String VERSION = "1.0.0";

    private final TargetFinder targetFinder = new TargetFinder();

    private boolean enabled = false;
    private KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {

        toggleKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.monoclient.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                "category.monoclient"
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            while (toggleKey.wasPressed()) {
                enabled = !enabled;

                if (client.player != null) {
                    client.player.sendMessage(
                        Text.literal("§bMonoClient §f| " +
                            (enabled ? "§aON" : "§cOFF")),
                        true
                    );
                }
            }

            if (!enabled || client.player == null ||
                client.world == null || client.getServer() == null) {
                return;
            }

            targetFinder.update();

            if (targetFinder.getTarget() != null) {
                client.player.sendMessage(
                    Text.literal(
                        "§bTarget: §f" +
                        targetFinder.getTarget().getName().getString() +
                        " §b| §f" +
                        String.format(
                            java.util.Locale.ROOT,
                            "%.1f",
                            targetFinder.getDistance()
                        ) + "m"
                    ),
                    true
                );
            }
        });
    }
}
