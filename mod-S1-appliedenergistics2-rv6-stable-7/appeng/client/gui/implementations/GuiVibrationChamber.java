// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import net.minecraft.client.renderer.GlStateManager;
import appeng.core.localization.GuiText;
import appeng.container.interfaces.IProgressProvider;
import net.minecraft.inventory.Container;
import appeng.tile.misc.TileVibrationChamber;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiProgressBar;
import appeng.container.implementations.ContainerVibrationChamber;
import appeng.client.gui.AEBaseGui;

public class GuiVibrationChamber extends AEBaseGui
{
    private final ContainerVibrationChamber cvc;
    private GuiProgressBar pb;
    
    public GuiVibrationChamber(final InventoryPlayer inventoryPlayer, final TileVibrationChamber te) {
        super(new ContainerVibrationChamber(inventoryPlayer, te));
        this.cvc = (ContainerVibrationChamber)this.field_147002_h;
        this.field_147000_g = 166;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.pb = new GuiProgressBar(this.cvc, "guis/vibchamber.png", 99, 36, 176, 14, 6, 18, GuiProgressBar.Direction.VERTICAL);
        this.field_146292_n.add(this.pb);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.VibrationChamber.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
        this.pb.setFullMsg(5.0 * this.cvc.getCurrentProgress() / 25.0 + " AE/t");
        if (this.cvc.getRemainingBurnTime() > 0) {
            final int i1 = this.cvc.getRemainingBurnTime() * 12 / 100;
            this.bindTexture("guis/vibchamber.png");
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            final int l = -15;
            final int k = 25;
            this.func_73729_b(81, 33 - i1, 176, 12 - i1, 14, i1 + 2);
        }
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/vibchamber.png");
        this.pb.field_146128_h = 99 + this.field_147003_i;
        this.pb.field_146129_i = 36 + this.field_147009_r;
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
