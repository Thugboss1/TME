// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import net.minecraft.block.state.IBlockState;

public class FacadeRenderState
{
    private final IBlockState sourceBlock;
    private final boolean transparent;
    
    public FacadeRenderState(final IBlockState sourceBlock, final boolean transparent) {
        this.sourceBlock = sourceBlock;
        this.transparent = transparent;
    }
    
    public IBlockState getSourceBlock() {
        return this.sourceBlock;
    }
    
    public boolean isTransparent() {
        return this.transparent;
    }
}
