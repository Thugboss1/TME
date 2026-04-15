// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.storage;

import net.minecraftforge.fluids.FluidStack;
import cofh.core.util.helpers.StringHelper;
import cofh.core.gui.element.ElementBase;
import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.tab.TabInfo;
import cofh.api.core.ISecurable;
import cofh.core.gui.element.tab.TabSecurity;
import cofh.api.tileentity.IRedstoneControl;
import cofh.core.gui.element.tab.TabRedstoneControl;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.inventory.Container;
import cofh.core.gui.container.ContainerTileAugmentable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementButton;
import cofh.core.gui.element.tab.TabBase;
import java.util.UUID;
import cofh.thermalexpansion.block.storage.TileTank;
import net.minecraft.util.ResourceLocation;
import cofh.core.gui.GuiContainerCore;

public class GuiTank extends GuiContainerCore
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/storage/tank.png";
    public static final ResourceLocation TEXTURE;
    protected TileTank baseTile;
    protected UUID playerName;
    protected TabBase redstoneTab;
    protected TabBase securityTab;
    private ElementButton output;
    private ElementButton lock;
    
    public GuiTank(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerTileAugmentable(inventory, tile), GuiTank.TEXTURE);
        this.baseTile = (TileTank)tile;
        this.name = this.baseTile.func_70005_c_();
        this.playerName = SecurityHelper.getID(inventory.field_70458_d);
        this.generateInfo("tab.thermalexpansion.storage.tank");
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.redstoneTab = this.addTab((TabBase)new TabRedstoneControl((GuiContainerCore)this, (IRedstoneControl)this.baseTile));
        (this.securityTab = this.addTab((TabBase)new TabSecurity((GuiContainerCore)this, (ISecurable)this.baseTile, this.playerName))).setVisible(this.baseTile.enableSecurity() && this.baseTile.isSecured());
        if (!this.myInfo.isEmpty()) {
            this.addTab((TabBase)new TabInfo((GuiContainerCore)this, this.myInfo));
        }
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 80, 19, (IFluidTank)this.baseTile.getTank()).setMedium().setGauge(0).setAlwaysShow(true).setInfinite(this.baseTile.isCreative));
        this.output = new ElementButton((GuiContainerCore)this, 35, 41, "Output", 176, 0, 176, 16, 176, 32, 16, 16, "thermalexpansion:textures/gui/storage/tank.png").setToolTipLocalized(true);
        this.lock = new ElementButton((GuiContainerCore)this, 125, 41, "Lock", 176, 48, 176, 64, 176, 80, 16, 16, "thermalexpansion:textures/gui/storage/tank.png").setToolTipLocalized(true);
        this.addElement((ElementBase)this.output);
        this.addElement((ElementBase)this.lock);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (!this.baseTile.canAccess()) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
        this.redstoneTab.setVisible(this.baseTile.hasRedstoneControl());
        this.securityTab.setVisible(this.baseTile.enableSecurity() && this.baseTile.isSecured());
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        if (this.baseTile.getTransferOut()) {
            this.output.setToolTip(StringHelper.localize("gui.cofh.transferOutEnabled"));
            this.output.setSheetX(176);
            this.output.setHoverX(176);
        }
        else {
            this.output.setToolTip(StringHelper.localize("gui.cofh.transferOutDisabled"));
            this.output.setSheetX(192);
            this.output.setHoverX(192);
        }
        if (this.baseTile.getTankFluid() == null) {
            this.lock.setDisabled();
        }
        else {
            this.lock.setActive();
        }
        if (this.baseTile.isLocked()) {
            final FluidStack fluid = this.baseTile.getTankFluid();
            final String color = fluid.getFluid().getRarity().field_77937_e.toString();
            this.lock.setToolTip(StringHelper.localize("info.cofh.locked") + ": " + color + StringHelper.localize(fluid.getFluid().getLocalizedName(fluid)) + "§r");
            this.lock.setSheetX(176);
            this.lock.setHoverX(176);
        }
        else {
            this.lock.setToolTip(StringHelper.localize("info.cofh.unlocked"));
            this.lock.setSheetX(192);
            this.lock.setHoverX(192);
        }
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        if (buttonName.equalsIgnoreCase("Output")) {
            if (this.baseTile.setTransferOut(!this.baseTile.getTransferOut())) {
                playClickSound(this.baseTile.getTransferOut() ? 0.8f : 0.4f);
            }
        }
        else if (buttonName.equalsIgnoreCase("Lock")) {
            this.baseTile.toggleLock();
            playClickSound(this.baseTile.isLocked() ? 0.8f : 0.4f);
            this.baseTile.sendModePacket();
            this.baseTile.toggleLock();
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/storage/tank.png");
    }
}
