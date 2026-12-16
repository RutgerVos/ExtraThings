package com.rutgervos.extrathings.datagen;

import java.util.concurrent.CompletableFuture;

import com.rutgervos.extrathings.ExtraThings;
import com.rutgervos.extrathings.item.ModItems;
import com.rutgervos.extrathings.loot.AddItemModifier;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;

public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {

      public ModGlobalLootModifiersProvider(PackOutput output, CompletableFuture<Provider> registries) {
        super(output, ExtraThings.MODID, registries);
    }
    @Override
    protected void start(HolderLookup.Provider registries) {

        add("butter_from_cow", new AddItemModifier(new LootItemCondition[] {
                new LootTableIdCondition.Builder(ResourceLocation.parse("entities/cow")).build(), 
                LootItemRandomChanceCondition.randomChance(0.65f).build()}, ModItems.BUTTER.get()));
                add("strawberry_seeds_from_grass", new AddItemModifier(new LootItemCondition[] {
                    new LootTableIdCondition.Builder(ResourceLocation.parse("blocks/short_grass")).build(), 
                    LootItemRandomChanceCondition.randomChance(0.65f).build()}, ModItems.STRAWBERRY_SEEDS.get()));
        add("corrosive_powder_from_zombie", new AddItemModifier(new LootItemCondition[] {
                new LootTableIdCondition.Builder(ResourceLocation.parse("entities/zombie")).build(), 
                LootItemRandomChanceCondition.randomChance(0.85f).build()}, ModItems.CORROSIVE_POWDER.get()));
        add("heart_container_from_wither", new AddItemModifier(new LootItemCondition[] {
                new LootTableIdCondition.Builder(ResourceLocation.parse("entities/wither")).build(), 
                LootItemRandomChanceCondition.randomChance(1.0f).build()}, ModItems.HEART_CONTAINER.get()));
        add("extra_fuel_from_wither_skeleton", new AddItemModifier(new LootItemCondition[] {
                new LootTableIdCondition.Builder(ResourceLocation.parse("entities/wither_skeleton")).build(), 
                LootItemRandomChanceCondition.randomChance(0.20f).build()}, ModItems.EXTRA_FUEL.get()));
        add("recall_stone_from_warden", new AddItemModifier(new LootItemCondition[] {
                new LootTableIdCondition.Builder(ResourceLocation.parse("entities/warden")).build(), 
                LootItemRandomChanceCondition.randomChance(0.80f).build()}, ModItems.RECALL_STONE.get()));

                add("ore_detector_from_jungle_temple", new AddItemModifier(new LootItemCondition[] {
                    new LootTableIdCondition.Builder(ResourceLocation.parse("chests/jungle_temple")).build() }, ModItems.ORE_DETECTOR.get()));
                add("decool14_armor_trim_smithing_template_from_jungle_temple", new AddItemModifier(new LootItemCondition[] {
                    new LootTableIdCondition.Builder(ResourceLocation.parse("chests/jungle_temple")).build() }, ModItems.DECOOL14_SMITHING_TEMPLATE.get()));
                add("decool14_armor_trim_smithing_template_from_desert_temple", new AddItemModifier(new LootItemCondition[] {
                    new LootTableIdCondition.Builder(ResourceLocation.parse("chests/desert_temple")).build() }, ModItems.DECOOL14_SMITHING_TEMPLATE.get()));
                add("portable_ender_chest_from_end_city", new AddItemModifier(new LootItemCondition[] {
                    new LootTableIdCondition.Builder(ResourceLocation.parse("chests/end_city")).build() }, ModItems.PORTABLE_ENDER_CHEST.get()));
    
    }

}
