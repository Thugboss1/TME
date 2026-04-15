// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.quartz;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.common.block.ModFluffBlocks;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import vazkii.botania.common.block.decor.slabs.BlockModSlab;

public class BlockSpecialQuartzSlab extends BlockModSlab
{
    final Block source;
    
    public BlockSpecialQuartzSlab(final Block source, final boolean par2) {
        super(par2, Material.field_151576_e, "quartzSlab" + ((BlockSpecialQuartz)source).type + (par2 ? "Full" : "Half"));
        this.func_149711_c(0.8f);
        this.func_149752_b(10.0f);
        this.source = source;
    }
    
    @Override
    public BlockSlab getFullBlock() {
        if (this.source == ModFluffBlocks.darkQuartz) {
            return (BlockSlab)ModFluffBlocks.darkQuartzSlabFull;
        }
        if (this.source == ModFluffBlocks.manaQuartz) {
            return (BlockSlab)ModFluffBlocks.manaQuartzSlabFull;
        }
        if (this.source == ModFluffBlocks.blazeQuartz) {
            return (BlockSlab)ModFluffBlocks.blazeQuartzSlabFull;
        }
        if (this.source == ModFluffBlocks.lavenderQuartz) {
            return (BlockSlab)ModFluffBlocks.lavenderQuartzSlabFull;
        }
        if (this.source == ModFluffBlocks.redQuartz) {
            return (BlockSlab)ModFluffBlocks.redQuartzSlabFull;
        }
        if (this.source == ModFluffBlocks.elfQuartz) {
            return (BlockSlab)ModFluffBlocks.elfQuartzSlabFull;
        }
        if (this.source == ModFluffBlocks.sunnyQuartz) {
            return (BlockSlab)ModFluffBlocks.sunnyQuartzSlabFull;
        }
        return this;
    }
    
    @Override
    public BlockSlab getSingleBlock() {
        if (this.source == ModFluffBlocks.darkQuartz) {
            return (BlockSlab)ModFluffBlocks.darkQuartzSlab;
        }
        if (this.source == ModFluffBlocks.manaQuartz) {
            return (BlockSlab)ModFluffBlocks.manaQuartzSlab;
        }
        if (this.source == ModFluffBlocks.blazeQuartz) {
            return (BlockSlab)ModFluffBlocks.blazeQuartzSlab;
        }
        if (this.source == ModFluffBlocks.lavenderQuartz) {
            return (BlockSlab)ModFluffBlocks.lavenderQuartzSlab;
        }
        if (this.source == ModFluffBlocks.redQuartz) {
            return (BlockSlab)ModFluffBlocks.redQuartzSlab;
        }
        if (this.source == ModFluffBlocks.elfQuartz) {
            return (BlockSlab)ModFluffBlocks.elfQuartzSlab;
        }
        if (this.source == ModFluffBlocks.sunnyQuartz) {
            return (BlockSlab)ModFluffBlocks.sunnyQuartzSlab;
        }
        return this;
    }
    
    @Nonnull
    @Override
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this.getSingleBlock());
    }
    
    @Nonnull
    @Override
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a((Block)this.getSingleBlock());
    }
    
    @Nonnull
    @Override
    public ItemStack func_180643_i(@Nonnull final IBlockState par1) {
        return new ItemStack((Block)this.getSingleBlock());
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return (this == ModFluffBlocks.elfQuartzSlab) ? LexiconData.elvenResources : LexiconData.decorativeBlocks;
    }
}
