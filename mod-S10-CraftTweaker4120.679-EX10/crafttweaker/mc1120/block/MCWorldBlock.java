// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block;

import java.util.Objects;
import crafttweaker.api.block.BlockPatternOr;
import crafttweaker.api.block.IBlockPattern;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraftforge.fluids.FluidRegistry;
import crafttweaker.api.liquid.ILiquidDefinition;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.api.data.IData;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.block.IBlockDefinition;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import crafttweaker.api.block.IBlock;

public class MCWorldBlock implements IBlock
{
    private final IBlockAccess blocks;
    private final BlockPos pos;
    
    public MCWorldBlock(final IBlockAccess blocks, final int x, final int y, final int z) {
        this.blocks = blocks;
        this.pos = new BlockPos(x, y, z);
    }
    
    @Override
    public IBlockDefinition getDefinition() {
        return CraftTweakerMC.getBlockDefinition(this.blocks.func_180495_p(this.pos).func_177230_c());
    }
    
    @Override
    public int getMeta() {
        return this.blocks.func_180495_p(this.pos).func_177230_c().func_176201_c(this.blocks.func_180495_p(this.pos));
    }
    
    @Override
    public IData getTileData() {
        final TileEntity tileEntity = this.blocks.func_175625_s(this.pos);
        if (tileEntity == null) {
            return null;
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        tileEntity.func_189515_b(nbt);
        return CraftTweakerMC.getIData((NBTBase)nbt);
    }
    
    @Override
    public ILiquidDefinition getFluid() {
        return CraftTweakerMC.getILiquidDefinition(FluidRegistry.lookupFluidForBlock(this.blocks.func_180495_p(this.pos).func_177230_c()));
    }
    
    @Override
    public String getDisplayName() {
        final Block block = this.blocks.func_180495_p(this.pos).func_177230_c();
        final Item item = Item.func_150898_a(block);
        return new ItemStack(item, 1, this.getMeta()).func_82833_r();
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
        final MCWorldBlock that = (MCWorldBlock)o;
        return Objects.equals(this.blocks, that.blocks) && Objects.equals(this.pos, that.pos);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.blocks, this.pos);
    }
}
