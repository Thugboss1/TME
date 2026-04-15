// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import hellfirepvp.modularmachinery.common.block.prop.ItemBusSize;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import hellfirepvp.modularmachinery.common.tiles.base.TileItemBus;
import hellfirepvp.modularmachinery.common.container.ContainerItemBus;

public class GuiContainerItemBus extends GuiContainerBase<ContainerItemBus>
{
    public GuiContainerItemBus(final TileItemBus itemBus, final EntityPlayer opening) {
        super(new ContainerItemBus(itemBus, opening));
    }
    
    private ResourceLocation getTextureInventory() {
        final ItemBusSize size = this.container.getOwner().getSize();
        return new ResourceLocation("modularmachinery", "textures/gui/inventory_" + size.name().toLowerCase() + ".png");
    }
    
    @Override
    protected void setWidthHeight() {
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(this.getTextureInventory());
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
