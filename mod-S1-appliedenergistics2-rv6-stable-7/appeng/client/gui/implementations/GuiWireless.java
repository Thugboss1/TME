// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.util.Platform;
import appeng.core.localization.GuiText;
import appeng.api.config.Settings;
import java.io.IOException;
import appeng.core.AEConfig;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.inventory.Container;
import appeng.container.implementations.ContainerWireless;
import appeng.tile.networking.TileWireless;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiImgButton;
import appeng.client.gui.AEBaseGui;

public class GuiWireless extends AEBaseGui
{
    private GuiImgButton units;
    
    public GuiWireless(final InventoryPlayer inventoryPlayer, final TileWireless te) {
        super(new ContainerWireless(inventoryPlayer, te));
        this.field_147000_g = 166;
    }
    
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        final boolean backwards = Mouse.isButtonDown(1);
        if (btn == this.units) {
            AEConfig.instance().nextPowerUnit(backwards);
            this.units.set(AEConfig.instance().selectedPowerUnit());
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.units = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 8, Settings.POWER_UNITS, AEConfig.instance().selectedPowerUnit());
        this.field_146292_n.add(this.units);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.Wireless.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
        final ContainerWireless cw = (ContainerWireless)this.field_147002_h;
        if (cw.getRange() > 0L) {
            final String firstMessage = GuiText.Range.getLocal() + ": " + cw.getRange() / 10.0 + " m";
            final String secondMessage = GuiText.PowerUsageRate.getLocal() + ": " + Platform.formatPowerLong(cw.getDrain(), true);
            final int strWidth = Math.max(this.field_146289_q.func_78256_a(firstMessage), this.field_146289_q.func_78256_a(secondMessage));
            final int cOffset = this.field_146999_f / 2 - strWidth / 2;
            this.field_146289_q.func_78276_b(firstMessage, cOffset, 20, 4210752);
            this.field_146289_q.func_78276_b(secondMessage, cOffset, 32, 4210752);
        }
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/wireless.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
