// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.game;

import java.util.List;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.game.ITeam")
@ZenRegister
public interface ITeam
{
    @ZenGetter("name")
    String getName();
    
    @ZenMethod
    String formatString(final String p0);
    
    @ZenGetter("allowFriendlyFire")
    boolean getAllowFriendlyFire();
    
    @ZenGetter("colorPrefix")
    String getColorPrefix();
    
    @ZenGetter("membershipCollection")
    List<String> getMembershipCollection();
    
    @ZenGetter("deathMessageVisibility")
    String getDeathMessageVisibility();
    
    @ZenGetter("collisionRule")
    String getCollisionRule();
    
    Object getInternal();
}
