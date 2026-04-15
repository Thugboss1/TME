// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.ingredients.item;

import net.minecraftforge.common.IRarity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import mezz.jei.util.Translator;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import mezz.jei.util.Log;
import mezz.jei.util.ErrorUtil;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredientRenderer;

public class ItemStackRenderer implements IIngredientRenderer<ItemStack>
{
    @Override
    public void render(final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final ItemStack ingredient) {
        if (ingredient != null) {
            GlStateManager.func_179126_j();
            RenderHelper.func_74520_c();
            final FontRenderer font = this.getFontRenderer(minecraft, ingredient);
            minecraft.func_175599_af().func_184391_a((EntityLivingBase)null, ingredient, xPosition, yPosition);
            minecraft.func_175599_af().func_180453_a(font, ingredient, xPosition, yPosition, (String)null);
            GlStateManager.func_179084_k();
            RenderHelper.func_74518_a();
        }
    }
    
    @Override
    public List<String> getTooltip(final Minecraft minecraft, final ItemStack ingredient, final ITooltipFlag tooltipFlag) {
        final EntityPlayer player = (EntityPlayer)minecraft.field_71439_g;
        List<String> list;
        try {
            list = ingredient.func_82840_a(player, tooltipFlag);
        }
        catch (final RuntimeException | LinkageError e) {
            final String itemStackInfo = ErrorUtil.getItemStackInfo(ingredient);
            Log.get().error("Failed to get tooltip: {}", (Object)itemStackInfo, (Object)e);
            list = new ArrayList<String>();
            list.add(TextFormatting.RED + Translator.translateToLocal("jei.tooltip.error.crash"));
            return list;
        }
        IRarity rarity;
        try {
            rarity = ingredient.func_77973_b().getForgeRarity(ingredient);
        }
        catch (final RuntimeException | LinkageError e2) {
            final String itemStackInfo2 = ErrorUtil.getItemStackInfo(ingredient);
            Log.get().error("Failed to get rarity: {}", (Object)itemStackInfo2, (Object)e2);
            rarity = (IRarity)EnumRarity.COMMON;
        }
        for (int k = 0; k < list.size(); ++k) {
            if (k == 0) {
                list.set(k, rarity.getColor() + list.get(k));
            }
            else {
                list.set(k, TextFormatting.GRAY + list.get(k));
            }
        }
        return list;
    }
    
    @Override
    public FontRenderer getFontRenderer(final Minecraft minecraft, final ItemStack ingredient) {
        FontRenderer fontRenderer = ingredient.func_77973_b().getFontRenderer(ingredient);
        if (fontRenderer == null) {
            fontRenderer = minecraft.field_71466_p;
        }
        return fontRenderer;
    }
}
