// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.gui;

import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.item.sigil.ItemSigilHolding;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.util.EnumHand;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.inventory.Container;
import WayofTime.bloodmagic.item.inventory.ContainerHolding;
import WayofTime.bloodmagic.item.inventory.InventoryHolding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiHolding extends GuiContainer
{
    private ResourceLocation texture;
    private EntityPlayer player;
    
    public GuiHolding(final EntityPlayer player, final InventoryHolding inventoryHolding) {
        super((Container)new ContainerHolding(player, inventoryHolding));
        this.texture = new ResourceLocation("bloodmagic", "gui/SigilHolding.png");
        this.field_146999_f = 176;
        this.field_147000_g = 121;
        this.player = player;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(TextHelper.localize("item.bloodmagic.sigil.holding.name", new Object[0]), 53, 4, 4210752);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouse) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(this.texture);
        final int x = (this.field_146294_l - this.field_146999_f) / 2;
        final int y = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(x, y, 0, 0, this.field_146999_f, this.field_147000_g);
        final ItemStack held = this.player.func_184586_b(EnumHand.MAIN_HAND);
        if (!held.func_190926_b() && held.func_77973_b() == RegistrarBloodMagicItems.SIGIL_HOLDING) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_73729_b(4 + x + 36 * ItemSigilHolding.getCurrentItemOrdinal(this.player.func_184614_ca()), y + 13, 0, 123, 24, 24);
        }
    }
}
