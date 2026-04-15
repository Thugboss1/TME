// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import net.minecraftforge.fluids.FluidStack;
import cofh.core.util.helpers.StringHelper;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementBase;
import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.element.ElementSimple;
import net.minecraft.inventory.Container;
import cofh.core.gui.container.ContainerTileAugmentable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementButton;
import cofh.thermalexpansion.block.device.TileFluidBuffer;
import net.minecraft.util.ResourceLocation;

public class GuiFluidBuffer extends GuiDeviceBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/device/fluid_buffer.png";
    public static final ResourceLocation TEXTURE;
    private TileFluidBuffer myTile;
    private ElementButton decInput;
    private ElementButton incInput;
    private ElementButton decOutput;
    private ElementButton incOutput;
    private ElementButton[] lock;
    
    public GuiFluidBuffer(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerTileAugmentable(inventory, tile), tile, inventory.field_70458_d, GuiFluidBuffer.TEXTURE);
        this.lock = new ElementButton[3];
        this.generateInfo("tab.thermalexpansion.device.fluid_buffer");
        this.myTile = (TileFluidBuffer)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final ElementSimple infoInput = (ElementSimple)new ElementSimple((GuiContainerCore)this, 24, 16).setSize(20, 20).setTexture("cofh:textures/gui/elements/info_input.png", 20, 20);
        final ElementSimple infoOutput = (ElementSimple)new ElementSimple((GuiContainerCore)this, 132, 16).setSize(20, 20).setTexture("cofh:textures/gui/elements/info_output.png", 20, 20);
        this.addElement((ElementBase)infoInput);
        this.addElement((ElementBase)infoOutput);
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 62, 19, (IFluidTank)this.myTile.getTank(0)).setGauge(0).setAlwaysShow(true).setSmall());
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 80, 19, (IFluidTank)this.myTile.getTank(1)).setGauge(0).setAlwaysShow(true).setSmall());
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 98, 19, (IFluidTank)this.myTile.getTank(2)).setGauge(0).setAlwaysShow(true).setSmall());
        this.decInput = new ElementButton((GuiContainerCore)this, 19, 56, "DecInput", 176, 0, 176, 14, 176, 28, 14, 14, "thermalexpansion:textures/gui/device/fluid_buffer.png").setToolTipLocalized(true);
        this.incInput = new ElementButton((GuiContainerCore)this, 35, 56, "IncInput", 190, 0, 190, 14, 190, 28, 14, 14, "thermalexpansion:textures/gui/device/fluid_buffer.png").setToolTipLocalized(true);
        this.decOutput = new ElementButton((GuiContainerCore)this, 127, 56, "DecOutput", 176, 0, 176, 14, 176, 28, 14, 14, "thermalexpansion:textures/gui/device/fluid_buffer.png").setToolTipLocalized(true);
        this.incOutput = new ElementButton((GuiContainerCore)this, 143, 56, "IncOutput", 190, 0, 190, 14, 190, 28, 14, 14, "thermalexpansion:textures/gui/device/fluid_buffer.png").setToolTipLocalized(true);
        this.addElement((ElementBase)this.decInput);
        this.addElement((ElementBase)this.incInput);
        this.addElement((ElementBase)this.decOutput);
        this.addElement((ElementBase)this.incOutput);
        for (int i = 0; i < this.lock.length; ++i) {
            this.addElement((ElementBase)(this.lock[i] = new ElementButton((GuiContainerCore)this, 62 + i * 18, 54, "Lock" + i, 176, 48, 176, 64, 176, 80, 16, 16, "thermalexpansion:textures/gui/device/fluid_buffer.png").setToolTipLocalized(true)));
        }
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        int change;
        int change2;
        if (GuiScreen.func_146272_n()) {
            change = 1000;
            change2 = 100;
            if (GuiScreen.func_146271_m()) {
                change *= 10;
                change2 *= 10;
            }
        }
        else if (GuiScreen.func_146271_m()) {
            change = 5;
            change2 = 1;
        }
        else {
            change = 50;
            change2 = 10;
        }
        change = MathHelper.clamp(change, 1, 8000);
        change2 = MathHelper.clamp(change2, 1, 8000);
        if (this.myTile.amountInput > 0) {
            this.decInput.setActive();
            this.decInput.setToolTip(StringHelper.localize("gui.thermalexpansion.device.item_buffer.decInput") + " " + StringHelper.formatNumber((long)change) + "/" + StringHelper.formatNumber((long)change2));
        }
        else {
            this.decInput.setDisabled();
            this.decInput.clearToolTip();
        }
        if (this.myTile.amountInput < 8000) {
            this.incInput.setActive();
            this.incInput.setToolTip(StringHelper.localize("gui.thermalexpansion.device.item_buffer.incInput") + " " + StringHelper.formatNumber((long)change) + "/" + StringHelper.formatNumber((long)change2));
        }
        else {
            this.incInput.setDisabled();
            this.incInput.clearToolTip();
        }
        if (this.myTile.amountOutput > 0) {
            this.decOutput.setActive();
            this.decOutput.setToolTip(StringHelper.localize("gui.thermalexpansion.device.item_buffer.decOutput") + " " + StringHelper.formatNumber((long)change) + "/" + StringHelper.formatNumber((long)change2));
        }
        else {
            this.decOutput.setDisabled();
            this.decOutput.clearToolTip();
        }
        if (this.myTile.amountOutput < 8000) {
            this.incOutput.setActive();
            this.incOutput.setToolTip(StringHelper.localize("gui.thermalexpansion.device.item_buffer.incOutput") + " " + StringHelper.formatNumber((long)change) + "/" + StringHelper.formatNumber((long)change2));
        }
        else {
            this.incOutput.setDisabled();
            this.incOutput.clearToolTip();
        }
        for (int i = 0; i < this.lock.length; ++i) {
            if (this.myTile.getTank(i).getFluid() == null) {
                this.lock[i].setDisabled();
            }
            else {
                this.lock[i].setActive();
            }
            if (this.myTile.locks[i]) {
                final FluidStack fluid = this.myTile.getTank(i).getFluid();
                final String color = fluid.getFluid().getRarity().field_77937_e.toString();
                this.lock[i].setToolTip(StringHelper.localize("info.cofh.locked") + ": " + color + StringHelper.localize(fluid.getFluid().getLocalizedName(fluid)) + "§r");
                this.lock[i].setSheetX(176);
                this.lock[i].setHoverX(176);
            }
            else {
                this.lock[i].setToolTip(StringHelper.localize("info.cofh.unlocked"));
                this.lock[i].setSheetX(192);
                this.lock[i].setHoverX(192);
            }
        }
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        int change;
        float pitch;
        if (GuiScreen.func_146272_n()) {
            change = 1000;
            pitch = 0.9f;
            if (mouseButton == 1) {
                change = 100;
                pitch = 0.8f;
            }
            if (GuiScreen.func_146271_m()) {
                change *= 10;
            }
        }
        else if (GuiScreen.func_146271_m()) {
            change = 5;
            pitch = 0.5f;
            if (mouseButton == 1) {
                change = 1;
                pitch = 0.4f;
            }
        }
        else {
            change = 50;
            pitch = 0.7f;
            if (mouseButton == 1) {
                change = 10;
                pitch = 0.6f;
            }
        }
        change = MathHelper.clamp(change, 1, 8000);
        final int curInput = this.myTile.amountInput;
        final int curOutput = this.myTile.amountOutput;
        final boolean[] curLocks = this.myTile.locks.clone();
        switch (buttonName) {
            case "DecInput": {
                final TileFluidBuffer myTile = this.myTile;
                myTile.amountInput -= change;
                pitch -= 0.1f;
                break;
            }
            case "IncInput": {
                final TileFluidBuffer myTile2 = this.myTile;
                myTile2.amountInput += change;
                pitch += 0.1f;
                break;
            }
            case "DecOutput": {
                final TileFluidBuffer myTile3 = this.myTile;
                myTile3.amountOutput -= change;
                pitch -= 0.1f;
                break;
            }
            case "IncOutput": {
                final TileFluidBuffer myTile4 = this.myTile;
                myTile4.amountOutput += change;
                pitch += 0.1f;
                break;
            }
            case "Lock0": {
                this.myTile.locks[0] = !this.myTile.locks[0];
                pitch = (this.myTile.locks[0] ? 0.8f : 0.4f);
                break;
            }
            case "Lock1": {
                this.myTile.locks[1] = !this.myTile.locks[1];
                pitch = (this.myTile.locks[1] ? 0.8f : 0.4f);
                break;
            }
            case "Lock2": {
                this.myTile.locks[2] = !this.myTile.locks[2];
                pitch = (this.myTile.locks[2] ? 0.8f : 0.4f);
                break;
            }
        }
        playClickSound(pitch);
        this.myTile.sendModePacket();
        this.myTile.amountInput = curInput;
        this.myTile.amountOutput = curOutput;
        this.myTile.locks = curLocks;
    }
    
    protected void func_146979_b(final int x, final int y) {
        final String input = StringHelper.formatNumber((long)this.myTile.amountInput) + " mB";
        final String output = StringHelper.formatNumber((long)this.myTile.amountOutput) + " mB";
        this.field_146289_q.func_78276_b(input, this.getCenteredOffset(input, 34), 42, 4210752);
        this.field_146289_q.func_78276_b(output, this.getCenteredOffset(output, 142), 42, 4210752);
        super.func_146979_b(x, y);
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/device/fluid_buffer.png");
    }
}
