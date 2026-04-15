// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui.element;

import mekanism.common.util.LangUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketSimpleGui;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.tab.TabType;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import mekanism.client.gui.element.tab.GuiTabElementType;

@SideOnly(Side.CLIENT)
public class GuiReactorTab extends GuiTabElementType<TileEntityReactorController, ReactorTab>
{
    public GuiReactorTab(final IGuiWrapper gui, final TileEntityReactorController tile, final ReactorTab type, final ResourceLocation def) {
        super(gui, (TileEntity)tile, (Enum)type, def);
    }
    
    public enum ReactorTab implements TabType
    {
        HEAT("GuiHeatTab.png", 11, "gui.heat", 6), 
        FUEL("GuiFuelTab.png", 12, "gui.fuel", 34), 
        STAT("GuiStatsTab.png", 13, "gui.stats", 62);
        
        private final String description;
        private final String path;
        private final int guiId;
        private final int yPos;
        
        private ReactorTab(final String path, final int id, final String desc, final int y) {
            this.path = path;
            this.guiId = id;
            this.description = desc;
            this.yPos = y;
        }
        
        public ResourceLocation getResource() {
            return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, this.path);
        }
        
        public void openGui(final TileEntity tile) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketSimpleGui.SimpleGuiMessage(Coord4D.get(tile), 1, this.guiId));
        }
        
        public String getDesc() {
            return LangUtils.localize(this.description);
        }
        
        public int getYPos() {
            return this.yPos;
        }
    }
}
