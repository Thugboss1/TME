// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client.teamsgui;

import com.feed_the_beast.ftblib.lib.EnumTeamStatus;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.gui.WidgetType;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import java.util.Comparator;
import java.util.ArrayList;
import net.minecraft.client.resources.I18n;
import java.util.Collection;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiButtonListBase;

public class GuiSelectTeam extends GuiButtonListBase
{
    private final boolean canCreate;
    private final List<PublicTeamData> teams;
    
    public GuiSelectTeam(final Collection<PublicTeamData> teams0, final boolean c) {
        this.setTitle(I18n.func_135052_a("team_action.ftblib.select_team", new Object[0]));
        this.setHasSearchBox(true);
        (this.teams = new ArrayList<PublicTeamData>(teams0)).sort(null);
        this.canCreate = c;
    }
    
    @Override
    public void addButtons(final Panel panel) {
        panel.add(new ButtonCreateTeam(panel, this.canCreate));
        for (final PublicTeamData t : this.teams) {
            panel.add(new ButtonTeam(panel, t));
        }
    }
    
    private static class ButtonCreateTeam extends SimpleTextButton
    {
        private final boolean canCreate;
        
        private ButtonCreateTeam(final Panel panel, final boolean c) {
            super(panel, I18n.func_135052_a("team_action.ftblib.create_team", new Object[0]), GuiIcons.ADD);
            this.canCreate = c;
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            new GuiCreateTeam().openGui();
        }
        
        @Override
        public WidgetType getWidgetType() {
            return this.canCreate ? WidgetType.mouseOver(this.isMouseOver()) : WidgetType.DISABLED;
        }
    }
    
    private static class ButtonTeam extends SimpleTextButton
    {
        private final PublicTeamData team;
        
        private ButtonTeam(final Panel panel, final PublicTeamData t) {
            super(panel, t.displayName.func_150260_c(), t.icon.withBorder(t.color.getColor(), false));
            this.team = t;
            if (this.team.type == PublicTeamData.Type.REQUESTING_INVITE) {
                this.setTitle(TextFormatting.AQUA + this.getTitle());
            }
            else if (this.team.type == PublicTeamData.Type.ENEMY) {
                this.setTitle(TextFormatting.RED + this.getTitle());
            }
            else if (this.team.type == PublicTeamData.Type.CAN_JOIN) {
                this.setTitle(TextFormatting.GREEN + this.getTitle());
            }
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            if (this.team.type == PublicTeamData.Type.CAN_JOIN) {
                ClientUtils.execClientCommand("/team join " + this.team.getId());
                this.getGui().closeGui();
            }
            else if (this.team.type != PublicTeamData.Type.ENEMY && this.team.type != PublicTeamData.Type.REQUESTING_INVITE) {
                ClientUtils.execClientCommand("/team request_invite " + this.team.getId());
                this.team.type = PublicTeamData.Type.REQUESTING_INVITE;
                this.setTitle(TextFormatting.AQUA + this.getTitle());
                this.parent.alignWidgets();
            }
        }
        
        @Override
        public void addMouseOverText(final List<String> list) {
            if (!this.team.description.isEmpty()) {
                list.add(TextFormatting.ITALIC + this.team.description);
            }
            if (this.team.type == PublicTeamData.Type.REQUESTING_INVITE) {
                list.add(TextFormatting.GRAY + I18n.func_135052_a("ftblib.lang.team_status.requesting_invite", new Object[0]));
            }
            else if (this.team.type == PublicTeamData.Type.ENEMY) {
                list.add(TextFormatting.GRAY + I18n.func_135052_a(EnumTeamStatus.ENEMY.getLangKey(), new Object[0]));
            }
            else {
                list.add(TextFormatting.GRAY + I18n.func_135052_a((this.team.type == PublicTeamData.Type.CAN_JOIN) ? "ftblib.lang.team.gui.join_team" : "ftblib.lang.team.gui.request_invite", new Object[] { this.team.color.getTextFormatting() + this.team.getId() + TextFormatting.GRAY }));
            }
        }
        
        @Override
        public WidgetType getWidgetType() {
            return (this.team.type == PublicTeamData.Type.ENEMY) ? WidgetType.DISABLED : WidgetType.mouseOver(this.isMouseOver());
        }
    }
}
