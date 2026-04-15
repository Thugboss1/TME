// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.commands.client;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ICommand;

public class CloseGuiScreenCommand implements ICommand
{
    public String func_71517_b() {
        return "closeguiscreen";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "";
    }
    
    public List<String> func_71514_a() {
        final List<String> l = new ArrayList<String>();
        l.add("/closeguiscreen");
        return l;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return false;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        closeGui(sender);
    }
    
    private static int closeGui(final ICommandSender sender) {
        ClientExecutor.execute(() -> {
            try {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)null);
            }
            catch (final Exception e) {
                sender.func_145747_a((ITextComponent)new TextComponentString("Error while executing command!"));
                e.printStackTrace();
            }
            return;
        });
        return 1;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return new ArrayList<String>();
    }
    
    public int compareTo(final ICommand o) {
        return 0;
    }
}
