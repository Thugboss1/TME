// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketSimpleGui;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import net.minecraft.inventory.Container;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import mekanism.client.gui.GuiMekanismTile;

@SideOnly(Side.CLIENT)
public abstract class GuiReactorInfo extends GuiMekanismTile<TileEntityReactorController>
{
    private GuiButton backButton;
    
    public GuiReactorInfo(final TileEntityReactorController tile, final Container container) {
        super((TileEntityContainerBlock)tile, container);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(this.backButton = (GuiButton)new GuiButtonDisableableImage(0, this.field_147003_i + 6, this.field_147009_r + 6, 14, 14, 176, 14, -14, this.getGuiLocation()));
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == this.backButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketSimpleGui.SimpleGuiMessage(Coord4D.get((TileEntity)this.tileEntity), 1, 10));
        }
    }
    
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiTall.png");
    }
}
