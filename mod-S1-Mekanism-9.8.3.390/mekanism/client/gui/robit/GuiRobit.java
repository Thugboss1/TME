// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.robit;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketRobit;
import mekanism.common.Mekanism;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import net.minecraft.inventory.Container;
import net.minecraft.client.gui.GuiButton;
import mekanism.common.entity.EntityRobit;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.client.gui.GuiMekanism;

@SideOnly(Side.CLIENT)
public abstract class GuiRobit extends GuiMekanism
{
    protected final EntityRobit robit;
    private GuiButton mainButton;
    private GuiButton craftingButton;
    private GuiButton inventoryButton;
    private GuiButton smeltingButton;
    private GuiButton repairButton;
    
    protected GuiRobit(final EntityRobit robit, final Container container) {
        super(container);
        this.robit = robit;
        this.field_146999_f += 25;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(this.mainButton = new GuiButtonDisableableImage(0, this.field_147003_i + 179, this.field_147009_r + 10, 18, 18, 201, 18, -18, this.getGuiLocation()));
        this.field_146292_n.add(this.craftingButton = new GuiButtonDisableableImage(1, this.field_147003_i + 179, this.field_147009_r + 30, 18, 18, 201, 54, -18, this.getGuiLocation()));
        this.field_146292_n.add(this.inventoryButton = new GuiButtonDisableableImage(2, this.field_147003_i + 179, this.field_147009_r + 50, 18, 18, 201, 90, -18, this.getGuiLocation()));
        this.field_146292_n.add(this.smeltingButton = new GuiButtonDisableableImage(3, this.field_147003_i + 179, this.field_147009_r + 70, 18, 18, 201, 126, -18, this.getGuiLocation()));
        this.field_146292_n.add(this.repairButton = new GuiButtonDisableableImage(4, this.field_147003_i + 179, this.field_147009_r + 90, 18, 18, 201, 162, -18, this.getGuiLocation()));
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (!this.shouldOpenGui(guibutton.field_146127_k)) {
            return;
        }
        if (guibutton.field_146127_k == this.mainButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketRobit.RobitMessage(this.robit.func_145782_y(), 21));
        }
        else if (guibutton.field_146127_k == this.craftingButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketRobit.RobitMessage(this.robit.func_145782_y(), 22));
        }
        else if (guibutton.field_146127_k == this.inventoryButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketRobit.RobitMessage(this.robit.func_145782_y(), 23));
        }
        else if (guibutton.field_146127_k == this.smeltingButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketRobit.RobitMessage(this.robit.func_145782_y(), 24));
        }
        else if (guibutton.field_146127_k == this.repairButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketRobit.RobitMessage(this.robit.func_145782_y(), 25));
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, this.getBackgroundImage());
    }
    
    protected abstract String getBackgroundImage();
    
    protected abstract boolean shouldOpenGui(final int p0);
}
