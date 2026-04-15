// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.util.random;

import java.util.Iterator;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.WeightedRandom;

public final class WeightedBlock extends WeightedRandom.Item
{
    public final Block block;
    public final int metadata;
    public final IBlockState state;
    public final NBTTagCompound data;
    
    public WeightedBlock(final ItemStack ore) {
        this(ore, 100);
    }
    
    public WeightedBlock(final ItemStack ore, final int weight) {
        this(Block.func_149634_a(ore.func_77973_b()), ore.func_77952_i(), null, weight);
    }
    
    public WeightedBlock(final Block ore) {
        this(ore, 0, null, 100);
    }
    
    public WeightedBlock(final Block ore, final int metadata) {
        this(ore, metadata, null, 100);
    }
    
    public WeightedBlock(final Block ore, final int metadata, final NBTTagCompound data, final int weight) {
        super(weight);
        this.block = ore;
        this.metadata = metadata;
        this.state = null;
        this.data = data;
    }
    
    public WeightedBlock(final IBlockState ore, final NBTTagCompound data, final int weight) {
        super(weight);
        this.block = ore.func_177230_c();
        this.metadata = this.block.func_176201_c(ore);
        this.state = ore;
        this.data = data;
    }
    
    public static boolean isBlockContained(final Block block, final int metadata, final Collection<WeightedBlock> list) {
        for (final WeightedBlock rb : list) {
            if (block.equals(rb.block) && (metadata == -1 || rb.metadata == -1 || rb.metadata == metadata)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isBlockContained(final Block block, final int metadata, final WeightedBlock[] list) {
        for (final WeightedBlock rb : list) {
            if (block.equals(rb.block) && (metadata == -1 || rb.metadata == -1 || rb.metadata == metadata)) {
                return true;
            }
        }
        return false;
    }
    
    public IBlockState getState() {
        return (this.state == null) ? this.block.func_176203_a(this.metadata) : this.state;
    }
    
    public NBTTagCompound getData(final NBTTagCompound source) {
        if (this.data != null) {
            this.data.func_82580_o("x");
            this.data.func_82580_o("y");
            this.data.func_82580_o("z");
            source.func_179237_a(this.data);
        }
        return source;
    }
}
