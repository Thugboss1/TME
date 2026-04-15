// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import c4.conarm.client.events.ClientArmorEvents;
import net.minecraft.inventory.Container;
import javax.annotation.Nonnull;
import net.minecraft.inventory.IInventory;
import c4.conarm.common.inventory.ContainerKnapsack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiContainerKnapsack extends GuiContainer
{
    private static final ResourceLocation CHEST_GUI_TEXTURE;
    private final ContainerKnapsack container;
    private final IInventory player;
    private final int inventoryRows;
    
    public GuiContainerKnapsack(@Nonnull final ContainerKnapsack containerKnapsack, final IInventory playerInventory) {
        super((Container)containerKnapsack);
        this.container = containerKnapsack;
        this.player = playerInventory;
        this.inventoryRows = 3;
        this.field_147000_g = 114 + this.inventoryRows * 18;
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        super.func_73869_a(typedChar, keyCode);
        if (keyCode == ClientArmorEvents.toggleChestplate.func_151463_i()) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.container.getUnformattedText(), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(this.player.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 96 + 2, 4210752);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiContainerKnapsack.CHEST_GUI_TEXTURE);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.inventoryRows * 18 + 17);
        this.func_73729_b(i, j + this.inventoryRows * 18 + 17, 0, 126, this.field_146999_f, 96);
    }
    
    static {
        CHEST_GUI_TEXTURE = new ResourceLocation("minecraft", "textures/gui/container/generic_54.png");
    }
}
