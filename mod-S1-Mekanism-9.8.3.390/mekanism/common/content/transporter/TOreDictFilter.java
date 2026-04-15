// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import mekanism.common.PacketHandler;
import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import mekanism.common.content.filter.IOreDictFilter;

public class TOreDictFilter extends TransporterFilter implements IOreDictFilter
{
    private String oreDictName;
    
    @Override
    public boolean canFilter(final ItemStack itemStack, final boolean strict) {
        return super.canFilter(itemStack, strict) && new Finder.OreDictFinder(this.oreDictName).modifies(itemStack);
    }
    
    @Override
    public Finder getFinder() {
        return new Finder.OreDictFinder(this.oreDictName);
    }
    
    @Override
    public void write(final NBTTagCompound nbtTags) {
        super.write(nbtTags);
        nbtTags.func_74768_a("type", 1);
        nbtTags.func_74778_a("oreDictName", this.oreDictName);
    }
    
    @Override
    protected void read(final NBTTagCompound nbtTags) {
        super.read(nbtTags);
        this.oreDictName = nbtTags.func_74779_i("oreDictName");
    }
    
    @Override
    public void write(final TileNetworkList data) {
        data.add((Object)1);
        super.write(data);
        data.add((Object)this.oreDictName);
    }
    
    @Override
    protected void read(final ByteBuf dataStream) {
        super.read(dataStream);
        this.oreDictName = PacketHandler.readString(dataStream);
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + super.hashCode();
        code = 31 * code + this.oreDictName.hashCode();
        return code;
    }
    
    @Override
    public boolean equals(final Object filter) {
        return super.equals(filter) && filter instanceof TOreDictFilter && ((TOreDictFilter)filter).oreDictName.equals(this.oreDictName);
    }
    
    public TOreDictFilter clone() {
        final TOreDictFilter filter = new TOreDictFilter();
        filter.allowDefault = this.allowDefault;
        filter.color = this.color;
        filter.oreDictName = this.oreDictName;
        return filter;
    }
    
    @Override
    public void setOreDictName(final String name) {
        this.oreDictName = name;
    }
    
    @Override
    public String getOreDictName() {
        return this.oreDictName;
    }
}
