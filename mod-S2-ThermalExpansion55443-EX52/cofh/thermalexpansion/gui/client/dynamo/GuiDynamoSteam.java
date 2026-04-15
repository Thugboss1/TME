// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.dynamo;

import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementBase;
import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.element.ElementFluidTank;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.dynamo.ContainerDynamoSteam;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;

public class GuiDynamoSteam extends GuiDynamoBase
{
    public static final ResourceLocation TEXTURE;
    
    public GuiDynamoSteam(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerDynamoSteam(inventory, tile), tile, inventory.field_70458_d, GuiDynamoSteam.TEXTURE);
        this.generateInfo("tab.thermalexpansion.dynamo.steam");
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.baseTile.getTank(0)));
        this.duration = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 115, 35).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_flame.png", 32, 16));
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/dynamo/steam.png");
    }
}
