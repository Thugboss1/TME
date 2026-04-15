// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.MekanismUtils;
import mekanism.api.TileNetworkList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import mekanism.common.content.filter.IItemStackFilter;

public class TItemStackFilter extends TransporterFilter implements IItemStackFilter
{
    public boolean sizeMode;
    public int min;
    public int max;
    private ItemStack itemType;
    
    public TItemStackFilter() {
        this.itemType = ItemStack.field_190927_a;
    }
    
    @Override
    public boolean canFilter(final ItemStack itemStack, final boolean strict) {
        return super.canFilter(itemStack, strict) && (!strict || !this.sizeMode || (this.max != 0 && itemStack.func_190916_E() >= this.min)) && ItemHandlerHelper.canItemStacksStackRelaxed(this.itemType, itemStack);
    }
    
    @Override
    public InvStack getStackFromInventory(final StackSearcher searcher, final boolean singleItem) {
        if (this.sizeMode && !singleItem) {
            return searcher.takeDefinedItem(this.itemType, this.min, this.max);
        }
        return super.getStackFromInventory(searcher, singleItem);
    }
    
    @Override
    public Finder getFinder() {
        return new Finder.ItemStackFinder(this.itemType);
    }
    
    @Override
    public void write(final NBTTagCompound nbtTags) {
        super.write(nbtTags);
        nbtTags.func_74768_a("type", 0);
        nbtTags.func_74757_a("sizeMode", this.sizeMode);
        nbtTags.func_74768_a("min", this.min);
        nbtTags.func_74768_a("max", this.max);
        this.itemType.func_77955_b(nbtTags);
    }
    
    @Override
    protected void read(final NBTTagCompound nbtTags) {
        super.read(nbtTags);
        this.sizeMode = nbtTags.func_74767_n("sizeMode");
        this.min = nbtTags.func_74762_e("min");
        this.max = nbtTags.func_74762_e("max");
        this.itemType = new ItemStack(nbtTags);
    }
    
    @Override
    public void write(final TileNetworkList data) {
        data.add((Object)0);
        super.write(data);
        data.add((Object)this.sizeMode);
        data.add((Object)this.min);
        data.add((Object)this.max);
        data.add((Object)MekanismUtils.getID(this.itemType));
        data.add((Object)this.itemType.func_190916_E());
        data.add((Object)this.itemType.func_77952_i());
    }
    
    @Override
    protected void read(final ByteBuf dataStream) {
        super.read(dataStream);
        this.sizeMode = dataStream.readBoolean();
        this.min = dataStream.readInt();
        this.max = dataStream.readInt();
        this.itemType = new ItemStack(Item.func_150899_d(dataStream.readInt()), dataStream.readInt(), dataStream.readInt());
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + super.hashCode();
        code = 31 * code + MekanismUtils.getID(this.itemType);
        code = 31 * code + this.itemType.func_190916_E();
        code = 31 * code + this.itemType.func_77952_i();
        code = 31 * code + (this.sizeMode ? 1 : 0);
        code = 31 * code + this.min;
        code = 31 * code + this.max;
        return code;
    }
    
    @Override
    public boolean equals(final Object filter) {
        return super.equals(filter) && filter instanceof TItemStackFilter && ((TItemStackFilter)filter).itemType.func_77969_a(this.itemType) && ((TItemStackFilter)filter).sizeMode == this.sizeMode && ((TItemStackFilter)filter).min == this.min && ((TItemStackFilter)filter).max == this.max;
    }
    
    public TItemStackFilter clone() {
        final TItemStackFilter filter = new TItemStackFilter();
        filter.allowDefault = this.allowDefault;
        filter.color = this.color;
        filter.itemType = this.itemType.func_77946_l();
        filter.sizeMode = this.sizeMode;
        filter.min = this.min;
        filter.max = this.max;
        return filter;
    }
    
    @Nonnull
    @Override
    public ItemStack getItemStack() {
        return this.itemType;
    }
    
    @Override
    public void setItemStack(@Nonnull final ItemStack stack) {
        this.itemType = stack;
    }
}
