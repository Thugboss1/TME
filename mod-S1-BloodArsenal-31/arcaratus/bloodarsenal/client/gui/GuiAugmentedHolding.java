// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.client.gui;

import arcaratus.bloodarsenal.item.sigil.ItemSigilAugmentedHolding;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.inventory.Container;
import arcaratus.bloodarsenal.item.inventory.ContainerAugmentedHolding;
import arcaratus.bloodarsenal.item.inventory.InventoryAugmentedHolding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiAugmentedHolding extends GuiContainer
{
    private final ResourceLocation texture;
    private EntityPlayer player;
    
    public GuiAugmentedHolding(final EntityPlayer player, final InventoryAugmentedHolding inventoryHolding) {
        super((Container)new ContainerAugmentedHolding(player, inventoryHolding, player.func_184614_ca()));
        this.texture = new ResourceLocation("bloodarsenal", "textures/gui/sigil_augmented_holding.png");
        this.field_146999_f = 176;
        this.field_147000_g = 123;
        this.player = player;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(TextHelper.localize("item.bloodarsenal.sigil.augmented_holding.name", new Object[0]), 25, 4, 4210752);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouse) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(this.texture);
        final int x = (this.field_146294_l - this.field_146999_f) / 2;
        final int y = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(x, y, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.player.func_184614_ca().func_77973_b() == RegistrarBloodArsenalItems.SIGIL_AUGMENTED_HOLDING) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final int ordinal = ItemSigilAugmentedHolding.getCurrentItemOrdinal(this.player.func_184614_ca());
            this.func_73729_b(5 + x + ordinal * 18, y + 14, 0, 123, 22, 22);
        }
    }
}
