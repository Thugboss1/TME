// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.misc;

import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockPrimordialAccretionChamber;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thaumcraft.api.blocks.BlocksTC;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.verdantartifice.thaumicwonders.common.tiles.misc.TilePrimordialAccretionChamberPlaceholder;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockTileTW;

public class BlockPrimordialAccretionChamberPlaceholder extends BlockTileTW<TilePrimordialAccretionChamberPlaceholder>
{
    public BlockPrimordialAccretionChamberPlaceholder(final String name) {
        super(Material.field_151573_f, TilePrimordialAccretionChamberPlaceholder.class, name);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149647_a((CreativeTabs)null);
    }
    
    protected boolean func_149700_E() {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        if (state.func_177230_c() == BlocksTW.PLACEHOLDER_THAUMIUM_BLOCK) {
            return Item.func_150898_a(BlocksTC.metalBlockThaumium);
        }
        if (state.func_177230_c() == BlocksTW.PLACEHOLDER_VOID_METAL_BLOCK) {
            return Item.func_150898_a(BlocksTC.metalBlockVoid);
        }
        if (state.func_177230_c() == BlocksTW.PLACEHOLDER_ADV_ALCH_CONSTRUCT) {
            return Item.func_150898_a(BlocksTC.metalAlchemicalAdvanced);
        }
        return Item.func_150899_d(0);
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    @Override
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        if ((state.func_177230_c() == BlocksTW.PLACEHOLDER_THAUMIUM_BLOCK || state.func_177230_c() == BlocksTW.PLACEHOLDER_VOID_METAL_BLOCK || state.func_177230_c() == BlocksTW.PLACEHOLDER_ADV_ALCH_CONSTRUCT) && !BlockPrimordialAccretionChamber.ignoreDestroy && !worldIn.field_72995_K) {
            this.destroyAccretor(worldIn, pos);
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    private void destroyAccretor(final World worldIn, final BlockPos pos) {
        for (int i = -1; i <= 1; ++i) {
            for (int j = -1; j <= 1; ++j) {
                for (int k = -1; k <= 1; ++k) {
                    final BlockPos targetPos = pos.func_177982_a(i, j, k);
                    final IBlockState targetState = worldIn.func_180495_p(targetPos);
                    if (targetState.func_177230_c() == BlocksTW.PRIMORDIAL_ACCRETION_CHAMBER) {
                        BlockPrimordialAccretionChamber.destroyChamber(worldIn, targetPos, targetState, pos);
                        return;
                    }
                }
            }
        }
    }
}
