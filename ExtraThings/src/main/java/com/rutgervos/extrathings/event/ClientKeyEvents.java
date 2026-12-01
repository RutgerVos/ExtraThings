package com.rutgervos.extrathings.event;

import com.rutgervos.extrathings.ExtraThings;
import com.rutgervos.extrathings.network.ModMessages;
import com.rutgervos.extrathings.network.packet.DrinkPotionPouchC2SPacket;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ExtraThings.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientKeyEvents {

    @SubscribeEvent
    public static void onKeyInput(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && Minecraft.getInstance().player != null) {
            while (ModKeyBindings.DRINK_POTION_KEY.consumeClick()) {
                //Send packet to server when key is tapped
                ModMessages.sendToServer(new DrinkPotionPouchC2SPacket());
            }
        }
    }
}