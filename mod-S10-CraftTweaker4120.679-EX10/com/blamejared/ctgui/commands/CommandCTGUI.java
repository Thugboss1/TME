// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.commands;

import net.minecraftforge.fml.common.eventhandler.Event;
import com.blamejared.ctgui.api.events.CTGUIEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import java.util.Collection;
import java.util.ArrayList;
import com.blamejared.ctgui.api.GuiRegistry;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import java.util.Collections;
import java.util.List;
import net.minecraft.command.CommandBase;

public class CommandCTGUI extends CommandBase
{
    public String func_71517_b() {
        return "CTGUI";
    }
    
    public List<String> func_71514_a() {
        return Collections.singletonList(this.func_71517_b().toLowerCase());
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "CTGUI <id>";
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        if (args.length != 1) {
            return super.func_184883_a(server, sender, args, targetPos);
        }
        return func_175762_a(args, (Collection)new ArrayList(GuiRegistry.getGuiMap().keySet()));
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 0 || GuiRegistry.getID(args[0]) == Integer.MIN_VALUE) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Invalid ID!"));
            return;
        }
        if (sender instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)sender;
            MinecraftForge.EVENT_BUS.post((Event)new CTGUIEvent(player, player.field_70170_p, args[0]));
        }
    }
}
