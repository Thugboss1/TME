// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.player;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.IData;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.player.IFoodStats")
@ZenRegister
public interface IFoodStats
{
    @ZenMethod
    void addStats(final int p0, final float p1);
    
    @ZenMethod
    void onUpdate(final IPlayer p0);
    
    @ZenCaster
    @ZenMethod
    IData asNBT();
    
    @ZenGetter("foodLevel")
    int getFoodLevel();
    
    @ZenSetter("foodLevel")
    void setFootLevel(final int p0);
    
    @ZenGetter
    boolean needFood();
    
    @ZenMethod
    void addExhaustion(final float p0);
    
    @ZenGetter("saturationLevel")
    float getSaturationLevel();
    
    @ZenSetter("saturationLevel")
    void setSaturationLevel(final float p0);
}
