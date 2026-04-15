// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery.generation;

import net.minecraft.item.ItemBlock;
import codechicken.lib.model.bakedmodels.ModelProperties;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;

public interface IItemBakery extends IBakery
{
    @SideOnly(Side.CLIENT)
    @Nonnull
    List<BakedQuad> bakeItemQuads(@Nullable final EnumFacing p0, final ItemStack p1);
    
    @SideOnly(Side.CLIENT)
    default ModelProperties.PerspectiveProperties getModelProperties(final ItemStack stack) {
        return (stack.func_77973_b() instanceof ItemBlock) ? ModelProperties.PerspectiveProperties.DEFAULT_BLOCK : ModelProperties.PerspectiveProperties.DEFAULT_ITEM;
    }
}
