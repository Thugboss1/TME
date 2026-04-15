// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.block;

import me.paulf.wings.util.Util;
import me.paulf.wings.util.HarvestClass;
import me.paulf.wings.util.HarvestLevel;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import java.util.function.Supplier;
import net.minecraft.block.Block;

public final class BlockWingsOre extends Block
{
    private final Supplier<Item> drop;
    private final int minExp;
    private final int maxExp;
    
    private BlockWingsOre(final Supplier<Item> drop, final int minExp, final int maxExp) {
        super(Material.field_151576_e);
        this.drop = drop;
        this.minExp = minExp;
        this.maxExp = maxExp;
    }
    
    public int func_149679_a(final int fortune, final Random rng) {
        return (fortune > 0) ? (this.func_149745_a(rng) * Math.max(rng.nextInt(fortune + 2), 1)) : this.func_149745_a(rng);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rng, final int fortune) {
        return this.drop.get();
    }
    
    public int getExpDrop(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int fortune) {
        return MathHelper.func_76136_a((world instanceof World) ? ((World)world).field_73012_v : new Random(), this.minExp, this.maxExp);
    }
    
    public static BlockWingsOre create(final Supplier<Item> drop, final int minExp, final int maxExp, final HarvestLevel harvestLevel) {
        final BlockWingsOre block = new BlockWingsOre(drop, minExp, maxExp);
        block.func_149711_c(3.0f);
        block.func_149752_b(5.0f);
        Util.setHarvestLevel(block, HarvestClass.PICKAXE, harvestLevel);
        return block;
    }
}
