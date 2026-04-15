// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.player;

import crafttweaker.api.entity.IEntityItem;
import crafttweaker.api.util.Position3f;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.formatting.IFormattedText;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.chat.IChatMessage;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.data.IData;
import crafttweaker.CraftTweakerAPI;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.api.entity.IEntityLivingBase;

@ZenClass("crafttweaker.player.IPlayer")
@ZenRegister
public interface IPlayer extends IEntityLivingBase, IUser
{
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("uuid")
    default String getUUID() {
        CraftTweakerAPI.logError("Default method IPlayer#getUUID is not overwritten in " + this.getClass() + " please report to the author!");
        return "";
    }
    
    @ZenGetter("data")
    IData getData();
    
    @ZenGetter("xp")
    int getXP();
    
    @ZenSetter("xp")
    void setXP(final int p0);
    
    @ZenMethod
    void removeXP(final int p0);
    
    @ZenMethod
    void update(final IData p0);
    
    @ZenMethod
    void sendChat(final IChatMessage p0);
    
    @ZenMethod
    void sendChat(final String p0);
    
    @ZenMethod
    void sendStatusMessage(final String p0, @Optional(valueBoolean = true) final boolean p1);
    
    @ZenMethod
    void sendStatusMessage(final IFormattedText p0, @Optional(valueBoolean = true) final boolean p1);
    
    @ZenGetter("hotbarSize")
    int getHotbarSize();
    
    @ZenMethod
    IItemStack getHotbarStack(final int p0);
    
    @ZenGetter("inventorySize")
    int getInventorySize();
    
    @ZenMethod
    IItemStack getInventoryStack(final int p0);
    
    @ZenGetter("currentItem")
    IItemStack getCurrentItem();
    
    @ZenGetter("creative")
    boolean isCreative();
    
    @ZenGetter("adventure")
    boolean isAdventure();
    
    @ZenMethod
    void give(final IItemStack p0);
    
    void openBrowser(final String p0);
    
    void copyToClipboard(final String p0);
    
    @ZenMethod
    void teleport(final Position3f p0);
    
    @ZenMethod
    void changeDimension(final int p0);
    
    @ZenMethod
    @ZenGetter("score")
    int getScore();
    
    @ZenMethod
    void addScore(final int p0);
    
    @ZenMethod
    @ZenSetter("score")
    void setScore(final int p0);
    
    @ZenGetter("foodStats")
    IFoodStats getFoodStats();
    
    @ZenMethod
    void executeCommand(final String p0);
    
    @ZenGetter("damageDisabled")
    boolean isDamageDisabled();
    
    @ZenSetter("damageDisabled")
    void setDamageDisabled(final boolean p0);
    
    @ZenGetter("canFly")
    boolean canFly();
    
    @ZenSetter("canFly")
    void setCanFly(final boolean p0);
    
    @ZenGetter("canEdit")
    boolean canEdit();
    
    @ZenSetter("canEdit")
    void setCanEdit(final boolean p0);
    
    @ZenMethod
    default IEntityItem dropItem(final boolean dropAll) {
        CraftTweakerAPI.logError("Default method IPlayer#dropItem(bool) is not overwritten in " + this.getClass() + " please report to the author!");
        return null;
    }
    
    @ZenMethod
    default IEntityItem dropItem(final IItemStack item) {
        CraftTweakerAPI.logError("Default method IPlayer#dropItem(IItemStack) is not overwritten in " + this.getClass() + " please report to the author!");
        return null;
    }
    
    @ZenMethod
    default void setCooldown(final IItemStack item, final int time) {
        CraftTweakerAPI.logError("Default method IPlayer#setCooldown(void) is not overwritten in " + this.getClass() + " please report to the author!");
    }
    
    @ZenMethod
    default float getCooldown(final IItemStack item) {
        CraftTweakerAPI.logError("Default method IPlayer#getCooldown(float) is not overwritten in " + this.getClass() + " please report to the author!");
        return 0.0f;
    }
}
