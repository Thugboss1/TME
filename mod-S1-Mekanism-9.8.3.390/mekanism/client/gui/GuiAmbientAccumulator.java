// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.api.gas.GasTank;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerNull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityAmbientAccumulator;

@SideOnly(Side.CLIENT)
public class GuiAmbientAccumulator extends GuiMekanismTile<TileEntityAmbientAccumulator>
{
    public GuiAmbientAccumulator(final EntityPlayer player, final TileEntityAmbientAccumulator tile) {
        super(tile, new ContainerNull(player, tile));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityAmbientAccumulator)this.tileEntity).collectedGas, GuiGauge.Type.WIDE, (IGuiWrapper)this, this.getGuiLocation(), 26, 16));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 45, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiBlank.png");
    }
}
