// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile.tiledata;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;

public class MaterialData extends TileDataShim
{
    @Nonnull
    private ItemStack materialSide;
    @Nonnull
    private ItemStack materialFront;
    @Nonnull
    private ItemStack materialTrim;
    
    public MaterialData() {
        this.materialSide = ItemStack.field_190927_a;
        this.materialFront = ItemStack.field_190927_a;
        this.materialTrim = ItemStack.field_190927_a;
    }
    
    @Nonnull
    public ItemStack getSide() {
        return this.materialSide;
    }
    
    @Nonnull
    public ItemStack getFront() {
        return this.materialFront;
    }
    
    @Nonnull
    public ItemStack getTrim() {
        return this.materialTrim;
    }
    
    @Nonnull
    public ItemStack getEffectiveSide() {
        return this.materialSide;
    }
    
    @Nonnull
    public ItemStack getEffectiveFront() {
        return this.materialFront.func_190926_b() ? this.materialSide : this.materialFront;
    }
    
    @Nonnull
    public ItemStack getEffectiveTrim() {
        return this.materialTrim.func_190926_b() ? this.materialSide : this.materialTrim;
    }
    
    public void setSide(@Nonnull final ItemStack material) {
        this.materialSide = material;
    }
    
    public void setFront(@Nonnull final ItemStack material) {
        this.materialFront = material;
    }
    
    public void setTrim(@Nonnull final ItemStack material) {
        this.materialTrim = material;
    }
    
    public void readFromNBT(final NBTTagCompound tag) {
        this.materialSide = ItemStack.field_190927_a;
        if (tag.func_74764_b("MatS")) {
            this.materialSide = new ItemStack(tag.func_74775_l("MatS"));
        }
        this.materialFront = ItemStack.field_190927_a;
        if (tag.func_74764_b("MatF")) {
            this.materialFront = new ItemStack(tag.func_74775_l("MatF"));
        }
        this.materialTrim = ItemStack.field_190927_a;
        if (tag.func_74764_b("MatT")) {
            this.materialTrim = new ItemStack(tag.func_74775_l("MatT"));
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound tag) {
        if (!this.materialSide.func_190926_b()) {
            final NBTTagCompound itag = new NBTTagCompound();
            this.materialSide.func_77955_b(itag);
            tag.func_74782_a("MatS", (NBTBase)itag);
        }
        if (!this.materialFront.func_190926_b()) {
            final NBTTagCompound itag = new NBTTagCompound();
            this.materialFront.func_77955_b(itag);
            tag.func_74782_a("MatF", (NBTBase)itag);
        }
        if (!this.materialTrim.func_190926_b()) {
            final NBTTagCompound itag = new NBTTagCompound();
            this.materialTrim.func_77955_b(itag);
            tag.func_74782_a("MatT", (NBTBase)itag);
        }
        return tag;
    }
}
