// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.crusher;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.Color;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.util.compat.jei.JEIHelper;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.api.crafting.MultiblockRecipe;
import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.MultiblockRecipeWrapper;

public class CrusherRecipeWrapper extends MultiblockRecipeWrapper
{
    float[] chances;
    
    public CrusherRecipeWrapper(final CrusherRecipe recipe) {
        super(recipe);
        this.chances = recipe.secondaryChance;
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        for (int i = 0; i < this.recipeOutputs.length - 1; ++i) {
            final int x = 82 + i % 2 * 44;
            final int y = 21 + i / 2 * 18;
            JEIHelper.slotDrawable.draw(minecraft, x, y);
            if (i < this.chances.length) {
                minecraft.field_71466_p.func_78276_b(Utils.formatDouble(this.chances[i] * 100.0f, "0.##") + "%", x + 19, y + 6, Color.gray.getRGB());
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179126_j();
        ClientUtils.bindAtlas();
        GlStateManager.func_179109_b(50.0f, 20.0f, 16.5f);
        GlStateManager.func_179152_a(50.0f, -50.0f, 50.0f);
        minecraft.func_175599_af().func_181564_a(CrusherRecipeCategory.crusherStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179121_F();
    }
}
