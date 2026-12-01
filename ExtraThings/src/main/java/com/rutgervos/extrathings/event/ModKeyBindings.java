package com.rutgervos.extrathings.event;

import com.mojang.blaze3d.platform.InputConstants;
import com.rutgervos.extrathings.ExtraThings;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ExtraThings.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModKeyBindings {
    public static final String KEY_CATEGORY_EXTRATHINGS = "key.categories.extrathings";
    public static final String KEY_DRINK_POTION_POUCH = "key.extrathings.drink_potion_pouch";

    //Default key to 'V'
    public static final KeyMapping DRINK_POTION_KEY = new KeyMapping(
            KEY_DRINK_POTION_POUCH,
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_V,
            KEY_CATEGORY_EXTRATHINGS
    );

    @SubscribeEvent
    public static void registerKeyBindings(RegisterKeyMappingsEvent event) {
        event.register(DRINK_POTION_KEY);
    }
}