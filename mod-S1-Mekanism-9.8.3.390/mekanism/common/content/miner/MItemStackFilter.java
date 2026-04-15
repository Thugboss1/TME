// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.miner;

import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.MekanismUtils;
import mekanism.api.TileNetworkList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import mekanism.common.content.filter.IItemStackFilter;

public class MItemStackFilter extends MinerFilter implements IItemStackFilter
{
    private ItemStack itemType;
    public boolean fuzzy;
    
    public MItemStackFilter(final ItemStack item) {
        this.itemType = ItemStack.field_190927_a;
        this.itemType = item;
    }
    
    public MItemStackFilter() {
        this.itemType = ItemStack.field_190927_a;
    }
    
    @Override
    public boolean canFilter(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && ((itemStack.func_77973_b() == this.itemType.func_77973_b() && this.fuzzy) || this.itemType.func_77969_a(itemStack));
    }
    
    @Override
    public NBTTagCompound write(final NBTTagCompound nbtTags) {
        super.write(nbtTags);
        nbtTags.func_74768_a("type", 0);
        nbtTags.func_74757_a("fuzzy", this.fuzzy);
        this.itemType.func_77955_b(nbtTags);
        return nbtTags;
    }
    
    @Override
    protected void read(final NBTTagCompound nbtTags) {
        super.read(nbtTags);
        this.fuzzy = nbtTags.func_74767_n("fuzzy");
        this.itemType = new ItemStack(nbtTags);
    }
    
    @Override
    public void write(final TileNetworkList data) {
        data.add((Object)0);
        super.write(data);
        data.add((Object)this.fuzzy);
        data.add((Object)MekanismUtils.getID(this.itemType));
        data.add((Object)this.itemType.func_190916_E());
        data.add((Object)this.itemType.func_77952_i());
    }
    
    @Override
    protected void read(final ByteBuf dataStream) {
        super.read(dataStream);
        this.fuzzy = dataStream.readBoolean();
        this.itemType = new ItemStack(Item.func_150899_d(dataStream.readInt()), dataStream.readInt(), dataStream.readInt());
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + MekanismUtils.getID(this.itemType);
        code = 31 * code + this.itemType.func_190916_E();
        code = 31 * code + this.itemType.func_77952_i();
        return code;
    }
    
    @Override
    public boolean equals(final Object filter) {
        return super.equals(filter) && filter instanceof MItemStackFilter && ((MItemStackFilter)filter).itemType.func_77969_a(this.itemType);
    }
    
    public MItemStackFilter clone() {
        final MItemStackFilter filter = new MItemStackFilter();
        filter.replaceStack = this.replaceStack;
        filter.requireStack = this.requireStack;
        filter.fuzzy = this.fuzzy;
        filter.itemType = this.itemType.func_77946_l();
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
