// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.util.text.TextComponentString;
import com.feed_the_beast.ftblib.lib.command.CommandUtils;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.data.Universe;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdGet extends CmdBase
{
    public CmdGet() {
        super("get", Level.ALL);
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        if (args.length == 1) {
            return func_175762_a(args, (Collection)Universe.get().getPlayers());
        }
        return super.func_184883_a(server, sender, args, pos);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        this.checkArgs(sender, args, 1);
        final ForgePlayer player = CommandUtils.getSelfOrOther(sender, args, 0);
        final ITextComponent component = (ITextComponent)new TextComponentString("");
        component.func_150257_a(player.getDisplayName());
        component.func_150258_a(": ");
        component.func_150257_a(player.team.getCommandTitle());
        sender.func_145747_a(component);
    }
}
