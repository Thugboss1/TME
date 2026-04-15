// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.tab;

import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;

@SideOnly(Side.CLIENT)
public abstract class GuiTabElementType<TILE extends TileEntity, TAB extends Enum & TabType> extends GuiTabElement<TILE>
{
    private final TAB tabType;
    
    public GuiTabElementType(final IGuiWrapper gui, final TILE tile, final TAB type, final ResourceLocation def) {
        super(type.getResource(), gui, def, tile, type.getYPos());
        this.tabType = type;
    }
    
    @Override
    public void buttonClicked() {
        this.tabType.openGui(this.tileEntity);
    }
    
    @Override
    public void displayForegroundTooltip(final int xAxis, final int yAxis) {
        this.displayTooltip(this.tabType.getDesc(), xAxis, yAxis);
    }
}
