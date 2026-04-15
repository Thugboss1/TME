// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.command;

import net.minecraft.command.CommandException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftbquests.net.MessageSyncEditingMode;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandEditingMode extends CommandFTBQuestsBase
{
    public String func_71517_b() {
        return "editing_mode";
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return server.func_71264_H() || super.func_184882_a(server, sender);
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        if (args.length == 1) {
            return func_71530_a(args, new String[] { "true", "false" });
        }
        return Collections.emptyList();
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final EntityPlayerMP player = (args.length >= 2) ? func_184888_a(server, sender, args[1]) : func_71521_c(sender);
        boolean mode;
        if (args.length == 0 || args[0].equals("toggle")) {
            mode = !NBTUtils.getPersistedData((EntityPlayer)player, false).func_74767_n("ftbquests_editing_mode");
        }
        else {
            mode = func_180527_d(args[0]);
        }
        NBTUtils.getPersistedData((EntityPlayer)player, mode).func_74757_a("ftbquests_editing_mode", mode);
        new MessageSyncEditingMode(mode).sendTo(player);
        if (mode) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.ftbquests.editing_mode.enabled", new Object[] { player.func_145748_c_() }));
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.ftbquests.editing_mode.disabled", new Object[] { player.func_145748_c_() }));
        }
    }
}
