// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.util.IShaderRenderingCallback;
import thecodex6824.thaumicaugmentation.client.event.RenderEventHandler;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IStarfieldGlassType;
import net.minecraft.client.renderer.BufferBuilder;
import thecodex6824.thaumicaugmentation.common.tile.TileStarfieldGlass;
import net.minecraftforge.client.model.animation.FastTESR;

public class RenderStarfieldGlass extends FastTESR<TileStarfieldGlass>
{
    public void renderTileEntityFast(final TileStarfieldGlass te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float partial, final BufferBuilder buffer) {
        final World world = te.func_145831_w();
        final IBlockState state = world.func_180495_p(te.func_174877_v());
        if (state.func_177227_a().contains(IStarfieldGlassType.GLASS_TYPE)) {
            RenderEventHandler.onRenderShaderTile(((IStarfieldGlassType.GlassType)state.func_177229_b((IProperty)IStarfieldGlassType.GLASS_TYPE)).getShaderType(), te);
        }
    }
}
