package com.example.wonderburger;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class WonderBurgerItem extends Item {
    public WonderBurgerItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        ItemStack result = super.finishUsing(stack, world, user);
        if (user instanceof PlayerEntity) {
            PlayerEntity player = (PlayerEntity) user;
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 20 * 25, 1));
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST, 20 * 18, 1));
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.LUCK, 20 * 45, 0));
            world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_PLAYER_LEVELUP,
                SoundCategory.PLAYERS, 0.85F, 1.35F);
            if (world.isClient) {
                for (int i = 0; i < 14; i++) {
                    double angle = (Math.PI * 2.0D * i) / 14.0D;
                    double x = player.getX() + Math.cos(angle) * 0.8D;
                    double z = player.getZ() + Math.sin(angle) * 0.8D;
                    world.addParticle(ParticleTypes.HAPPY_VILLAGER, x, player.getY() + 1.0D, z,
                        0.0D, 0.08D, 0.0D);
                }
            }
        }
        return result;
    }
}
