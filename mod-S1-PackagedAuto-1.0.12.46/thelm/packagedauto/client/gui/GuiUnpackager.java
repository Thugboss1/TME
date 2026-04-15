// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client.gui;

import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.packet.PacketChangeBlocking;
import thelm.packagedauto.network.PacketHandler;
import java.util.Iterator;
import thelm.packagedauto.tile.TileUnpackager;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;
import thelm.packagedauto.container.ContainerUnpackager;

public class GuiUnpackager extends GuiContainerTileBase<ContainerUnpackager>
{
    public static final ResourceLocation BACKGROUND;
    
    public GuiUnpackager(final ContainerUnpackager container) {
        super(container);
    }
    
    @Override
    protected ResourceLocation getBackgroundTexture() {
        return GuiUnpackager.BACKGROUND;
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        super.func_73866_w_();
        this.func_189646_b((GuiButton)new GuiButtonChangeBlocking(0, this.field_147003_i + 98, this.field_147009_r + 16));
    }
    
    @Override
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        super.func_146976_a(partialTicks, mouseX, mouseY);
        final int scaledEnergy = ((TileUnpackager)((ContainerUnpackager)this.container).tile).getScaledEnergy(40);
        this.func_73729_b(this.field_147003_i + 10, this.field_147009_r + 10 + 40 - scaledEnergy, 176, 40 - scaledEnergy, 12, scaledEnergy);
        for (int i = 0; i < ((TileUnpackager)((ContainerUnpackager)this.container).tile).trackers.length; ++i) {
            final TileUnpackager.PackageTracker tracker = ((TileUnpackager)((ContainerUnpackager)this.container).tile).trackers[i];
            for (int j = 0; j < tracker.amount; ++j) {
                if (tracker.received.getBoolean(j)) {
                    this.func_73729_b(this.field_147003_i + 115 + 6 * j, this.field_147009_r + 16 + 6 * i, 176, 45, 6, 5);
                }
                else {
                    this.func_73729_b(this.field_147003_i + 115 + 6 * j, this.field_147009_r + 16 + 6 * i, 176, 40, 6, 5);
                }
            }
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        final String s = ((ContainerUnpackager)this.container).inventory.func_145748_c_().func_150260_c();
        this.field_146289_q.func_78276_b(s, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(s) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(((ContainerUnpackager)this.container).playerInventory.func_145748_c_().func_150260_c(), this.container.getPlayerInvX(), this.container.getPlayerInvY() - 11, 4210752);
        if (mouseX - this.field_147003_i >= 10 && mouseY - this.field_147009_r >= 10 && mouseX - this.field_147003_i <= 21 && mouseY - this.field_147009_r <= 49) {
            this.func_146279_a(((ContainerUnpackager)this.container).tile.getEnergyStorage().getEnergyStored() + " / " + ((ContainerUnpackager)this.container).tile.getEnergyStorage().getMaxEnergyStored() + " FE", mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        }
        for (final GuiButton guibutton : this.field_146292_n) {
            if (guibutton.func_146115_a()) {
                guibutton.func_146111_b(mouseX - this.field_147003_i, mouseY - this.field_147009_r);
                break;
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button instanceof GuiButtonChangeBlocking) {
            PacketHandler.INSTANCE.sendToServer((IMessage)new PacketChangeBlocking());
        }
    }
    
    static {
        BACKGROUND = new ResourceLocation("packagedauto:textures/gui/unpackager.png");
    }
    
    class GuiButtonChangeBlocking extends GuiButton
    {
        public GuiButtonChangeBlocking(final int buttonId, final int x, final int y) {
            super(buttonId, x, y, 16, 18, "");
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
            super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            mc.field_71446_o.func_110577_a(GuiUnpackager.BACKGROUND);
            this.func_73729_b(this.field_146128_h + 1, this.field_146129_i + 2, 176, ((TileUnpackager)((ContainerUnpackager)GuiUnpackager.this.container).tile).blocking ? 64 : 50, 14, 14);
        }
        
        public void func_146111_b(final int mouseX, final int mouseY) {
            GuiUnpackager.this.func_146279_a(I18n.func_74838_a("tile.packagedauto.unpackager.blocking." + ((TileUnpackager)((ContainerUnpackager)GuiUnpackager.this.container).tile).blocking), mouseX, mouseY);
        }
    }
}
