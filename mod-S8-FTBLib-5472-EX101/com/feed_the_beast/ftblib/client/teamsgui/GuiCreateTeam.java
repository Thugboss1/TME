// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client.teamsgui;

import com.feed_the_beast.ftblib.lib.gui.Widget;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import com.feed_the_beast.ftblib.lib.gui.TextBox;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.Button;
import com.feed_the_beast.ftblib.lib.EnumTeamColor;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;

public class GuiCreateTeam extends GuiBase
{
    private EnumTeamColor color;
    private final Button buttonAccept;
    private final Button buttonCancel;
    private final List<Button> colorButtons;
    private final TextBox textBoxId;
    
    public GuiCreateTeam() {
        this.setSize(162, 118);
        this.color = EnumTeamColor.NAME_MAP.getRandom(MathUtils.RAND);
        final int bwidth = this.width / 2 - 10;
        (this.buttonAccept = new SimpleTextButton(this, I18n.func_135052_a("gui.accept", new Object[0]), Icon.EMPTY) {
            @Override
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                if (!GuiCreateTeam.this.textBoxId.getText().isEmpty()) {
                    this.getGui().closeGui(false);
                    ClientUtils.execClientCommand("/team create " + GuiCreateTeam.this.textBoxId.getText() + " " + GuiCreateTeam.this.color.func_176610_l());
                }
            }
            
            @Override
            public boolean renderTitleInCenter() {
                return true;
            }
        }).setPosAndSize(this.width - bwidth - 9, this.height - 24, bwidth, 16);
        (this.buttonCancel = new SimpleTextButton(this, I18n.func_135052_a("gui.cancel", new Object[0]), Icon.EMPTY) {
            @Override
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                this.getGui().closeGui();
            }
            
            @Override
            public boolean renderTitleInCenter() {
                return true;
            }
        }).setPosAndSize(8, this.height - 24, bwidth, 16);
        (this.textBoxId = new TextBox(this) {
            @Override
            public void onTextChanged() {
                this.setText(StringUtils.getID(this.getText(), 14), false);
            }
        }).setPosAndSize(8, 8, this.width - 16, 16);
        this.textBoxId.writeText(Minecraft.func_71410_x().field_71439_g.func_146103_bH().getName().toLowerCase());
        this.textBoxId.ghostText = "Enter ID";
        this.textBoxId.textColor = this.color.getColor();
        this.textBoxId.setFocused(true);
        this.textBoxId.charLimit = 35;
        this.colorButtons = new ArrayList<Button>();
        int i = 0;
        for (final EnumTeamColor col : EnumTeamColor.NAME_MAP) {
            final Button b = new Button(this) {
                @Override
                public void onClicked(final MouseButton button) {
                    GuiCreateTeam.this.color = col;
                    GuiCreateTeam.this.textBoxId.textColor = GuiCreateTeam.this.color.getColor();
                }
                
                @Override
                public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
                    theme.drawPanelBackground(x, y, w, h);
                    col.getColor().withAlpha((GuiCreateTeam.this.color == col || this.isMouseOver()) ? 200 : 100).draw(x, y, w, h);
                }
            };
            b.setPosAndSize(8 + i % 5 * 30, 32 + i / 5 * 30, 25, 25);
            b.setTitle(col.getTextFormatting() + I18n.func_135052_a(col.getLangKey(), new Object[0]));
            this.colorButtons.add(b);
            ++i;
        }
    }
    
    @Override
    public void addWidgets() {
        this.add(this.buttonAccept);
        this.add(this.buttonCancel);
        this.addAll(this.colorButtons);
        this.add(this.textBoxId);
    }
}
