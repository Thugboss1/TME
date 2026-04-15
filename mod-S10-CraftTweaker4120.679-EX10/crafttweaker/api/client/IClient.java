// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.client;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.player.IPlayer;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.api.IClient")
@ZenRegister
public interface IClient
{
    @ZenGetter("player")
    IPlayer getPlayer();
    
    @ZenGetter("language")
    String getLanguage();
    
    boolean isKeyDown(final String p0);
    
    boolean isKeyDown(final int p0);
}
