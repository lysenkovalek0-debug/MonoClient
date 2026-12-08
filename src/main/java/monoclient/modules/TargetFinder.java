package monoclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

public class TargetFinder {

    private LivingEntity target;

    public void update() {
        MinecraftClient mc = MinecraftClient.getInstance();

        if (mc.world == null || mc.player == null ||
            mc.getServer() == null) {
            target = null;
            return;
        }

        target = mc.world.getEntitiesByClass(
            LivingEntity.class,
            mc.player.getBoundingBox().expand(6.0),
            entity ->
                entity != mc.player &&
                entity.isAlive() &&
                !(entity instanceof PlayerEntity) &&
                mc.player.canSee(entity)
        ).stream()
         .min((a, b) -> Double.compare(
             mc.player.squaredDistanceTo(a),
             mc.player.squaredDistanceTo(b)
         ))
         .orElse(null);
    }

    public LivingEntity getTarget() {
        return target;
    }

    public double getDistance() {
        MinecraftClient mc = MinecraftClient.getInstance();

        if (target == null || mc.player == null) {
            return -1;
        }

        return mc.player.distanceTo(target);
    }
}