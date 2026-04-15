// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles.base;

import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import hellfirepvp.modularmachinery.common.block.prop.ItemBusSize;

public abstract class TileItemBus extends TileInventory
{
    private ItemBusSize size;
    
    public TileItemBus() {
    }
    
    public TileItemBus(final ItemBusSize size) {
        super(size.getSlotCount());
        this.size = size;
    }
    
    public ItemBusSize getSize() {
        return this.size;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound compound) {
        super.readCustomNBT(compound);
        this.size = ItemBusSize.values()[MathHelper.func_76125_a(compound.func_74762_e("busSize"), 0, ItemBusSize.values().length - 1)];
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound compound) {
        super.writeCustomNBT(compound);
        compound.func_74768_a("busSize", this.size.ordinal());
    }
}
