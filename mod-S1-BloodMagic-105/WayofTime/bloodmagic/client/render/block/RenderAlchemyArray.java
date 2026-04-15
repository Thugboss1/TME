// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.block;

import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyArray;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.alchemyArray.AlchemyCircleRenderer;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import WayofTime.bloodmagic.core.registry.AlchemyArrayRecipeRegistry;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderAlchemyArray extends TileEntitySpecialRenderer<TileAlchemyArray>
{
    public void render(final TileAlchemyArray alchemyArray, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final ItemStack inputStack = alchemyArray.func_70301_a(0);
        final ItemStack catalystStack = alchemyArray.func_70301_a(1);
        final int craftTime = alchemyArray.activeCounter;
        AlchemyCircleRenderer renderer = AlchemyArrayRecipeRegistry.getAlchemyCircleRenderer(inputStack, catalystStack);
        if (renderer == AlchemyArrayRecipeRegistry.DEFAULT_RENDERER) {
            final RecipeAlchemyArray recipe = BloodMagicAPI.INSTANCE.getRecipeRegistrar().getAlchemyArray(inputStack, catalystStack);
            if (recipe != null) {
                renderer = new AlchemyCircleRenderer(recipe.getCircleTexture());
            }
        }
        renderer.renderAt(alchemyArray, x, y, z, (craftTime > 0) ? (craftTime + partialTicks) : 0.0f);
    }
}
