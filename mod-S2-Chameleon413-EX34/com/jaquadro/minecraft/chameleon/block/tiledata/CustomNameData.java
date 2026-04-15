// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.block.tiledata;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.IWorldNameable;

public class CustomNameData extends TileDataShim implements IWorldNameable
{
    private String defaultName;
    private String customName;
    
    public CustomNameData(final String defaultName) {
        this.defaultName = defaultName;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.customName = null;
        if (tag.func_150297_b("CustomName", 8)) {
            this.customName = tag.func_74779_i("CustomName");
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound tag) {
        if (this.func_145818_k_()) {
            tag.func_74778_a("CustomName", this.customName);
        }
        return tag;
    }
    
    public String func_70005_c_() {
        return this.func_145818_k_() ? this.customName : this.defaultName;
    }
    
    public boolean func_145818_k_() {
        return this.customName != null && this.customName.length() > 0;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)(this.func_145818_k_() ? new TextComponentString(this.customName) : new TextComponentTranslation(this.defaultName, new Object[0]));
    }
    
    public void setName(final String name) {
        this.customName = name;
    }
}
