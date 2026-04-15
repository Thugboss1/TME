// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.container.slot.AppEngSlot;
import appeng.api.config.ActionItems;
import appeng.api.config.ItemSubstitution;
import appeng.api.config.Settings;
import appeng.core.localization.GuiText;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.client.gui.GuiButton;
import appeng.container.implementations.ContainerMEMonitorable;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiImgButton;
import appeng.client.gui.widgets.GuiTabButton;
import appeng.container.implementations.ContainerPatternTerm;

public class GuiPatternTerm extends GuiMEMonitorable
{
    private static final String BACKGROUND_CRAFTING_MODE = "guis/pattern.png";
    private static final String BACKGROUND_PROCESSING_MODE = "guis/pattern2.png";
    private static final String SUBSITUTION_DISABLE = "0";
    private static final String SUBSITUTION_ENABLE = "1";
    private static final String CRAFTMODE_CRFTING = "1";
    private static final String CRAFTMODE_PROCESSING = "0";
    private final ContainerPatternTerm container;
    private GuiTabButton tabCraftButton;
    private GuiTabButton tabProcessButton;
    private GuiImgButton substitutionsEnabledBtn;
    private GuiImgButton substitutionsDisabledBtn;
    private GuiImgButton encodeBtn;
    private GuiImgButton clearBtn;
    
    public GuiPatternTerm(final InventoryPlayer inventoryPlayer, final ITerminalHost te) {
        super(inventoryPlayer, te, new ContainerPatternTerm(inventoryPlayer, te));
        this.container = (ContainerPatternTerm)this.field_147002_h;
        this.setReservedSpace(81);
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) {
        super.func_146284_a(btn);
        try {
            if (this.tabCraftButton == btn || this.tabProcessButton == btn) {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("PatternTerminal.CraftMode", (this.tabProcessButton == btn) ? GuiPatternTerm.CRAFTMODE_CRFTING : GuiPatternTerm.CRAFTMODE_PROCESSING));
            }
            if (this.encodeBtn == btn) {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("PatternTerminal.Encode", "1"));
            }
            if (this.clearBtn == btn) {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("PatternTerminal.Clear", "1"));
            }
            if (this.substitutionsEnabledBtn == btn || this.substitutionsDisabledBtn == btn) {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("PatternTerminal.Substitute", (this.substitutionsEnabledBtn == btn) ? GuiPatternTerm.SUBSITUTION_DISABLE : GuiPatternTerm.SUBSITUTION_ENABLE));
            }
        }
        catch (final IOException e) {
            AELog.error(e);
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.tabCraftButton = new GuiTabButton(this.field_147003_i + 173, this.field_147009_r + this.field_147000_g - 177, new ItemStack(Blocks.field_150462_ai), GuiText.CraftingPattern.getLocal(), this.field_146296_j);
        this.field_146292_n.add(this.tabCraftButton);
        this.tabProcessButton = new GuiTabButton(this.field_147003_i + 173, this.field_147009_r + this.field_147000_g - 177, new ItemStack(Blocks.field_150460_al), GuiText.ProcessingPattern.getLocal(), this.field_146296_j);
        this.field_146292_n.add(this.tabProcessButton);
        (this.substitutionsEnabledBtn = new GuiImgButton(this.field_147003_i + 84, this.field_147009_r + this.field_147000_g - 163, Settings.ACTIONS, ItemSubstitution.ENABLED)).setHalfSize(true);
        this.field_146292_n.add(this.substitutionsEnabledBtn);
        (this.substitutionsDisabledBtn = new GuiImgButton(this.field_147003_i + 84, this.field_147009_r + this.field_147000_g - 163, Settings.ACTIONS, ItemSubstitution.DISABLED)).setHalfSize(true);
        this.field_146292_n.add(this.substitutionsDisabledBtn);
        (this.clearBtn = new GuiImgButton(this.field_147003_i + 74, this.field_147009_r + this.field_147000_g - 163, Settings.ACTIONS, ActionItems.CLOSE)).setHalfSize(true);
        this.field_146292_n.add(this.clearBtn);
        this.encodeBtn = new GuiImgButton(this.field_147003_i + 147, this.field_147009_r + this.field_147000_g - 142, Settings.ACTIONS, ActionItems.ENCODE);
        this.field_146292_n.add(this.encodeBtn);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        if (this.container.isCraftingMode()) {
            this.tabCraftButton.field_146125_m = true;
            this.tabProcessButton.field_146125_m = false;
            if (this.container.substitute) {
                this.substitutionsEnabledBtn.field_146125_m = true;
                this.substitutionsDisabledBtn.field_146125_m = false;
            }
            else {
                this.substitutionsEnabledBtn.field_146125_m = false;
                this.substitutionsDisabledBtn.field_146125_m = true;
            }
        }
        else {
            this.tabCraftButton.field_146125_m = false;
            this.tabProcessButton.field_146125_m = true;
            this.substitutionsEnabledBtn.field_146125_m = false;
            this.substitutionsDisabledBtn.field_146125_m = false;
        }
        super.drawFG(offsetX, offsetY, mouseX, mouseY);
        this.field_146289_q.func_78276_b(GuiText.PatternTerminal.getLocal(), 8, this.field_147000_g - 96 + 2 - this.getReservedSpace(), 4210752);
    }
    
    @Override
    protected String getBackground() {
        if (this.container.isCraftingMode()) {
            return "guis/pattern.png";
        }
        return "guis/pattern2.png";
    }
    
    @Override
    protected void repositionSlot(final AppEngSlot s) {
        final int offsetPlayerSide = s.isPlayerSide() ? 5 : 3;
        s.field_75221_f = s.getY() + this.field_147000_g - 78 - offsetPlayerSide;
    }
}
