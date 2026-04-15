// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.potions;

import crafttweaker.api.item.IItemStack;
import java.util.List;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.potions.IPotion")
@ZenRegister
public interface IPotion
{
    @ZenGetter("name")
    String name();
    
    @ZenGetter("badEffect")
    boolean isBadEffect();
    
    @ZenGetter("liquidColor")
    int getLiquidColor();
    
    @ZenGetter("liquidColour")
    int getLiquidColour();
    
    @ZenMethod
    IPotionEffect makePotionEffect(final int p0, final int p1);
    
    @ZenMethod
    IPotionEffect makePotionEffect(final int p0, final int p1, final boolean p2, final boolean p3);
    
    @ZenGetter("curativeItems")
    List<IItemStack> getCurativeItems();
    
    @ZenGetter
    boolean hasStatusIcon();
    
    @ZenGetter
    boolean isBeneficial();
    
    @ZenMethod
    default void setBeneficial() {
    }
    
    @ZenGetter
    boolean isInstant();
    
    Object getInternal();
}
