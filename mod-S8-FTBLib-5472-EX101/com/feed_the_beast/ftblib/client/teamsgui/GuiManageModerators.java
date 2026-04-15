// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client.teamsgui;

import com.feed_the_beast.ftblib.net.MessageMyTeamAction;
import com.feed_the_beast.ftblib.lib.data.FTBLibTeamGuiActions;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.EnumTeamStatus;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.net.MessageMyTeamPlayerList;
import java.util.Collection;

public class GuiManageModerators extends GuiManagePlayersBase
{
    public GuiManageModerators(final Collection<MessageMyTeamPlayerList.Entry> m) {
        super(I18n.func_135052_a("team_action.ftblib.moderators", new Object[0]), m, (x$0, x$1) -> new ButtonPlayer(x$0, x$1));
    }
    
    private static class ButtonPlayer extends ButtonPlayerBase
    {
        private ButtonPlayer(final Panel panel, final MessageMyTeamPlayerList.Entry m) {
            super(panel, m);
        }
        
        @Override
        Color4I getPlayerColor() {
            return this.entry.status.isEqualOrGreaterThan(EnumTeamStatus.MOD) ? Color4I.getChatFormattingColor(TextFormatting.DARK_GREEN) : this.getDefaultPlayerColor();
        }
        
        @Override
        public void addMouseOverText(final List<String> list) {
            list.add(I18n.func_135052_a((this.entry.status.isEqualOrGreaterThan(EnumTeamStatus.MOD) ? EnumTeamStatus.MOD : EnumTeamStatus.MEMBER).getLangKey(), new Object[0]));
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            final NBTTagCompound data = new NBTTagCompound();
            data.func_74778_a("player", this.entry.name);
            if (this.entry.status.isEqualOrGreaterThan(EnumTeamStatus.MOD)) {
                data.func_74757_a("add", false);
                this.entry.status = EnumTeamStatus.MEMBER;
            }
            else {
                data.func_74757_a("add", true);
                this.entry.status = EnumTeamStatus.MOD;
            }
            new MessageMyTeamAction(FTBLibTeamGuiActions.MODERATORS.getId(), data).sendToServer();
            this.updateIcon();
        }
    }
}
