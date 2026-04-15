// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.player.expand;

import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.text.ITextComponent;
import crafttweaker.api.container.IContainer;
import crafttweaker.api.entity.IEntityFishHook;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.player.IPlayer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.player.IPlayer")
@ZenRegister
public class ExpandPlayer
{
    private static EntityPlayer getInternal(final IPlayer expanded) {
        return CraftTweakerMC.getPlayer(expanded);
    }
    
    @ZenGetter("bedLocation")
    @ZenMethod
    public static IBlockPos getBedLocation(final IPlayer player) {
        return CraftTweakerMC.getIBlockPos(getInternal(player).field_71081_bT);
    }
    
    @ZenGetter("fishHook")
    @ZenMethod
    public static IEntityFishHook getFishHook(final IPlayer player) {
        return CraftTweakerMC.getIEntityFishHook(getInternal(player).field_71104_cf);
    }
    
    @ZenGetter("inventoryContainer")
    @ZenMethod
    public static IContainer getInventoryContainer(final IPlayer player) {
        return CraftTweakerMC.getIContainer(getInternal(player).field_71069_bz);
    }
    
    @ZenMethod
    public static void sendRichTextStatusMessage(final IPlayer player, final ITextComponent textComponent, @Optional(valueBoolean = true) final boolean hotbar) {
        getInternal(player).func_146105_b(CraftTweakerMC.getITextComponent(textComponent), hotbar);
    }
    
    @ZenGetter
    @ZenMethod
    public static boolean isSleeping(final IPlayer player) {
        return getInternal(player).func_70608_bn();
    }
    
    @ZenGetter
    @ZenMethod
    public static boolean isFullyAsleep(final IPlayer player) {
        return getInternal(player).func_71026_bH();
    }
    
    @ZenGetter("sleepTimer")
    @ZenMethod
    public static int getSleepTimer(final IPlayer player) {
        return getInternal(player).func_71060_bI();
    }
}
