// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.tab;

import mekanism.common.util.LangUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketSimpleGui;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityInductionCasing;

@SideOnly(Side.CLIENT)
public class GuiMatrixTab extends GuiTabElementType<TileEntityInductionCasing, MatrixTab>
{
    public GuiMatrixTab(final IGuiWrapper gui, final TileEntityInductionCasing tile, final MatrixTab type, final ResourceLocation def) {
        super(gui, tile, type, def);
    }
    
    public enum MatrixTab implements TabType
    {
        MAIN("GuiEnergyTab.png", 49, "gui.main"), 
        STAT("GuiStatsTab.png", 50, "gui.stats");
        
        private final String description;
        private final String path;
        private final int guiId;
        
        private MatrixTab(final String path, final int id, final String desc) {
            this.path = path;
            this.guiId = id;
            this.description = desc;
        }
        
        @Override
        public ResourceLocation getResource() {
            return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, this.path);
        }
        
        @Override
        public void openGui(final TileEntity tile) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketSimpleGui.SimpleGuiMessage(Coord4D.get(tile), 0, this.guiId));
        }
        
        @Override
        public String getDesc() {
            return LangUtils.localize(this.description);
        }
        
        @Override
        public int getYPos() {
            return 6;
        }
    }
}
