// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.Config;
import blusunrize.immersiveengineering.client.ClientUtils;
import blusunrize.immersiveengineering.common.items.ItemEngineersBlueprint;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityModWorkbench;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderWorkbench extends TileEntitySpecialRenderer<TileEntityModWorkbench>
{
    public void render(final TileEntityModWorkbench te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (te.dummy || !te.func_145831_w().func_175668_a(te.func_174877_v(), false)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        final EnumFacing facing = te.getFacing();
        final float angle = (facing == EnumFacing.NORTH) ? 0.0f : ((facing == EnumFacing.WEST) ? 90.0f : ((facing == EnumFacing.EAST) ? -90.0f : 180.0f));
        GlStateManager.func_179114_b(angle, 0.0f, 1.0f, 0.0f);
        ItemStack stack = (ItemStack)te.getInventory().get(0);
        boolean showIngredients = true;
        if (!stack.func_190926_b()) {
            if (stack.func_77973_b() instanceof ItemEngineersBlueprint) {
                GlStateManager.func_179094_E();
                final double playerDistanceSq = ClientUtils.mc().field_71439_g.func_174818_b(te.func_174877_v());
                if (!Config.IEConfig.disableFancyBlueprints && playerDistanceSq < 120.0) {
                    final BlueprintCraftingRecipe[] recipes = BlueprintCraftingRecipe.findRecipes(ItemNBTHelper.getString(stack, "blueprint"));
                    final float lineWidth = (playerDistanceSq < 25.0) ? 1.0f : ((playerDistanceSq < 40.0) ? 0.5f : 0.1f);
                    final int l = recipes.length;
                    final int perRow = (l > 6) ? (l - 3) : ((l > 4) ? (l - 2) : ((l == 1) ? 2 : ((l == 2) ? 3 : l)));
                    GlStateManager.func_179137_b(0.0, 0.501, 0.0);
                    GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(-22.5f, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179137_b(0.39, (l > 4) ? 0.72 : 0.78, 0.0);
                    final float scale = (l > 4) ? 0.009375f : 0.012f;
                    GlStateManager.func_179152_a(scale, -scale, scale);
                    for (int i = 0; i < l; ++i) {
                        final BlueprintCraftingRecipe recipe = recipes[i % recipes.length];
                        final TileRenderAutoWorkbench.BlueprintLines blueprint = (recipe == null) ? null : TileRenderAutoWorkbench.getBlueprintDrawable(recipe, te.func_145831_w());
                        if (blueprint != null) {
                            final double dX = (i < perRow) ? (0.93725 / scale - perRow * 16.6 + i * 16.6) : (0.70375 / scale - i % perRow * 16.6);
                            final double dY = (i < perRow) ? 0.0 : -0.15625;
                            GlStateManager.func_179137_b(dX, dY / scale, 0.0);
                            GlStateManager.func_179140_f();
                            GlStateManager.func_179129_p();
                            GlStateManager.func_179090_x();
                            GlStateManager.func_179147_l();
                            final float texScale = blueprint.textureScale / 16.0f;
                            GlStateManager.func_179152_a(1.0f / texScale, 1.0f / texScale, 1.0f / texScale);
                            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                            blueprint.draw(lineWidth);
                            GlStateManager.func_179152_a(texScale, texScale, texScale);
                            GlStateManager.func_179141_d();
                            GlStateManager.func_179098_w();
                            GlStateManager.func_179089_o();
                            GlStateManager.func_179145_e();
                            GlStateManager.func_179137_b(-dX, -dY / scale, 0.0);
                        }
                    }
                }
                GlStateManager.func_179121_F();
            }
            else {
                showIngredients = false;
                GlStateManager.func_179094_E();
                GlStateManager.func_179140_f();
                GlStateManager.func_179137_b(0.0, 0.5625, 0.0);
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179137_b(-0.875, 0.0, 0.0);
                GlStateManager.func_179152_a(0.75f, 0.75f, 0.75f);
                try {
                    ClientUtils.mc().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
                GlStateManager.func_179145_e();
                GlStateManager.func_179121_F();
            }
        }
        if (showIngredients) {
            GlStateManager.func_179140_f();
            for (int j = 1; j < te.getInventory().size(); ++j) {
                double dX2;
                double dZ;
                if (j < 5) {
                    dX2 = -0.5 + ((j == 2) ? -0.0625 : ((j == 4) ? 0.03215 : 0.0));
                    dZ = j * 0.25 - 0.625;
                }
                else {
                    dX2 = -1.25;
                    dZ = -0.125 + (j - 5) * -0.25;
                }
                stack = (ItemStack)te.getInventory().get(j);
                if (!stack.func_190926_b()) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179137_b(dX2, dZ, -0.515);
                    GlStateManager.func_179152_a(0.25f, 0.25f, 0.25f);
                    try {
                        ClientUtils.mc().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
                    }
                    catch (final Exception e2) {
                        e2.printStackTrace();
                    }
                    GlStateManager.func_179121_F();
                }
            }
            GlStateManager.func_179145_e();
        }
        GlStateManager.func_179121_F();
    }
}
