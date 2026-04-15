// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.filters;

import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import com.latmod.mods.itemfilters.gui.GuiEditStringValueFilter;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTTagString;
import net.minecraftforge.common.util.INBTSerializable;
import com.latmod.mods.itemfilters.api.IStringValueFilter;

public abstract class StringValueFilter extends FilterBase implements IStringValueFilter, INBTSerializable<NBTTagString>
{
    private String value;
    
    public StringValueFilter() {
        this.value = "";
    }
    
    @Override
    public void setValue(final String v) {
        this.value = v;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
    
    public NBTTagString serializeNBT() {
        return new NBTTagString(this.getValue());
    }
    
    public void deserializeNBT(final NBTTagString nbt) {
        this.setValue(nbt.func_150285_a_());
    }
    
    @SideOnly(Side.CLIENT)
    public void openEditingGUI(final Runnable save) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiEditStringValueFilter(this, save));
    }
    
    public void resetData() {
        this.value = "";
    }
}
