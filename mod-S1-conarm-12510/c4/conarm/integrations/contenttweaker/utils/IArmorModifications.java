// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.contenttweaker.utils;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.conarm.utils.IArmorModifications")
@ZenRegister
public interface IArmorModifications
{
    @ZenGetter("armor")
    float getArmor();
    
    @ZenSetter("armor")
    void setArmor(final float p0);
    
    @ZenMethod
    void addArmor(final float p0);
    
    @ZenGetter("toughness")
    float getToughness();
    
    @ZenSetter("toughness")
    void setToughness(final float p0);
    
    @ZenMethod
    void addToughness(final float p0);
    
    @ZenGetter("armorMod")
    float getArmorMod();
    
    @ZenSetter("armorMod")
    void setArmorMod(final float p0);
    
    @ZenMethod
    void addArmorMod(final float p0);
    
    @ZenGetter("toughnessMod")
    float getToughnessMod();
    
    @ZenSetter("toughnessMod")
    void setToughnessMod(final float p0);
    
    @ZenMethod
    void addToughnessMod(final float p0);
    
    @ZenGetter("effectiveness")
    float getEffectiveness();
    
    @ZenSetter("effectiveness")
    void setEffectiveness(final float p0);
    
    @ZenMethod
    void addEffectiveness(final float p0);
}
