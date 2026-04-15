// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element;

import mekanism.client.gui.IGuiWrapper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;

@SideOnly(Side.CLIENT)
public abstract class GuiTileEntityElement<TILE extends TileEntity> extends GuiElement
{
    protected final TILE tileEntity;
    
    public GuiTileEntityElement(final ResourceLocation resource, final IGuiWrapper gui, final ResourceLocation def, final TILE tile) {
        super(resource, gui, def);
        this.tileEntity = tile;
    }
}
