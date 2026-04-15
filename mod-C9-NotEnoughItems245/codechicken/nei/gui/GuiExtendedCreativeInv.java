// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.gui;

import java.util.Collections;
import codechicken.nei.api.TaggedInventoryArea;
import java.util.List;
import codechicken.nei.util.NEIServerUtils;
import net.minecraft.item.ItemStack;
import codechicken.nei.VisibilityData;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import codechicken.nei.api.INEIGuiHandler;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiExtendedCreativeInv extends GuiContainer implements INEIGuiHandler
{
    private static final ResourceLocation INV_TEX;
    
    public GuiExtendedCreativeInv(final Container par1Container) {
        super(par1Container);
        this.field_147000_g = 198;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float var1, final int var2, final int var3) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        TextureUtils.changeTexture(GuiExtendedCreativeInv.INV_TEX);
        final int x = this.field_147003_i;
        final int y = this.field_147009_r - 4;
        this.func_73729_b(x - 23, y, 0, 0, 199, 204);
    }
    
    public VisibilityData modifyVisibility(final GuiContainer gui, final VisibilityData currentVisibility) {
        return currentVisibility;
    }
    
    public Iterable<Integer> getItemSpawnSlots(final GuiContainer gui, final ItemStack item) {
        return NEIServerUtils.getRange(0, 54);
    }
    
    public List<TaggedInventoryArea> getInventoryAreas(final GuiContainer gui) {
        return Collections.singletonList(new TaggedInventoryArea("ExtendedCreativeInv", 0, 54, this.field_147002_h));
    }
    
    public boolean handleDragNDrop(final GuiContainer gui, final int mouseX, final int mouseY, final ItemStack draggedStack, final int button) {
        return false;
    }
    
    public boolean hideItemPanelSlot(final GuiContainer gui, final int x, final int y, final int w, final int h) {
        return false;
    }
    
    static {
        INV_TEX = new ResourceLocation("nei:textures/gui/inv.png");
    }
}
