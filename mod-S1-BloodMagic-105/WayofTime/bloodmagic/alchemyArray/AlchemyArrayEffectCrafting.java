// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;

public class AlchemyArrayEffectCrafting extends AlchemyArrayEffect
{
    public final ItemStack outputStack;
    public int tickLimit;
    
    public AlchemyArrayEffectCrafting(final ItemStack outputStack) {
        this(outputStack, 200);
    }
    
    public AlchemyArrayEffectCrafting(final ItemStack outputStack, final int tickLimit) {
        this(outputStack.toString() + tickLimit, outputStack, tickLimit);
    }
    
    public AlchemyArrayEffectCrafting(final String key, final ItemStack outputStack, final int tickLimit) {
        super(key);
        this.outputStack = outputStack;
        this.tickLimit = tickLimit;
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        if (tile.func_145831_w().field_72995_K) {
            return false;
        }
        if (ticksActive >= this.tickLimit) {
            final BlockPos pos = tile.func_174877_v();
            final ItemStack output = this.outputStack.func_77946_l();
            final EntityItem outputEntity = new EntityItem(tile.func_145831_w(), pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, output);
            tile.func_145831_w().func_72838_d((Entity)outputEntity);
            return true;
        }
        return false;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectCrafting(this.key, this.outputStack, this.tickLimit);
    }
}
