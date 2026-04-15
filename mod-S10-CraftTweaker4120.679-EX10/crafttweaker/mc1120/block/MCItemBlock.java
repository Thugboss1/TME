// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block;

import java.util.Objects;
import crafttweaker.api.item.IItemStack;
import crafttweaker.mc1120.item.MCItemStack;
import crafttweaker.api.block.BlockPatternOr;
import crafttweaker.api.block.IBlockPattern;
import java.util.Collections;
import java.util.List;
import net.minecraftforge.fluids.FluidRegistry;
import crafttweaker.api.liquid.ILiquidDefinition;
import net.minecraft.nbt.NBTBase;
import crafttweaker.api.data.IData;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.block.Block;
import crafttweaker.api.block.IBlockDefinition;
import net.minecraft.item.ItemStack;
import crafttweaker.api.block.IBlock;

public class MCItemBlock implements IBlock
{
    private final ItemStack item;
    
    public MCItemBlock(final ItemStack item) {
        this.item = item;
    }
    
    @Override
    public IBlockDefinition getDefinition() {
        return CraftTweakerMC.getBlockDefinition(Block.func_149634_a(this.item.func_77973_b()));
    }
    
    @Override
    public int getMeta() {
        return this.item.func_77952_i();
    }
    
    @Override
    public IData getTileData() {
        if (this.item.func_190926_b() || this.item.func_77978_p() == null) {
            return null;
        }
        return CraftTweakerMC.getIData((NBTBase)this.item.func_77978_p());
    }
    
    @Override
    public ILiquidDefinition getFluid() {
        return CraftTweakerMC.getILiquidDefinition(FluidRegistry.lookupFluidForBlock(Block.func_149634_a(this.item.func_77973_b())));
    }
    
    @Override
    public String getDisplayName() {
        return this.item.func_82833_r();
    }
    
    @Override
    public List<IBlock> getBlocks() {
        return (List<IBlock>)Collections.singletonList(this);
    }
    
    @Override
    public boolean matches(final IBlock block) {
        return this.getDefinition() == block.getDefinition() && (this.getMeta() == 32767 || this.getMeta() == block.getMeta()) && (this.getTileData() == null || (block.getTileData() != null && block.getTileData().contains(this.getTileData())));
    }
    
    @Override
    public IBlockPattern or(final IBlockPattern pattern) {
        return new BlockPatternOr(this, pattern);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCItemBlock that = (MCItemBlock)o;
        return new MCItemStack(this.item).matches(new MCItemStack(that.item));
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.item.func_77973_b(), this.item.func_77952_i(), this.item.func_190916_E(), this.item.func_77978_p());
    }
}
