// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.WeightedItemStack;
import java.util.List;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.BlockHarvestDropsEvent")
@ZenRegister
public interface BlockHarvestDropsEvent extends IBlockEvent
{
    @ZenGetter("dropChance")
    float getDropChance();
    
    @ZenSetter("dropChance")
    void setDropChance(final float p0);
    
    @ZenGetter("fortuneLevel")
    int getFortuneLevel();
    
    @ZenGetter("drops")
    List<WeightedItemStack> getDrops();
    
    @ZenSetter("drops")
    void setDrops(final List<WeightedItemStack> p0);
    
    @ZenMethod
    void addItem(final WeightedItemStack p0);
    
    @ZenGetter("silkTouch")
    boolean isSilkTouch();
    
    @ZenGetter("isPlayer")
    boolean isPlayer();
    
    @ZenGetter("player")
    IPlayer getPlayer();
}
