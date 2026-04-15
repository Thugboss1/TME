// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.core.localization.GuiText;
import appeng.client.gui.widgets.GuiImgButton;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.container.interfaces.IProgressProvider;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.tile.crafting.TileMolecularAssembler;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiProgressBar;
import appeng.container.implementations.ContainerMAC;

public class GuiMAC extends GuiUpgradeable
{
    private final ContainerMAC container;
    private GuiProgressBar pb;
    
    public GuiMAC(final InventoryPlayer inventoryPlayer, final TileMolecularAssembler te) {
        super(new ContainerMAC(inventoryPlayer, te));
        this.field_147000_g = 197;
        this.container = (ContainerMAC)this.field_147002_h;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.pb = new GuiProgressBar(this.container, "guis/mac.png", 139, 36, 148, 201, 6, 18, GuiProgressBar.Direction.VERTICAL);
        this.field_146292_n.add(this.pb);
    }
    
    @Override
    protected void addButtons() {
        this.redstoneMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 8, Settings.REDSTONE_CONTROLLED, RedstoneMode.IGNORE);
        this.field_146292_n.add(this.redstoneMode);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.pb.setFullMsg(this.container.getCurrentProgress() + "%");
        super.drawFG(offsetX, offsetY, mouseX, mouseY);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.pb.field_146128_h = 148 + this.field_147003_i;
        this.pb.field_146129_i = 48 + this.field_147009_r;
        super.drawBG(offsetX, offsetY, mouseX, mouseY);
    }
    
    @Override
    protected String getBackground() {
        return "guis/mac.png";
    }
    
    @Override
    protected GuiText getName() {
        return GuiText.MolecularAssembler;
    }
}
