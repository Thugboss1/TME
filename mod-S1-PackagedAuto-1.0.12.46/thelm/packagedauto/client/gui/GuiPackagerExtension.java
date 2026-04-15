// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.packet.PacketChangePackaging;
import thelm.packagedauto.network.PacketHandler;
import java.util.Iterator;
import thelm.packagedauto.tile.TilePackagerExtension;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;
import thelm.packagedauto.container.ContainerPackagerExtension;

public class GuiPackagerExtension extends GuiContainerTileBase<ContainerPackagerExtension>
{
    public static final ResourceLocation BACKGROUND;
    
    public GuiPackagerExtension(final ContainerPackagerExtension container) {
        super(container);
    }
    
    @Override
    protected ResourceLocation getBackgroundTexture() {
        return GuiPackagerExtension.BACKGROUND;
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        super.func_73866_w_();
        this.func_189646_b((GuiButton)new ButtonChangePackaging(0, this.field_147003_i + 98, this.field_147009_r + 16));
    }
    
    @Override
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        super.func_146976_a(partialTicks, mouseX, mouseY);
        this.func_73729_b(this.field_147003_i + 102, this.field_147009_r + 53, 176, 0, ((TilePackagerExtension)((ContainerPackagerExtension)this.container).tile).getScaledProgress(22), 16);
        final int scaledEnergy = ((TilePackagerExtension)((ContainerPackagerExtension)this.container).tile).getScaledEnergy(40);
        this.func_73729_b(this.field_147003_i + 10, this.field_147009_r + 10 + 40 - scaledEnergy, 176, 56 - scaledEnergy, 12, scaledEnergy);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        final String s = ((ContainerPackagerExtension)this.container).inventory.func_145748_c_().func_150260_c();
        this.field_146289_q.func_78276_b(s, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(s) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(((ContainerPackagerExtension)this.container).playerInventory.func_145748_c_().func_150260_c(), this.container.getPlayerInvX(), this.container.getPlayerInvY() - 11, 4210752);
        if (mouseX - this.field_147003_i >= 10 && mouseY - this.field_147009_r >= 10 && mouseX - this.field_147003_i <= 21 && mouseY - this.field_147009_r <= 49) {
            this.func_146279_a(((ContainerPackagerExtension)this.container).tile.getEnergyStorage().getEnergyStored() + " / " + ((ContainerPackagerExtension)this.container).tile.getEnergyStorage().getMaxEnergyStored() + " FE", mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        }
        for (final GuiButton guibutton : this.field_146292_n) {
            if (guibutton.func_146115_a()) {
                guibutton.func_146111_b(mouseX - this.field_147003_i, mouseY - this.field_147009_r);
                break;
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button instanceof ButtonChangePackaging) {
            PacketHandler.INSTANCE.sendToServer((IMessage)new PacketChangePackaging());
        }
    }
    
    static {
        BACKGROUND = new ResourceLocation("packagedauto:textures/gui/packager_extension.png");
    }
    
    class ButtonChangePackaging extends GuiButton
    {
        ButtonChangePackaging(final int buttonId, final int x, final int y) {
            super(buttonId, x, y, 16, 18, "");
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
            super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            mc.field_71446_o.func_110577_a(GuiPackagerExtension.BACKGROUND);
            this.func_73729_b(this.field_146128_h + 1, this.field_146129_i + 2, 176, 56 + 14 * ((TilePackagerExtension)((ContainerPackagerExtension)GuiPackagerExtension.this.container).tile).mode.ordinal(), 14, 14);
        }
        
        public void func_146111_b(final int mouseX, final int mouseY) {
            GuiPackagerExtension.this.func_146279_a(((TilePackagerExtension)((ContainerPackagerExtension)GuiPackagerExtension.this.container).tile).mode.getTooltip(), mouseX, mouseY);
        }
    }
}
