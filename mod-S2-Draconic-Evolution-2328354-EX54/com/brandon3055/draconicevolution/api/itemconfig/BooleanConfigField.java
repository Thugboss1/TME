// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemconfig;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;

public class BooleanConfigField extends IntegerConfigField
{
    private String onTxt;
    private String offTxt;
    
    public BooleanConfigField(final String name, final Boolean value, final String description) {
        super(name, ((boolean)value) ? 1 : 0, 0, 1, description, IItemConfigField.EnumControlType.TOGGLE);
        this.onTxt = "config.field.on.state";
        this.offTxt = "config.field.off.state";
    }
    
    public BooleanConfigField setOnOffTxt(final String onTxt, final String offTxt) {
        this.onTxt = onTxt;
        this.offTxt = offTxt;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getReadableValue() {
        return (this.getValue() == 1) ? I18n.func_135052_a(this.onTxt, new Object[0]) : I18n.func_135052_a(this.offTxt, new Object[0]);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound compound) {
        compound.func_74757_a(this.name, this.value == 1);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        this.value = (compound.func_74767_n(this.name) ? 1 : 0);
    }
    
    @Override
    public void handleButton(final IItemConfigField.EnumButton button, final int data) {
        this.value = ((this.value == 0) ? 1 : 0);
    }
}
