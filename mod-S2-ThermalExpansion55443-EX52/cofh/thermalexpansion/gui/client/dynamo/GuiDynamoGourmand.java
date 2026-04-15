// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.dynamo;

import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementBase;
import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.element.ElementEnergyStored;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.dynamo.ContainerDynamoGourmand;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;

public class GuiDynamoGourmand extends GuiDynamoBase
{
    public static final ResourceLocation TEXTURE;
    
    public GuiDynamoGourmand(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerDynamoGourmand(inventory, tile), tile, inventory.field_70458_d, GuiDynamoGourmand.TEXTURE);
        this.generateInfo("tab.thermalexpansion.dynamo.gourmand");
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 80, 18, this.baseTile.getEnergyStorage()));
        this.duration = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 115, 35).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_alchemy.png", 32, 16));
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/dynamo/gourmand.png");
    }
}
