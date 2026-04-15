// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render;

import codechicken.lib.render.pipeline.attribute.SideAttribute;
import codechicken.lib.render.pipeline.attribute.LightCoordAttribute;
import codechicken.lib.render.pipeline.attribute.AttributeKey;
import codechicken.lib.lighting.LC;
import codechicken.lib.vec.Vertex5;
import java.util.function.Supplier;
import codechicken.lib.vec.Cuboid6;
import codechicken.lib.render.pipeline.IVertexSource;

public class BlockRenderer
{
    public static ThreadLocal<FullBlock> fullBlocks;
    @Deprecated
    public static FullBlock fullBlock;
    private static ThreadLocal<BlockFace> blockFaces;
    
    public static void renderFullBlock(final CCRenderState state, final int sideMask) {
        state.setModel(BlockRenderer.fullBlocks.get());
        renderFaces(state, sideMask);
    }
    
    public static void renderFaces(final CCRenderState state, final int sideMask) {
        if (sideMask == 63) {
            return;
        }
        for (int s = 0; s < 6; ++s) {
            if ((sideMask & 1 << s) == 0x0) {
                state.setVertexRange(s * 4, (s + 1) * 4);
                state.render();
            }
        }
    }
    
    public static void renderCuboid(final CCRenderState state, final Cuboid6 bounds, final int sideMask) {
        if (sideMask == 63) {
            return;
        }
        final BlockFace face = BlockRenderer.blockFaces.get();
        state.setModel(face);
        for (int s = 0; s < 6; ++s) {
            if ((sideMask & 1 << s) == 0x0) {
                face.loadCuboidFace(bounds, s);
                state.render();
            }
        }
    }
    
    static {
        BlockRenderer.fullBlocks = ThreadLocal.withInitial((Supplier<? extends FullBlock>)FullBlock::new);
        BlockRenderer.fullBlock = new FullBlock();
        BlockRenderer.blockFaces = ThreadLocal.withInitial((Supplier<? extends BlockFace>)BlockFace::new);
    }
    
    public static class BlockFace implements IVertexSource
    {
        public Vertex5[] verts;
        public LC[] lightCoords;
        public boolean lcComputed;
        public int side;
        
        public BlockFace() {
            this.verts = new Vertex5[] { new Vertex5(), new Vertex5(), new Vertex5(), new Vertex5() };
            this.lightCoords = new LC[] { new LC(), new LC(), new LC(), new LC() };
            this.lcComputed = false;
        }
        
        @Override
        public Vertex5[] getVertices() {
            return this.verts;
        }
        
        @Override
        public <T> T getAttributes(final AttributeKey<T> attr) {
            return (T)((LightCoordAttribute.attributeKey.equals(attr) && this.lcComputed) ? this.lightCoords : null);
        }
        
        @Override
        public boolean hasAttribute(final AttributeKey<?> attr) {
            return SideAttribute.attributeKey.equals(attr) || (LightCoordAttribute.attributeKey.equals(attr) && this.lcComputed);
        }
        
        @Override
        public void prepareVertex(final CCRenderState state) {
            state.side = this.side;
        }
        
        public BlockFace computeLightCoords() {
            if (!this.lcComputed) {
                for (int i = 0; i < 4; ++i) {
                    this.lightCoords[i].compute(this.verts[i].vec, this.side);
                }
                this.lcComputed = true;
            }
            return this;
        }
        
