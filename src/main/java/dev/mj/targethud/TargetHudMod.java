package dev.mj.targethud;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.EntityHitResult;

public class TargetHudMod implements ClientModInitializer {
    private LivingEntity last;
    private int ttl;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
    }

    private void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) {
            last = null;
            ttl = 0;
            return;
        }
        if (mc.crosshairTarget instanceof EntityHitResult res
                && res.getEntity() instanceof LivingEntity le && le.isAlive()) {
            last = le;
            ttl = 100;
        } else if (ttl > 0) {
            ttl--;
        }
        if (last != null && ttl > 0 && last.isAlive()) {
            float hearts = last.getHealth() / 2f;
            float maxHearts = last.getMaxHealth() / 2f;
            String text = last.getName().getString()
                    + "  HP " + String.format("%.1f", hearts)
                    + "/" + String.format("%.0f", maxHearts);
            mc.inGameHud.setOverlayMessage(Text.literal(text), false);
        }
    }
}
