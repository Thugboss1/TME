// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command;

import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftblib.lib.EnumReloadType;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.events.ServerReloadEvent;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.FTBLibConfig;
import java.util.Iterator;
import java.util.Comparator;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.FTBLibCommon;
import java.util.HashSet;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdReload extends CmdBase
{
    private Collection<String> tab;
    
    public CmdReload(final String id, final Level l) {
        super(id, l);
        (this.tab = new HashSet<String>()).add("*");
        for (final ResourceLocation r : FTBLibCommon.RELOAD_IDS.keySet()) {
            this.tab.add(r.toString());
            this.tab.add(r.func_110624_b() + ":*");
        }
        this.tab = new ArrayList<String>(this.tab);
        ((ArrayList)this.tab).sort(null);
    }
    
    public CmdReload() {
        this(FTBLibConfig.general.replace_reload_command ? "reload" : "ftb_reload", Level.OP_OR_SP);
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        if (args.length == 1) {
            return func_175762_a(args, (Collection)this.tab);
        }
        return super.func_184883_a(server, sender, args, pos);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        ResourceLocation id = ServerReloadEvent.ALL;
        if (args.length >= 1) {
            if (args[0].indexOf(58) != -1) {
                id = new ResourceLocation(args[0]);
            }
            else if (!args[0].equals("*")) {
                id = new ResourceLocation(args[0] + ":*");
            }
        }
        FTBLibAPI.reloadServer(Universe.get(), sender, EnumReloadType.RELOAD_COMMAND, id);
    }
}
