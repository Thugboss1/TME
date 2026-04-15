// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.contenttweaker.traits;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.contenttweaker.conarm.ArmorTraitDataRepresentation")
@ZenRegister
@ModOnly("contenttweaker")
public class ConArmTraitDataRepresentation
{
    private final ModifierNBT.IntegerNBT data;
    
    public ConArmTraitDataRepresentation(final ModifierNBT.IntegerNBT data) {
        this.data = data;
    }
    
    @ZenGetter("color")
    public int getColor() {
        return this.data.color;
    }
    
    @ZenSetter("color")
    public void setColor(final int color) {
        this.data.color = color;
    }
    
    @ZenGetter("current")
    public int getCurrent() {
        return this.data.current;
    }
    
    @ZenSetter("current")
    public void setCurrent(final int current) {
        this.data.current = current;
    }
    
    @ZenGetter("extraInfo")
    public String getExtraInfo() {
        return this.data.extraInfo;
    }
    
    @ZenSetter("extraInfo")
    public void setExtraInfo(final String extraInfo) {
        this.data.extraInfo = extraInfo;
    }
    
    @ZenGetter("identifier")
    public String getIdentifier() {
        return this.data.identifier;
    }
    
    @ZenSetter("identifier")
    public void setIdentifier(final String identifier) {
        this.data.identifier = identifier;
    }
    
    @ZenGetter("level")
    public int getLevel() {
        return this.data.level;
    }
    
    @ZenSetter("level")
    public void setLevel(final int level) {
        this.data.level = level;
    }
    
    @ZenGetter("max")
    public int getMax() {
        return this.data.max;
    }
    
    @ZenSetter("max")
    public void setMax(final int max) {
        this.data.max = max;
    }
    
    @ZenGetter("info")
    @ZenMethod
    public String calcInfo() {
        return this.data.calcInfo();
    }
    
    @ZenGetter("colorString")
    @ZenMethod
    public String getColorString() {
        return this.data.getColorString();
    }
}
