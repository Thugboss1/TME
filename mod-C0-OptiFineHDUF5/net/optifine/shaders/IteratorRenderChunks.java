// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

import net.optifine.BlockPosM;
import java.util.Iterator;

public class IteratorRenderChunks implements Iterator<bxr>
{
    private bvh viewFrustum;
    private Iterator3d Iterator3d;
    private BlockPosM posBlock;
    
    public IteratorRenderChunks(final bvh viewFrustum, final et posStart, final et posEnd, final int width, final int height) {
        this.posBlock = new BlockPosM(0, 0, 0);
        this.viewFrustum = viewFrustum;
        this.Iterator3d = new Iterator3d(posStart, posEnd, width, height);
    }
    
    @Override
    public boolean hasNext() {
        return this.Iterator3d.hasNext();
    }
    
    @Override
    public bxr next() {
        final et pos = this.Iterator3d.next();
        this.posBlock.setXyz(pos.p() << 4, pos.q() << 4, pos.r() << 4);
        final bxr rc = this.viewFrustum.a((et)this.posBlock);
        return rc;
    }
    
    @Override
    public void remove() {
        throw new RuntimeException("Not implemented");
    }
}
