package com.rutgervos.extrathings.network.packet;

import com.rutgervos.extrathings.item.custom.PotionPouchItem;
import com.rutgervos.extrathings.item.inventory.PotionPouchInventory;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraftforge.event.network.CustomPayloadEvent;

public class DrinkPotionPouchC2SPacket {

    public DrinkPotionPouchC2SPacket() {}

    public DrinkPotionPouchC2SPacket(FriendlyByteBuf buf) {}

    public void encode(FriendlyByteBuf buf) {}

    public void handle(CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player == null) return;

        //Locate Potion Pouch in Player Inventory
        ItemStack pouchStack = ItemStack.EMPTY;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.getItem() instanceof PotionPouchItem) {
                pouchStack = stack;
                break;
            }
        }

        if (pouchStack.isEmpty()) return;

        //Load inventory contents
        PotionPouchInventory inventory = new PotionPouchInventory(pouchStack, 9);

        //Find first drinkable potion
        for (int i = 0; i < inventory.getSlots(); i++) {
            ItemStack potionStack = inventory.getStackInSlot(i);

            if (potionStack.is(Items.POTION)) {
                PotionContents contents = potionStack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);

                //Apply all potion effects (works with your custom rainbow Mixed Potions too!)
                for (MobEffectInstance effect : contents.getAllEffects()) {
                    player.addEffect(new MobEffectInstance(effect));
                }

                //Play drinking sound
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.GENERIC_DRINK, SoundSource.PLAYERS, 0.8F, 1.0F);

                //Consume potion and leave empty glass bottle in the pouch
                potionStack.shrink(1);
                if (potionStack.isEmpty()) {
                    inventory.setStackInSlot(i, new ItemStack(Items.GLASS_BOTTLE));
                } else {
                    player.getInventory().add(new ItemStack(Items.GLASS_BOTTLE));
                }

                break;
            }
        }
        context.setPacketHandled(true);
    }
}