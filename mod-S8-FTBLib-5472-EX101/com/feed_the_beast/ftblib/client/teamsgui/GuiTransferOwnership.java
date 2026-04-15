// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client.teamsgui;

import com.feed_the_beast.ftblib.net.MessageMyTeamAction;
import com.feed_the_beast.ftblib.lib.data.FTBLibTeamGuiActions;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.net.MessageMyTeamPlayerList;
import java.util.Collection;

public class GuiTransferOwnership extends GuiManagePlayersBase
{
    public GuiTransferOwnership(final Collection<MessageMyTeamPlayerList.Entry> m) {
        super(I18n.func_135052_a("team_action.ftblib.transfer_ownership", new Object[0]), m, (x$0, x$1) -> new ButtonPlayer(x$0, x$1));
    }
    
    private static class ButtonPlayer extends ButtonPlayerBase
    {
        private ButtonPlayer(final Panel panel, final MessageMyTeamPlayerList.Entry m) {
            super(panel, m);
        }
        
        @Override
        public void addMouseOverText(final List<String> list) {
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            this.getGui().openYesNo(I18n.func_135052_a("team_action.ftblib.transfer_ownership", new Object[0]) + "?", Minecraft.func_71410_x().func_110432_I().func_111285_a() + " => " + this.entry.name, () -> {
                this.getGui().closeGui(false);
                final NBTTagCompound data = new NBTTagCompound();
                data.func_74778_a("player", this.entry.name);
                new MessageMyTeamAction(FTBLibTeamGuiActions.TRANSFER_OWNERSHIP.getId(), data).sendToServer();
            });
        }
    }
}
