// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.lens;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.block.Block;
import net.minecraft.item.crafting.FurnaceRecipes;
import vazkii.botania.api.mana.IManaBlock;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.common.item.lens.Lens;

public class LensSmelt extends Lens
{
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, boolean dead, final ItemStack stack) {
        final World world = entity.field_70170_p;
        final BlockPos collidePos = pos.func_178782_a();
        if (world.field_72995_K || collidePos == null) {
            return false;
        }
        final IBlockState state = world.func_180495_p(collidePos);
        final Block block = state.func_177230_c();
        final int harvestLevel = ConfigHandler.harvestLevelBore;
        final TileEntity tile = world.func_175625_s(collidePos);
        final float hardness = state.func_185887_b(world, collidePos);
        final int neededHarvestLevel = block.getHarvestLevel(state);
        final int mana = burst.getMana();
        final BlockPos source = burst.getBurstSourceBlockPos();
        if (!source.equals((Object)pos.func_178782_a()) && !(tile instanceof IManaBlock) && neededHarvestLevel <= harvestLevel && hardness != -1.0f && hardness < 50.0f && (burst.isFake() || mana >= 24)) {
            if (!burst.hasAlreadyCollidedAt(collidePos) && !burst.isFake()) {
                final ItemStack itemstack = FurnaceRecipes.func_77602_a().func_151395_a(new ItemStack(block)).func_77946_l();
                if (!itemstack.func_190926_b()) {
                    if (!entity.field_70170_p.field_72995_K) {
                        final float xp = FurnaceRecipes.func_77602_a().func_151398_b(itemstack);
                        if (xp >= 1.0f) {
                            entity.field_70170_p.func_180495_p(pos.func_178782_a()).func_177230_c().func_180637_b(entity.field_70170_p, pos.func_178782_a(), (int)xp);
                        }
                        entity.field_70170_p.func_175655_b(pos.func_178782_a(), false);
                        entity.func_70099_a(itemstack, 0.0f);
                    }
                    else if (ConfigHandler.blockBreakParticles) {
                        world.func_175718_b(2001, collidePos, Block.func_176210_f(state));
                        for (int i = 0; i < 3; ++i) {
                            entity.field_70170_p.func_175688_a(EnumParticleTypes.FLAME, pos.func_178782_a().func_177958_n() + Math.random() - 0.5, pos.func_178782_a().func_177956_o() + Math.random() - 0.5, pos.func_178782_a().func_177952_p() + Math.random() - 0.5, 0.0, 0.0, 0.0, new int[0]);
                        }
                    }
                    burst.setMana(mana - 40);
                }
            }
            dead = false;
        }
        return dead;
    }
}
