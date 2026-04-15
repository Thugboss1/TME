// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon.button;

import java.util.List;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;

public class GuiButtonDoot extends GuiButtonLexicon
{
    public GuiButtonDoot(final int id, final int x, final int y) {
        super(id, x, y, 16, 16, "");
    }
    
    public void func_191745_a(@Nonnull final Minecraft par1Minecraft, final int par2, final int par3, final float partialTicks) {
        this.field_146123_n = (par2 >= this.field_146128_h && par3 >= this.field_146129_i && par2 < this.field_146128_h + this.field_146120_f && par3 < this.field_146129_i + this.field_146121_g);
        final int k = this.func_146114_a(this.field_146123_n);
        par1Minecraft.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        par1Minecraft.func_175599_af().func_175042_a(new ItemStack(ModItems.cacophonium), this.field_146128_h, this.field_146129_i);
        par1Minecraft.func_175599_af().func_175042_a(new ItemStack(Items.field_151152_bP), this.field_146128_h + 8, this.field_146129_i + 2);
        GlStateManager.func_179140_f();
        final List<String> tooltip = new ArrayList<String>();
        tooltip.add(TextFormatting.LIGHT_PURPLE + "Happy Birthday Vazkii!");
        tooltip.add(TextFormatting.GRAY + "doot doot");
        if (k == 2) {
            RenderHelper.renderTooltip(this.field_146128_h - 100, this.field_146129_i + 36, tooltip);
        }
        GlStateManager.func_179141_d();
    }
}
