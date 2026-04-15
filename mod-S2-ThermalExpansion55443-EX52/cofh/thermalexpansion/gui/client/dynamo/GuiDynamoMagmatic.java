// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.dynamo;

import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementBase;
import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import cofh.core.gui.container.ContainerTileAugmentable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementSimple;
import cofh.thermalexpansion.block.dynamo.TileDynamoMagmatic;
import net.minecraft.util.ResourceLocation;

public class GuiDynamoMagmatic extends GuiDynamoBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/dynamo/magmatic.png";
    public static final ResourceLocation TEXTURE;
    private TileDynamoMagmatic myTile;
    private ElementSimple tankBackground;
    private ElementFluidTank tank;
    
    public GuiDynamoMagmatic(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerTileAugmentable(inventory, tile), tile, inventory.field_70458_d, GuiDynamoMagmatic.TEXTURE);
        this.generateInfo("tab.thermalexpansion.dynamo.magmatic");
        this.myTile = (TileDynamoMagmatic)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.baseTile.getTank(0)));
        this.duration = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 115, 35).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_flame.png", 32, 16));
        this.tankBackground = (ElementSimple)this.addElement(new ElementSimple((GuiContainerCore)this, 7, 8).setTextureOffsets(176, 0).setSize(18, 62).setTexture("thermalexpansion:textures/gui/dynamo/magmatic.png", 256, 256));
        this.tank = (ElementFluidTank)this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 8, 9, (IFluidTank)this.baseTile.getTank(1)));
        this.tankBackground.setVisible(this.myTile.showCoolantTank());
        this.tank.setVisible(this.myTile.showCoolantTank());
    }
    
    @Override
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.tankBackground.setVisible(this.myTile.showCoolantTank());
        this.tank.setVisible(this.myTile.showCoolantTank());
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/dynamo/magmatic.png");
    }
}
