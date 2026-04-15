// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.metalpress;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.api.crafting.MultiblockRecipe;
import blusunrize.immersiveengineering.api.crafting.MetalPressRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.MultiblockRecipeWrapper;

public class MetalPressRecipeWrapper extends MultiblockRecipeWrapper
{
    public MetalPressRecipeWrapper(final MetalPressRecipe recipe) {
        super(recipe);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179126_j();
        ClientUtils.bindAtlas();
        GlStateManager.func_179109_b(60.0f, 20.0f, 16.5f);
        GlStateManager.func_179152_a(50.0f, -50.0f, 50.0f);
        minecraft.func_175599_af().func_181564_a(MetalPressRecipeCategory.metalPressStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179121_F();
    }
}
