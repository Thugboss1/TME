// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.client;

import net.minecraft.command.CommandException;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import java.util.Iterator;
import net.minecraft.advancements.Criterion;
import java.util.Map;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.GuiScreen;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiButtonListBase;
import net.minecraft.advancements.Advancement;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CommandListAdvancements extends CmdBase
{
    public CommandListAdvancements() {
        super("list_advancements", Level.ALL);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!(sender instanceof EntityPlayer)) {
            return;
        }
        if (!Minecraft.func_71410_x().field_71439_g.func_184812_l_()) {
            return;
        }
        final List<Advancement> list = new ArrayList<Advancement>();
        for (final Advancement a : Minecraft.func_71410_x().field_71439_g.field_71174_a.func_191982_f().func_194229_a().func_192089_c()) {
            if (a.func_192068_c() != null) {
                list.add(a);
            }
        }
        list.sort((o1, o2) -> o1.func_192068_c().func_192297_a().func_150260_c().compareToIgnoreCase(o2.func_192068_c().func_192297_a().func_150260_c()));
        final GuiButtonListBase gui = new GuiButtonListBase() {
            @Override
            public void addButtons(final Panel panel) {
                for (final Advancement advancement : list) {
                    panel.add(new SimpleTextButton(panel, advancement.func_192068_c().func_192297_a().func_150254_d(), ItemIcon.getItemIcon(advancement.func_192068_c().func_192298_b())) {
                        @Override
                        public void onClicked(final MouseButton button) {
                            GuiHelper.playClickSound();
                            GuiScreen.func_146275_d(advancement.func_192067_g().toString());
                            this.closeGui();
                        }
                        
                        @Override
                        public void addMouseOverText(final List<String> list) {
                            super.addMouseOverText(list);
                            list.add(TextFormatting.GRAY + advancement.func_192067_g().toString());
                            for (final Map.Entry<String, Criterion> entry : advancement.func_192073_f().entrySet()) {
                                list.add(TextFormatting.DARK_GRAY + "- " + entry.getKey());
                            }
                        }
                    });
                }
            }
        };
        gui.setTitle(I18n.func_135052_a("gui.advancements", new Object[0]));
        gui.setHasSearchBox(true);
        gui.openGuiLater();
    }
}
