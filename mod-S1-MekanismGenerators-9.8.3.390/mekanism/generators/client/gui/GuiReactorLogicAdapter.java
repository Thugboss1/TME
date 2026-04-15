// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import net.minecraft.util.ResourceLocation;
import mekanism.common.util.MekanismUtils;
import net.minecraft.item.ItemStack;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import java.io.IOException;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.network.PacketTileEntity;
import mekanism.api.TileNetworkList;
import mekanism.common.Mekanism;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerNull;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiButton;
import mekanism.generators.client.gui.button.GuiReactorLogicButton;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.reactor.TileEntityReactorLogicAdapter;
import mekanism.client.gui.GuiMekanismTile;

@SideOnly(Side.CLIENT)
public class GuiReactorLogicAdapter extends GuiMekanismTile<TileEntityReactorLogicAdapter>
{
    private List<GuiReactorLogicButton> typeButtons;
    private GuiButton coolingButton;
    private int buttonID;
    
    public GuiReactorLogicAdapter(final InventoryPlayer inventory, final TileEntityReactorLogicAdapter tile) {
        super((TileEntityContainerBlock)tile, (Container)new ContainerNull(inventory.field_70458_d, (TileEntityContainerBlock)tile));
        this.typeButtons = new ArrayList<GuiReactorLogicButton>();
        this.buttonID = 0;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(this.coolingButton = (GuiButton)new GuiButtonDisableableImage(this.buttonID++, this.field_147003_i + 23, this.field_147009_r + 19, 11, 11, 176, 11, -11, this.getGuiLocation()));
        for (final TileEntityReactorLogicAdapter.ReactorLogic type : TileEntityReactorLogicAdapter.ReactorLogic.values()) {
            final int typeShift = 22 * type.ordinal();
            final GuiReactorLogicButton button = new GuiReactorLogicButton(this.buttonID++, this.field_147003_i + 24, this.field_147009_r + 32 + typeShift, type, (TileEntityReactorLogicAdapter)this.tileEntity, this.getGuiLocation());
            this.field_146292_n.add(button);
            this.typeButtons.add(button);
        }
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == this.coolingButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage((TileEntity)this.tileEntity, TileNetworkList.withContents(new Object[] { 0 })));
        }
        else {
            for (final GuiReactorLogicButton button : this.typeButtons) {
                if (guibutton.field_146127_k == button.field_146127_k) {
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage((TileEntity)this.tileEntity, TileNetworkList.withContents(new Object[] { 1, button.getType().ordinal() })));
                    break;
                }
            }
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityReactorLogicAdapter)this.tileEntity).func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(((TileEntityReactorLogicAdapter)this.tileEntity).func_70005_c_()) / 2, 6, 4210752);
        this.renderScaledText(LangUtils.localize("gui.coolingMeasurements") + ": " + EnumColor.RED + LangUtils.transOnOff(((TileEntityReactorLogicAdapter)this.tileEntity).activeCooled), 36, 20, 4210752, 117);
        this.renderScaledText(LangUtils.localize("gui.redstoneOutputMode") + ": " + EnumColor.RED + ((TileEntityReactorLogicAdapter)this.tileEntity).logicType.getLocalizedName(), 23, 123, 4210752, 130);
        final String text = LangUtils.localize("gui.status") + ": " + EnumColor.RED + LangUtils.localize("gui." + (((TileEntityReactorLogicAdapter)this.tileEntity).checkMode() ? "outputting" : "idle"));
        this.field_146289_q.func_78276_b(text, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(text) / 2, 136, 4210752);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        for (final GuiReactorLogicButton button : this.typeButtons) {
            final TileEntityReactorLogicAdapter.ReactorLogic type = button.getType();
            final int typeOffset = 22 * type.ordinal();
            this.renderItem(type.getRenderStack(), 27, 35 + typeOffset);
            this.field_146289_q.func_78276_b(EnumColor.WHITE + type.getLocalizedName(), 46, 34 + typeOffset, 4210752);
            if (button.func_146115_a()) {
                this.displayTooltips(MekanismUtils.splitTooltip(type.getDescription(), ItemStack.field_190927_a), xAxis, yAxis);
            }
        }
        if (this.coolingButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.toggleCooling"), xAxis, yAxis);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiReactorLogicAdapter.png");
    }
}
