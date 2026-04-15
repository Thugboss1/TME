// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.potions;

import crafttweaker.api.entity.IEntity;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import java.util.List;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.potions.IPotionEffect")
@ZenRegister
public interface IPotionEffect
{
    @ZenOperator(OperatorType.COMPARE)
    int compareTo(final IPotion p0);
    
    @ZenGetter("duration")
    int getDuration();
    
    @ZenGetter("potion")
    IPotion getPotion();
    
    @ZenGetter
    boolean doesShowParticles();
    
    @ZenGetter("amplifier")
    int getAmplifier();
    
    @ZenGetter("curativeItems")
    List<IItemStack> getCurativeItems();
    
    @ZenGetter("effectName")
    String getEffectName();
    
    @ZenGetter
    boolean isAmbient();
    
    @ZenGetter
    boolean isPotionDurationMax();
    
    @ZenMethod
    boolean isCurativeItem(final IItemStack p0);
    
    @ZenSetter("isPotionDurationMax")
    void setIsPotionDurationMax(final boolean p0);
    
    @ZenMethod
    void performEffect(final IEntity p0);
    
    @ZenMethod
    default void combine(final IPotionEffect other) {
    }
    
    Object getInternal();
}
