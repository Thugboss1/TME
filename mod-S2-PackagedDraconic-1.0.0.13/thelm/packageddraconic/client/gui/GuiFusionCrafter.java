// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.client.gui;

import thelm.packageddraconic.tile.TileFusionCrafter;
import thelm.packagedauto.container.ContainerTileBase;
import net.minecraft.util.ResourceLocation;
import thelm.packageddraconic.container.ContainerFusionCrafter;
import thelm.packagedauto.client.gui.GuiContainerTileBase;

public class GuiFusionCrafter extends GuiContainerTileBase<ContainerFusionCrafter>
{
    public static final ResourceLocation BACKGROUND;
    
    public GuiFusionCrafter(final ContainerFusionCrafter container) {
        super((ContainerTileBase)container);
    }
    
    protected ResourceLocation getBackgroundTexture() {
        return GuiFusionCrafter.BACKGROUND;
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        super.func_146976_a(partialTicks, mouseX, mouseY);
        this.func_73729_b(this.field_147003_i + 75, this.field_147009_r + 35, 176, 0, ((TileFusionCrafter)((ContainerFusionCrafter)this.container).tile).getScaledProgress(22), 16);
        final int scaledEnergy = ((TileFusionCrafter)((ContainerFusionCrafter)this.container).tile).getScaledEnergy(40);
        this.func_73729_b(this.field_147003_i + 10, this.field_147009_r + 10 + 40 - scaledEnergy, 176, 56 - scaledEnergy, 12, scaledEnergy);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        final String s = ((ContainerFusionCrafter)this.container).inventory.func_145748_c_().func_150260_c();
        this.field_146289_q.func_78276_b(s, Math.max(25, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(s) / 2), 6, 65535);
        this.field_146289_q.func_78276_b(((ContainerFusionCrafter)this.container).playerInventory.func_145748_c_().func_150260_c(), ((ContainerFusionCrafter)this.container).getPlayerInvX(), ((ContainerFusionCrafter)this.container).getPlayerInvY() - 11, 65535);
        if (mouseX - this.field_147003_i >= 10 && mouseY - this.field_147009_r >= 10 && mouseX - this.field_147003_i <= 21 && mouseY - this.field_147009_r <= 49) {
            this.func_146279_a(((TileFusionCrafter)((ContainerFusionCrafter)this.container).tile).getEnergyStorage().getEnergyStored() + " / " + ((TileFusionCrafter)((ContainerFusionCrafter)this.container).tile).getEnergyStorage().getMaxEnergyStored() + " FE", mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        }
    }
    
    static {
        BACKGROUND = new ResourceLocation("packageddraconic:textures/gui/fusion_crafter.png");
    }
}
