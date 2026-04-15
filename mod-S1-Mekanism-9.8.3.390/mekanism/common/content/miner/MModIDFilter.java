// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.miner;

import mekanism.common.PacketHandler;
import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.content.transporter.Finder;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import mekanism.common.content.filter.IModIDFilter;

public class MModIDFilter extends MinerFilter implements IModIDFilter
{
    private String modID;
    
    @Override
    public boolean canFilter(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemBlock && new Finder.ModIDFinder(this.modID).modifies(itemStack);
    }
    
    @Override
    public NBTTagCompound write(final NBTTagCompound nbtTags) {
        super.write(nbtTags);
        nbtTags.func_74768_a("type", 3);
        nbtTags.func_74778_a("modID", this.modID);
        return nbtTags;
    }
    
    @Override
    protected void read(final NBTTagCompound nbtTags) {
        super.read(nbtTags);
        this.modID = nbtTags.func_74779_i("modID");
    }
    
    @Override
    public void write(final TileNetworkList data) {
        data.add((Object)3);
        super.write(data);
        data.add((Object)this.modID);
    }
    
    @Override
    protected void read(final ByteBuf dataStream) {
        super.read(dataStream);
        this.modID = PacketHandler.readString(dataStream);
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + this.modID.hashCode();
        return code;
    }
    
    @Override
    public boolean equals(final Object filter) {
        return super.equals(filter) && filter instanceof MModIDFilter && ((MModIDFilter)filter).modID.equals(this.modID);
    }
    
    public MModIDFilter clone() {
        final MModIDFilter filter = new MModIDFilter();
        filter.replaceStack = this.replaceStack;
        filter.requireStack = this.requireStack;
        filter.modID = this.modID;
        return filter;
    }
    
    @Override
    public void setModID(final String id) {
        this.modID = id;
    }
    
    @Override
    public String getModID() {
        return this.modID;
    }
}
