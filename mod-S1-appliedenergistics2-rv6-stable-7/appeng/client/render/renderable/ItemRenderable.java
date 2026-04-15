// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.renderable;

import net.minecraft.client.renderer.BufferBuilder;
import java.nio.FloatBuffer;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import org.lwjgl.BufferUtils;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.util.vector.Matrix4f;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;
import java.util.function.Function;
import net.minecraft.tileentity.TileEntity;

public class ItemRenderable<T extends TileEntity> implements Renderable<T>
{
    private final Function<T, Pair<ItemStack, Matrix4f>> f;
    
    public ItemRenderable(final Function<T, Pair<ItemStack, Matrix4f>> f) {
        this.f = f;
    }
    
    @Override
    public void renderTileEntityAt(final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage) {
        final Pair<ItemStack, Matrix4f> pair = this.f.apply(te);
        if (pair != null && pair.getLeft() != null) {
            GlStateManager.func_179094_E();
            if (pair.getRight() != null) {
                final FloatBuffer matrix = BufferUtils.createFloatBuffer(16);
                ((Matrix4f)pair.getRight()).store(matrix);
                matrix.flip();
                GlStateManager.func_179110_a(matrix);
            }
            Minecraft.func_71410_x().func_175599_af().func_181564_a((ItemStack)pair.getLeft(), ItemCameraTransforms.TransformType.GROUND);
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    public void renderTileEntityFast(final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final BufferBuilder buffer) {
    }
}
