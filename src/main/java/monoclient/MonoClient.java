package monoclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import monoclient.modules.TargetFinder;

public class MonoClient implements ClientModInitializer {

    public static final String NAME = "MonoClient";
    public static final String VERSION = "1.0.0";

    private final TargetFinder targetFinder = new TargetFinder();

    @Override
    public void onInitializeClient() {
        System.out.println("MonoClient Ice Blue Edition loaded!");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.world == null) return;

            if (client.getServer() == null) return;

            targetFinder.update();

            LivingEntity target = targetFinder.getTarget();

            if (target != null) {
                String distance = String.format(
                    java.util.Locale.ROOT,
                    "%.1f",
                    targetFinder.getDistance()
                );

                client.player.sendMessage(
                    Text.literal(
                        "§bMonoClient §f| §b" +
                        target.getName().getString() +
                        " §f| §b" + distance + "m"
                    ),
                    true
                );
            }
        });
    }
}