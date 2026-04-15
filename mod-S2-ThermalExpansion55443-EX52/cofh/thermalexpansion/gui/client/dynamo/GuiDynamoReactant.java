// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.dynamo;

import cofh.core.gui.element.ElementDualScaled;
import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementBase;
import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.element.ElementEnergyStored;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.dynamo.ContainerDynamoReactant;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;

public class GuiDynamoReactant extends GuiDynamoBase
{
    public static final ResourceLocation TEXTURE;
    
    public GuiDynamoReactant(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerDynamoReactant(inventory, tile), tile, inventory.field_70458_d, GuiDynamoReactant.TEXTURE);
        this.generateInfo("tab.thermalexpansion.dynamo.reactant");
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 80, 18, this.baseTile.getEnergyStorage()));
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.baseTile.getTank(0)));
        this.duration = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 115, 35).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_flame_green.png", 32, 16));
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/dynamo/reactant.png");
    }
}
