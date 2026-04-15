// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.player;

import net.minecraft.command.ICommandSender;
import crafttweaker.api.player.IUser;
import crafttweaker.mc1120.command.MCCommandSender;

public class RconPlayer extends MCCommandSender implements IUser
{
    public RconPlayer(final net.minecraft.command.ICommandSender sender) {
        super(sender);
    }
}
