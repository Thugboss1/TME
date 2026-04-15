// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.crafttweaker.materials;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.conarm.IConArmMaterial")
@ZenRegister
public interface IConArmMaterial
{
    @ZenGetter
    String getName();
    
    Object getInternal();
    
    @ZenGetter("definition")
    IConArmMatDefinition getDefinition();
    
    @ZenMethod
    boolean matches(final IConArmMaterial p0);
    
    @ZenSetter("durabilityCore")
    void setDurabilityCore(final float p0);
    
    @ZenGetter("durabilityCore")
    float getDurabilityCore();
    
    @ZenSetter("durabilityPlates")
    void setDurabilityPlates(final float p0);
    
    @ZenGetter("durabilityPlates")
    float getDurabilityPlates();
    
    @ZenSetter("durabilityTrim")
    void setDurabilityTrim(final float p0);
    
    @ZenGetter("durabilityTrim")
    float getDurabilityTrim();
    
    @ZenSetter("defense")
    void setDefense(final float p0);
    
    @ZenGetter("defense")
    float getDefense();
    
    @ZenSetter("modifier")
    void setModifier(final float p0);
    
    @ZenGetter("modifier")
    float getModifier();
    
    @ZenSetter("toughness")
    void setToughness(final float p0);
    
    @ZenGetter("toughness")
    float getToughness();
}
