// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.commands.client;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.util.text.TextComponentString;
import de.keksuccino.fancymenu.menu.guiconstruction.GuiConstructor;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiLoader;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ICommand;

public class OpenGuiScreenCommand implements ICommand
{
    public String func_71517_b() {
        return "openguiscreen";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "";
    }
    
    public List<String> func_71514_a() {
        final List<String> l = new ArrayList<String>();
        l.add("/openguiscreen");
        return l;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length >= 1) {
            openGui(sender, args[0]);
        }
    }
    
    private static int openGui(final ICommandSender sender, final String menuIdentifierOrCustomGuiName) {
        ClientExecutor.execute(() -> {
            try {
                if (CustomGuiLoader.guiExists(menuIdentifierOrCustomGuiName)) {
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)CustomGuiLoader.getGui(menuIdentifierOrCustomGuiName, Minecraft.func_71410_x().field_71462_r, null));
                }
                else {
                    final GuiScreen s = GuiConstructor.tryToConstruct(MenuCustomization.getValidMenuIdentifierFor(menuIdentifierOrCustomGuiName));
                    if (s != null) {
                        Minecraft.func_71410_x().func_147108_a(s);
                    }
                    else {
                        new TextComponentString("§c" + Locals.localize("fancymenu.commands.openguiscreen.cannotopen", new String[0]));
                        final TextComponentString textComponentString;
                        sender.func_145747_a((ITextComponent)textComponentString);
                    }
                }
            }
            catch (final Exception e) {
                new TextComponentString("§c" + Locals.localize("fancymenu.commands.openguiscreen.error", new String[0]));
                final TextComponentString textComponentString2;
                sender.func_145747_a((ITextComponent)textComponentString2);
                e.printStackTrace();
            }
            return;
        });
        return 1;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        final List<String> l = new ArrayList<String>();
        if (args.length == 1) {
            l.add("<menu_identifier>");
        }
        return l;
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return false;
    }
    
    public int compareTo(final ICommand o) {
        return 0;
    }
}
