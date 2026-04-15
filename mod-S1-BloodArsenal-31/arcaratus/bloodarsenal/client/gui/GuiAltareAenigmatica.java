// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.client.gui;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.altar.IBloodAltar;
import arcaratus.bloodarsenal.tile.TileAltareAenigmatica;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.inventory.Container;
import arcaratus.bloodarsenal.tile.container.ContainerAltareAenigmatica;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiAltareAenigmatica extends GuiContainer
{
    private final ResourceLocation texture;
    private IInventory tileAltareAenigmatica;
    
    public GuiAltareAenigmatica(final InventoryPlayer inventoryPlayer, final IInventory tileAltareAenigmatica) {
        super((Container)new ContainerAltareAenigmatica(inventoryPlayer, tileAltareAenigmatica));
        this.texture = new ResourceLocation("bloodarsenal", "textures/gui/altare_aenigmatica.png");
        this.tileAltareAenigmatica = tileAltareAenigmatica;
        this.field_146999_f = 176;
        this.field_147000_g = 163;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(TextHelper.localize("tile.bloodarsenal.altare_aenigmatica.name", new Object[0]), 43, 6, 4210752);
        this.field_146289_q.func_78276_b(TextHelper.localize("container.inventory", new Object[0]), 7, 71, 4210752);
        if (this.tileAltareAenigmatica instanceof TileAltareAenigmatica) {
            final TileEntity altar = ((TileAltareAenigmatica)this.tileAltareAenigmatica).func_145831_w().func_175625_s(((TileAltareAenigmatica)this.tileAltareAenigmatica).getAltarPos());
            if (altar instanceof IBloodAltar) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179091_B();
                GlStateManager.func_179147_l();
                GlStateManager.func_179120_a(770, 771, 1, 0);
                RenderHelper.func_74520_c();
                this.field_146297_k.func_175599_af().func_180450_b(((IItemHandler)altar.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.UP)).getStackInSlot(0), 80, 26);
                RenderHelper.func_74518_a();
                GlStateManager.func_179101_C();
                GlStateManager.func_179121_F();
            }
        }
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(this.texture);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}
