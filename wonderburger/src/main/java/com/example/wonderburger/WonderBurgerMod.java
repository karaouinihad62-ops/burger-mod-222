package com.example.wonderburger;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public class WonderBurgerMod implements ModInitializer {
    public static final String MOD_ID = "wonderburger";
    public static final Item WONDER_BURGER = new WonderBurgerItem(
        new Item.Settings()
            .group(ItemGroup.FOOD)
            .food(new FoodComponent.Builder().hunger(8).saturationModifier(1.2F).build())
            .maxCount(16)
    );

    @Override
    public void onInitialize() {
        Registry.register(Registry.ITEM, new Identifier(MOD_ID, "wonder_burger"), WONDER_BURGER);
    }
}