        public BlockFace loadCuboidFace(final Cuboid6 c, final int side) {
            final double x1 = c.min.x;
            final double x2 = c.max.x;
            final double y1 = c.min.y;
            final double y2 = c.max.y;
            final double z1 = c.min.z;
            final double z2 = c.max.z;
            this.side = side;
            this.lcComputed = false;
            switch (side) {
                case 0: {
                    final double u1 = x1;
                    final double v1 = z1;
                    final double u2 = x2;
                    final double v2 = z2;
                    this.verts[0].set(x1, y1, z2, u1, v2, 0);
                    this.verts[1].set(x1, y1, z1, u1, v1, 0);
                    this.verts[2].set(x2, y1, z1, u2, v1, 0);
                    this.verts[3].set(x2, y1, z2, u2, v2, 0);
                    break;
                }
                case 1: {
                    final double u1 = x1;
                    final double v1 = z1;
                    final double u2 = x2;
                    final double v2 = z2;
                    this.verts[0].set(x2, y2, z2, u2, v2, 1);
                    this.verts[1].set(x2, y2, z1, u2, v1, 1);
                    this.verts[2].set(x1, y2, z1, u1, v1, 1);
                    this.verts[3].set(x1, y2, z2, u1, v2, 1);
                    break;
                }
                case 2: {
                    final double u1 = 1.0 - x1;
                    final double v1 = 1.0 - y2;
                    final double u2 = 1.0 - x2;
                    final double v2 = 1.0 - y1;
                    this.verts[0].set(x1, y1, z1, u1, v2, 2);
                    this.verts[1].set(x1, y2, z1, u1, v1, 2);
                    this.verts[2].set(x2, y2, z1, u2, v1, 2);
                    this.verts[3].set(x2, y1, z1, u2, v2, 2);
                    break;
                }
                case 3: {
                    final double u1 = x1;
                    final double v1 = 1.0 - y2;
                    final double u2 = x2;
                    final double v2 = 1.0 - y1;
                    this.verts[0].set(x2, y1, z2, u2, v2, 3);
                    this.verts[1].set(x2, y2, z2, u2, v1, 3);
                    this.verts[2].set(x1, y2, z2, u1, v1, 3);
                    this.verts[3].set(x1, y1, z2, u1, v2, 3);
                    break;
                }
                case 4: {
                    final double u1 = z1;
                    final double v1 = 1.0 - y2;
                    final double u2 = z2;
                    final double v2 = 1.0 - y1;
                    this.verts[0].set(x1, y1, z2, u2, v2, 4);
                    this.verts[1].set(x1, y2, z2, u2, v1, 4);
                    this.verts[2].set(x1, y2, z1, u1, v1, 4);
                    this.verts[3].set(x1, y1, z1, u1, v2, 4);
                    break;
                }
                case 5: {
                    final double u1 = 1.0 - z1;
                    final double v1 = 1.0 - y2;
                    final double u2 = 1.0 - z2;
                    final double v2 = 1.0 - y1;
                    this.verts[0].set(x2, y1, z1, u1, v2, 5);
                    this.verts[1].set(x2, y2, z1, u1, v1, 5);
                    this.verts[2].set(x2, y2, z2, u2, v1, 5);
                    this.verts[3].set(x2, y1, z2, u2, v2, 5);
                    break;
                }
            }
            return this;
        }
    }
    
    public static class FullBlock implements IVertexSource
    {
        public Vertex5[] verts;
        public LC[] lightCoords;
        
        public FullBlock() {
            this.verts = CCModel.quadModel(24).generateBlock(0, Cuboid6.full).verts;
            this.lightCoords = new LC[24];
            for (int i = 0; i < 24; ++i) {
                this.lightCoords[i] = new LC().compute(this.verts[i].vec, i / 4);
            }
        }
        
        @Override
        public Vertex5[] getVertices() {
            return this.verts;
        }
        
        @Override
        public <T> T getAttributes(final AttributeKey<T> attr) {
            return (T)(LightCoordAttribute.attributeKey.equals(attr) ? this.lightCoords : null);
        }
        
        @Override
        public boolean hasAttribute(final AttributeKey<?> attr) {
            return SideAttribute.attributeKey.equals(attr) || LightCoordAttribute.attributeKey.equals(attr);
        }
        
        @Override
        public void prepareVertex(final CCRenderState state) {
            state.side = state.vertexIndex >> 2;
        }
    }
}
