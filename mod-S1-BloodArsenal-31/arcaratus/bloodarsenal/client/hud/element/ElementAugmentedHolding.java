// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.client.hud.element;

import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderHelper;
import arcaratus.bloodarsenal.item.sigil.ItemSigilAugmentedHolding;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import WayofTime.bloodmagic.client.Sprite;
import WayofTime.bloodmagic.client.hud.element.HUDElement;

public class ElementAugmentedHolding extends HUDElement
{
    private static final Sprite HOLDING_BAR;
    private static final Sprite SELECTED_OVERLAY;
    
    public ElementAugmentedHolding() {
        super(ElementAugmentedHolding.HOLDING_BAR.getTextureWidth(), ElementAugmentedHolding.HOLDING_BAR.getTextureHeight());
    }
    
    public void draw(final ScaledResolution scaledResolution, final float partialTicks, final int drawX, final int drawY) {
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        ElementAugmentedHolding.HOLDING_BAR.draw(drawX - 10, drawY);
        final Minecraft minecraft = Minecraft.func_71410_x();
        ItemStack sigilHolding = minecraft.field_71439_g.func_184614_ca();
        if (sigilHolding.func_77973_b() != RegistrarBloodArsenalItems.SIGIL_AUGMENTED_HOLDING) {
            sigilHolding = minecraft.field_71439_g.func_184592_cb();
        }
        if (sigilHolding.func_77973_b() != RegistrarBloodArsenalItems.SIGIL_AUGMENTED_HOLDING) {
            return;
        }
        final int currentSlot = ItemSigilAugmentedHolding.getCurrentItemOrdinal(sigilHolding);
        ElementAugmentedHolding.SELECTED_OVERLAY.draw(drawX - 11 + (currentSlot * 20 - ((currentSlot > 4) ? 1 : 0)), drawY - 1);
        RenderHelper.func_74520_c();
        final List<ItemStack> holdingInv = ItemSigilAugmentedHolding.getInternalInventory(sigilHolding);
        int xOffset = 0;
        for (final ItemStack sigil : holdingInv) {
            this.renderHotbarItem(drawX - 7 + xOffset - ((xOffset == 80) ? 1 : ((xOffset > 80) ? 2 : 0)), drawY + 3, partialTicks, (EntityPlayer)minecraft.field_71439_g, sigil);
            xOffset += 20;
        }
        RenderHelper.func_74518_a();
    }
    
    public boolean shouldRender(final Minecraft minecraft) {
        ItemStack sigilHolding = minecraft.field_71439_g.func_184614_ca();
        if (sigilHolding.func_77973_b() != RegistrarBloodArsenalItems.SIGIL_AUGMENTED_HOLDING) {
            sigilHolding = minecraft.field_71439_g.func_184592_cb();
        }
        return sigilHolding.func_77973_b() == RegistrarBloodArsenalItems.SIGIL_AUGMENTED_HOLDING;
    }
    
    protected void renderHotbarItem(final int x, final int y, final float partialTicks, final EntityPlayer player, final ItemStack stack) {
        if (!stack.func_190926_b()) {
            final float animation = stack.func_190921_D() - partialTicks;
            if (animation > 0.0f) {
                GlStateManager.func_179094_E();
                final float f1 = 1.0f + animation / 5.0f;
                GlStateManager.func_179109_b((float)(x + 8), (float)(y + 12), 0.0f);
                GlStateManager.func_179152_a(1.0f / f1, (f1 + 1.0f) / 2.0f, 1.0f);
                GlStateManager.func_179109_b((float)(-(x + 8)), (float)(-(y + 12)), 0.0f);
            }
            Minecraft.func_71410_x().func_175599_af().func_184391_a((EntityLivingBase)player, stack, x, y);
            if (animation > 0.0f) {
                GlStateManager.func_179121_F();
            }
            Minecraft.func_71410_x().func_175599_af().func_175030_a(Minecraft.func_71410_x().field_71466_p, stack, x, y);
        }
    }
    
    static {
        HOLDING_BAR = new Sprite(new ResourceLocation("bloodarsenal", "textures/gui/widgets.png"), 0, 0, 180, 22);
        SELECTED_OVERLAY = new Sprite(new ResourceLocation("bloodarsenal", "textures/gui/widgets.png"), 0, 22, 24, 24);
    }
}
