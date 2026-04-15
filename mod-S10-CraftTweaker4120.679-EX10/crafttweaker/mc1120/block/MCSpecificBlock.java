// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block;

import java.util.Objects;
import crafttweaker.api.block.BlockPatternOr;
import crafttweaker.api.block.IBlockPattern;
import java.util.Collections;
import java.util.List;
import net.minecraftforge.fluids.FluidRegistry;
import crafttweaker.api.liquid.ILiquidDefinition;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.data.IData;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.block.IBlockDefinition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import crafttweaker.api.block.IBlock;

public class MCSpecificBlock implements IBlock
{
    private final Block block;
    private final int meta;
    
    public MCSpecificBlock(final Block block, final int meta) {
        this.block = block;
        this.meta = meta;
    }
    
    private static String getBlockId(final Block block) {
        return ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)block)).toString();
    }
    
    @Override
    public IBlockDefinition getDefinition() {
        return CraftTweakerMC.getBlockDefinition(this.block);
    }
    
    @Override
    public int getMeta() {
        return this.meta;
    }
    
    @Override
    public IData getTileData() {
        CraftTweakerAPI.logWarning("MCSpecificBlock::getTileData always returns null! If you want to access block NBT, please use `world.getBlock(x, y, z)` to get MCWorldBlock.");
        return null;
    }
    
    @Override
    public ILiquidDefinition getFluid() {
        return CraftTweakerMC.getILiquidDefinition(FluidRegistry.lookupFluidForBlock(this.block));
    }
    
    @Override
    public List<IBlock> getBlocks() {
        return (List<IBlock>)Collections.singletonList(this);
    }
    
    @Override
    public boolean matches(final IBlock block) {
        return block.getDefinition() == this.getDefinition() && (this.meta == 32767 || block.getMeta() == this.meta);
    }
    
    @Override
    public IBlockPattern or(final IBlockPattern pattern) {
        return new BlockPatternOr(this, pattern);
    }
    
    @Override
    public String getDisplayName() {
        return this.block.func_149732_F();
    }
    
    @Override
    public String toString() {
        return "<block:" + getBlockId(this.block) + ":" + ((this.meta == 32767) ? 42 : this.meta) + ">";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCSpecificBlock that = (MCSpecificBlock)o;
        return this.meta == that.meta && Objects.equals(this.block, that.block);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.block, this.meta);
    }
}
