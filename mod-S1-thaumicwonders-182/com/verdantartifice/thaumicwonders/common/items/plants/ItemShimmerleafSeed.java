// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.plants;

import net.minecraftforge.common.EnumPlantType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.item.ItemSeeds;

public class ItemShimmerleafSeed extends ItemSeeds
{
    public ItemShimmerleafSeed() {
        super(BlocksTW.SHIMMERLEAF_CROP, (Block)Blocks.field_150349_c);
        this.setRegistryName("thaumicwonders", "shimmerleaf_seed");
        this.func_77655_b("thaumicwonders." + this.getRegistryName().func_110623_a());
        this.func_77637_a(ThaumicWonders.CREATIVE_TAB);
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Plains;
    }
}
