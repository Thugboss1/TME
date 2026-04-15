// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client.gui;

import thelm.packagedauto.tile.TileCrafter;
import net.minecraft.util.ResourceLocation;
import thelm.packagedauto.container.ContainerCrafter;

public class GuiCrafter extends GuiContainerTileBase<ContainerCrafter>
{
    public static final ResourceLocation BACKGROUND;
    
    public GuiCrafter(final ContainerCrafter container) {
        super(container);
    }
    
    @Override
    protected ResourceLocation getBackgroundTexture() {
        return GuiCrafter.BACKGROUND;
    }
    
    @Override
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        super.func_146976_a(partialTicks, mouseX, mouseY);
        this.func_73729_b(this.field_147003_i + 102, this.field_147009_r + 35, 176, 0, ((TileCrafter)((ContainerCrafter)this.container).tile).getScaledProgress(22), 16);
        final int scaledEnergy = ((TileCrafter)((ContainerCrafter)this.container).tile).getScaledEnergy(40);
        this.func_73729_b(this.field_147003_i + 10, this.field_147009_r + 10 + 40 - scaledEnergy, 176, 56 - scaledEnergy, 12, scaledEnergy);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        final String s = ((ContainerCrafter)this.container).inventory.func_145748_c_().func_150260_c();
        this.field_146289_q.func_78276_b(s, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(s) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(((ContainerCrafter)this.container).playerInventory.func_145748_c_().func_150260_c(), this.container.getPlayerInvX(), this.container.getPlayerInvY() - 11, 4210752);
        if (mouseX - this.field_147003_i >= 10 && mouseY - this.field_147009_r >= 10 && mouseX - this.field_147003_i <= 21 && mouseY - this.field_147009_r <= 49) {
            this.func_146279_a(((ContainerCrafter)this.container).tile.getEnergyStorage().getEnergyStored() + " / " + ((ContainerCrafter)this.container).tile.getEnergyStorage().getMaxEnergyStored() + " FE", mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        }
    }
    
    static {
        BACKGROUND = new ResourceLocation("packagedauto:textures/gui/crafter.png");
    }
}
