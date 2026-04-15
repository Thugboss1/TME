// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import mekanism.common.PacketHandler;
import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import mekanism.common.content.filter.IModIDFilter;

public class TModIDFilter extends TransporterFilter implements IModIDFilter
{
    private String modID;
    
    @Override
    public boolean canFilter(final ItemStack itemStack, final boolean strict) {
        return super.canFilter(itemStack, strict) && new Finder.ModIDFinder(this.modID).modifies(itemStack);
    }
    
    @Override
    public Finder getFinder() {
        return new Finder.ModIDFinder(this.modID);
    }
    
    @Override
    public void write(final NBTTagCompound nbtTags) {
        super.write(nbtTags);
        nbtTags.func_74768_a("type", 3);
        nbtTags.func_74778_a("modID", this.modID);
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
        code = 31 * code + super.hashCode();
        code = 31 * code + this.modID.hashCode();
        return code;
    }
    
    @Override
    public boolean equals(final Object filter) {
        return super.equals(filter) && filter instanceof TModIDFilter && ((TModIDFilter)filter).modID.equals(this.modID);
    }
    
    public TModIDFilter clone() {
        final TModIDFilter filter = new TModIDFilter();
        filter.allowDefault = this.allowDefault;
        filter.color = this.color;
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
