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
import mekanism.common.tile.TileEntityBoilerCasing;

@SideOnly(Side.CLIENT)
public class GuiBoilerTab extends GuiTabElementType<TileEntityBoilerCasing, BoilerTab>
{
    public GuiBoilerTab(final IGuiWrapper gui, final TileEntityBoilerCasing tile, final BoilerTab type, final ResourceLocation def) {
        super(gui, tile, type, def);
    }
    
    public enum BoilerTab implements TabType
    {
        MAIN("GuiGasesTab.png", 54, "gui.main"), 
        STAT("GuiStatsTab.png", 55, "gui.stats");
        
        private final String description;
        private final String path;
        private final int guiId;
        
        private BoilerTab(final String path, final int id, final String desc) {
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
