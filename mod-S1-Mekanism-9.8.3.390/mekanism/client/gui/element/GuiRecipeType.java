// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityFactory;

@SideOnly(Side.CLIENT)
public class GuiRecipeType extends GuiTileEntityElement<TileEntityFactory>
{
    public GuiRecipeType(final IGuiWrapper gui, final TileEntityFactory tile, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiRecipeType.png"), gui, def, tile);
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + 176, guiHeight + 70, 26, 63);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= 180 && xAxis <= 196 && ((yAxis >= 75 && yAxis <= 91) || (yAxis >= 112 && yAxis <= 128));
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiRecipeType.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + 176, guiHeight + 70, 0, 0, 26, 63);
        final int displayInt = ((TileEntityFactory)this.tileEntity).getScaledRecipeProgress(15);
        this.guiObj.drawTexturedRect(guiWidth + 181, guiHeight + 94, 26, 0, 10, displayInt);
        GuiRecipeType.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
        if (button == 0 && this.inBounds(xAxis, yAxis)) {
            this.offsetX(26);
        }
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        if (button == 0 && this.inBounds(xAxis, yAxis)) {
            this.offsetX(-26);
        }
    }
}
