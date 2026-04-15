// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import java.util.Iterator;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class WidgetTileBackground extends WidgetBase
{
    private final World world;
    private final BlockPos pos;
    
    public WidgetTileBackground(final World world, final BlockPos pos, final int y, final int size) {
        super((170 - size) / 2, y, size, size);
        this.world = world;
        this.pos = pos;
    }
    
    @Override
    public void addToContainer(final DynamicContainer container) {
        super.addToContainer(container);
        this.x = (container.width - this.w) / 2;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
    }
    
    public void renderQuads(final IVertexBuffer t, final List<BakedQuad> quadList, final float x, final float y, final float z) {
        for (final BakedQuad bakedQuad : quadList) {
            this.renderQuad(t, bakedQuad, x, y, z);
        }
    }
    
    private void renderQuad(final IVertexBuffer t, final BakedQuad bakedQuad, final float x, final float y, final float z) {
        final int[] vertexData = bakedQuad.func_178209_a();
        for (int i = 0; i < 4; ++i) {
            t.pos(x + this.w * Float.intBitsToFloat(vertexData[i * 7]), y + this.h * (1.0f - Float.intBitsToFloat(vertexData[i * 7 + 1])), z).endVertex();
        }
    }
    
    @Override
    public List<String> getToolTip() {
        return null;
    }
}
