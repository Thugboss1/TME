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
import appeng.tile.spatial.TileSpatialIOPort;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiImgButton;
import appeng.container.implementations.ContainerSpatialIOPort;
import appeng.client.gui.AEBaseGui;

public class GuiSpatialIOPort extends AEBaseGui
{
    private final ContainerSpatialIOPort container;
    private GuiImgButton units;
    
    public GuiSpatialIOPort(final InventoryPlayer inventoryPlayer, final TileSpatialIOPort te) {
        super(new ContainerSpatialIOPort(inventoryPlayer, te));
        this.field_147000_g = 199;
        this.container = (ContainerSpatialIOPort)this.field_147002_h;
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
        this.field_146289_q.func_78276_b(GuiText.StoredPower.getLocal() + ": " + Platform.formatPowerLong(this.container.getCurrentPower(), false), 13, 21, 4210752);
        this.field_146289_q.func_78276_b(GuiText.MaxPower.getLocal() + ": " + Platform.formatPowerLong(this.container.getMaxPower(), false), 13, 31, 4210752);
        this.field_146289_q.func_78276_b(GuiText.RequiredPower.getLocal() + ": " + Platform.formatPowerLong(this.container.getRequiredPower(), false), 13, 73, 4210752);
        this.field_146289_q.func_78276_b(GuiText.Efficiency.getLocal() + ": " + this.container.getEfficency() / 100.0f + '%', 13, 83, 4210752);
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.SpatialIOPort.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96, 4210752);
        if (this.container.xSize != 0 && this.container.ySize != 0 && this.container.zSize != 0) {
            final String text = GuiText.SCSSize.getLocal() + ": " + this.container.xSize + "x" + this.container.ySize + "x" + this.container.zSize;
            this.field_146289_q.func_78276_b(text, 13, 93, 4210752);
        }
        else {
            this.field_146289_q.func_78276_b(GuiText.SCSSize.getLocal() + ": " + GuiText.SCSInvalid.getLocal(), 13, 93, 4210752);
        }
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/spatialio.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
