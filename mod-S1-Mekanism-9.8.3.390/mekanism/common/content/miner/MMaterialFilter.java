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
import mekanism.common.content.transporter.Finder;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import mekanism.common.content.filter.IMaterialFilter;

public class MMaterialFilter extends MinerFilter implements IMaterialFilter
{
    private ItemStack materialItem;
    
    public MMaterialFilter() {
        this.materialItem = ItemStack.field_190927_a;
    }
    
    public Material getMaterial() {
        return Block.func_149634_a(this.materialItem.func_77973_b()).func_176203_a(this.materialItem.func_77952_i()).func_185904_a();
    }
    
    @Override
    public boolean canFilter(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemBlock && new Finder.MaterialFinder(this.getMaterial()).modifies(itemStack);
    }
    
    @Override
    public NBTTagCompound write(final NBTTagCompound nbtTags) {
        super.write(nbtTags);
        nbtTags.func_74768_a("type", 2);
        this.materialItem.func_77955_b(nbtTags);
        return nbtTags;
    }
    
    @Override
    protected void read(final NBTTagCompound nbtTags) {
        super.read(nbtTags);
        this.materialItem = new ItemStack(nbtTags);
    }
    
    @Override
    public void write(final TileNetworkList data) {
        data.add((Object)2);
        super.write(data);
        data.add((Object)MekanismUtils.getID(this.materialItem));
        data.add((Object)this.materialItem.func_190916_E());
        data.add((Object)this.materialItem.func_77952_i());
    }
    
    @Override
    protected void read(final ByteBuf dataStream) {
        super.read(dataStream);
        this.materialItem = new ItemStack(Item.func_150899_d(dataStream.readInt()), dataStream.readInt(), dataStream.readInt());
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + MekanismUtils.getID(this.materialItem);
        code = 31 * code + this.materialItem.func_190916_E();
        code = 31 * code + this.materialItem.func_77952_i();
        return code;
    }
    
    @Override
    public boolean equals(final Object filter) {
        return super.equals(filter) && filter instanceof MMaterialFilter && ((MMaterialFilter)filter).materialItem.func_77969_a(this.materialItem);
    }
    
    public MMaterialFilter clone() {
        final MMaterialFilter filter = new MMaterialFilter();
        filter.replaceStack = this.replaceStack;
        filter.requireStack = this.requireStack;
        filter.materialItem = this.materialItem;
        return filter;
    }
    
    @Nonnull
    @Override
    public ItemStack getMaterialItem() {
        return this.materialItem;
    }
    
    @Override
    public void setMaterialItem(@Nonnull final ItemStack stack) {
        this.materialItem = stack;
    }
}
