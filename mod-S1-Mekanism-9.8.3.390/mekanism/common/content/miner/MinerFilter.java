// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.miner;

import net.minecraft.item.Item;
import mekanism.common.util.MekanismUtils;
import mekanism.api.TileNetworkList;
import net.minecraft.nbt.NBTBase;
import javax.annotation.Nullable;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import mekanism.common.content.filter.IFilter;

public abstract class MinerFilter implements IFilter
{
    public ItemStack replaceStack;
    public boolean requireStack;
    
    public MinerFilter() {
        this.replaceStack = ItemStack.field_190927_a;
    }
    
    public static MinerFilter readFromNBT(final NBTTagCompound nbtTags) {
        final MinerFilter filter = getType(nbtTags.func_74762_e("type"));
        filter.read(nbtTags);
        return filter;
    }
    
    public static MinerFilter readFromPacket(final ByteBuf dataStream) {
        final MinerFilter filter = getType(dataStream.readInt());
        filter.read(dataStream);
        return filter;
    }
    
    @Nullable
    private static MinerFilter getType(final int type) {
        MinerFilter filter = null;
        if (type == 0) {
            filter = new MItemStackFilter();
        }
        else if (type == 1) {
            filter = new MOreDictFilter();
        }
        else if (type == 2) {
            filter = new MMaterialFilter();
        }
        else if (type == 3) {
            filter = new MModIDFilter();
        }
        return filter;
    }
    
    public abstract boolean canFilter(final ItemStack p0);
    
    public NBTTagCompound write(final NBTTagCompound nbtTags) {
        nbtTags.func_74757_a("requireStack", this.requireStack);
        if (!this.replaceStack.func_190926_b()) {
            nbtTags.func_74782_a("replaceStack", (NBTBase)this.replaceStack.func_77955_b(new NBTTagCompound()));
        }
        return nbtTags;
    }
    
    protected void read(final NBTTagCompound nbtTags) {
        this.requireStack = nbtTags.func_74767_n("requireStack");
        if (nbtTags.func_74764_b("replaceStack")) {
            this.replaceStack = new ItemStack(nbtTags.func_74775_l("replaceStack"));
        }
    }
    
    public void write(final TileNetworkList data) {
        data.add((Object)this.requireStack);
        if (!this.replaceStack.func_190926_b()) {
            data.add((Object)true);
            data.add((Object)MekanismUtils.getID(this.replaceStack));
            data.add((Object)this.replaceStack.func_77952_i());
        }
        else {
            data.add((Object)false);
        }
    }
    
    protected void read(final ByteBuf dataStream) {
        this.requireStack = dataStream.readBoolean();
        if (dataStream.readBoolean()) {
            this.replaceStack = new ItemStack(Item.func_150899_d(dataStream.readInt()), 1, dataStream.readInt());
        }
        else {
            this.replaceStack = ItemStack.field_190927_a;
        }
    }
    
    @Override
    public boolean equals(final Object filter) {
        return filter instanceof MinerFilter;
    }
}
