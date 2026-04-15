// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import java.util.Arrays;
import mekanism.api.TileNetworkList;
import mekanism.common.util.TransporterUtils;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.EnumColor;
import java.util.List;
import mekanism.common.content.filter.IFilter;

public abstract class TransporterFilter implements IFilter
{
    public static final int MAX_LENGTH = 24;
    public static final List<Character> SPECIAL_CHARS;
    public EnumColor color;
    public boolean allowDefault;
    
    public static TransporterFilter readFromNBT(final NBTTagCompound nbtTags) {
        final TransporterFilter filter = getType(nbtTags.func_74762_e("type"));
        filter.read(nbtTags);
        return filter;
    }
    
    public static TransporterFilter readFromPacket(final ByteBuf dataStream) {
        final TransporterFilter filter = getType(dataStream.readInt());
        filter.read(dataStream);
        return filter;
    }
    
    @Nullable
    private static TransporterFilter getType(final int type) {
        TransporterFilter filter = null;
        if (type == 0) {
            filter = new TItemStackFilter();
        }
        else if (type == 1) {
            filter = new TOreDictFilter();
        }
        else if (type == 2) {
            filter = new TMaterialFilter();
        }
        else if (type == 3) {
            filter = new TModIDFilter();
        }
        return filter;
    }
    
    public boolean canFilter(final ItemStack itemStack, final boolean strict) {
        return !itemStack.func_190926_b();
    }
    
    public abstract Finder getFinder();
    
    public InvStack getStackFromInventory(final StackSearcher searcher, final boolean singleItem) {
        return searcher.takeTopStack(this.getFinder(), singleItem ? 1 : 64);
    }
    
    public void write(final NBTTagCompound nbtTags) {
        nbtTags.func_74757_a("allowDefault", this.allowDefault);
        if (this.color != null) {
            nbtTags.func_74768_a("color", TransporterUtils.colors.indexOf(this.color));
        }
    }
    
    protected void read(final NBTTagCompound nbtTags) {
        this.allowDefault = nbtTags.func_74767_n("allowDefault");
        if (nbtTags.func_74764_b("color")) {
            this.color = TransporterUtils.colors.get(nbtTags.func_74762_e("color"));
        }
    }
    
    public void write(final TileNetworkList data) {
        data.add((Object)this.allowDefault);
        if (this.color != null) {
            data.add((Object)TransporterUtils.colors.indexOf(this.color));
        }
        else {
            data.add((Object)(-1));
        }
    }
    
    protected void read(final ByteBuf dataStream) {
        this.allowDefault = dataStream.readBoolean();
        final int c = dataStream.readInt();
        if (c != -1) {
            this.color = TransporterUtils.colors.get(c);
        }
        else {
            this.color = null;
        }
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + ((this.color != null) ? this.color.ordinal() : -1);
        return code;
    }
    
    @Override
    public boolean equals(final Object filter) {
        return filter instanceof TransporterFilter && ((TransporterFilter)filter).color == this.color;
    }
    
    static {
        SPECIAL_CHARS = Arrays.asList('*', '-', ' ', '|', '_', '\'');
    }
}
