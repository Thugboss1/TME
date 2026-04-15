// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerLaserTractorBeam;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityLaserTractorBeam;

@SideOnly(Side.CLIENT)
public class GuiLaserTractorBeam extends GuiMekanismTile<TileEntityLaserTractorBeam>
{
    public GuiLaserTractorBeam(final InventoryPlayer inventory, final TileEntityLaserTractorBeam tile) {
        super(tile, new ContainerLaserTractorBeam(inventory, tile));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, this.getGuiLocation()));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(this.tileEntity.func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiFullInv.png");
    }
}
