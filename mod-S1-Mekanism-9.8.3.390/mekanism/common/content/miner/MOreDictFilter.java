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
import mekanism.common.content.filter.IOreDictFilter;

public class MOreDictFilter extends MinerFilter implements IOreDictFilter
{
    private String oreDictName;
    
    @Override
    public boolean canFilter(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemBlock && new Finder.OreDictFinder(this.oreDictName).modifies(itemStack);
    }
    
    @Override
    public NBTTagCompound write(final NBTTagCompound nbtTags) {
        super.write(nbtTags);
        nbtTags.func_74768_a("type", 1);
        nbtTags.func_74778_a("oreDictName", this.oreDictName);
        return nbtTags;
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
        code = 31 * code + this.oreDictName.hashCode();
        return code;
    }
    
    @Override
    public boolean equals(final Object filter) {
        return super.equals(filter) && filter instanceof MOreDictFilter && ((MOreDictFilter)filter).oreDictName.equals(this.oreDictName);
    }
    
    public MOreDictFilter clone() {
        final MOreDictFilter filter = new MOreDictFilter();
        filter.replaceStack = this.replaceStack;
        filter.requireStack = this.requireStack;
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
