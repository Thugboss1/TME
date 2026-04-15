// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.client.gui;

import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import li.cil.scannable.common.container.ContainerScanner;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiScanner extends GuiContainer
{
    private static final ResourceLocation BACKGROUND;
    private final ContainerScanner container;
    
    public GuiScanner(final ContainerScanner container) {
        super((Container)container);
        this.container = container;
        this.field_147000_g = 159;
        this.field_146291_p = false;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (this.func_146978_c(8, 23, this.field_146289_q.func_78256_a(I18n.func_135052_a("gui.scannable.scanner.modules", new Object[0])), this.field_146289_q.field_78288_b, mouseX, mouseY)) {
            this.func_146279_a(I18n.func_135052_a("gui.scannable.scanner.modules.tooltip", new Object[0]), mouseX, mouseY);
        }
        if (this.func_146978_c(8, 49, this.field_146289_q.func_78256_a(I18n.func_135052_a("gui.scannable.scanner.modules_inactive", new Object[0])), this.field_146289_q.field_78288_b, mouseX, mouseY)) {
            this.func_146279_a(I18n.func_135052_a("gui.scannable.scanner.modules_inactive.tooltip", new Object[0]), mouseX, mouseY);
        }
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("gui.scannable.scanner.title", new Object[0]), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("gui.scannable.scanner.modules", new Object[0]), 8, 23, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("gui.scannable.scanner.modules_inactive", new Object[0]), 8, 49, 4210752);
        this.field_146289_q.func_78276_b(this.container.getPlayer().field_71071_by.func_145748_c_().func_150260_c(), 8, 65, 4210752);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiScanner.BACKGROUND);
        final int x = (this.field_146294_l - this.field_146999_f) / 2;
        final int y = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(x, y, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    protected void func_184098_a(final Slot slot, final int slotId, final int mouseButton, final ClickType type) {
        final InventoryPlayer playerInventory = this.container.getPlayer().field_71071_by;
        if (this.container.getHand() == EnumHand.MAIN_HAND && slot != null && slot.field_75224_c == playerInventory) {
            final int currentItem = playerInventory.field_70461_c;
            if (slot.getSlotIndex() == currentItem) {
                return;
            }
            if (type == ClickType.SWAP && mouseButton == currentItem) {
                return;
            }
        }
        super.func_184098_a(slot, slotId, mouseButton, type);
    }
    
    static {
        BACKGROUND = new ResourceLocation("scannable", "textures/gui/container/scanner.png");
    }
}
