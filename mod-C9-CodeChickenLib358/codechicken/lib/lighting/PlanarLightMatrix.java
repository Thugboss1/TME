// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.lighting;

import codechicken.lib.render.pipeline.VertexAttribute;
import codechicken.lib.render.CCRenderState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public class PlanarLightMatrix extends PlanarLightModel
{
    public static final int operationIndex;
    public static PlanarLightMatrix instance;
    public IBlockAccess access;
    public BlockPos pos;
    private int sampled;
    public int[] brightness;
    
    public PlanarLightMatrix() {
        super(PlanarLightModel.standardLightModel.colours);
        this.pos = BlockPos.field_177992_a;
        this.sampled = 0;
        this.brightness = new int[6];
    }
    
    public PlanarLightMatrix locate(final IBlockAccess a, final BlockPos bPos) {
        this.access = a;
        this.pos = bPos;
        this.sampled = 0;
        return this;
    }
    
    public int brightness(final int side) {
        if ((this.sampled & 1 << side) == 0x0) {
            final IBlockState b = this.access.func_180495_p(this.pos);
            this.brightness[side] = this.access.func_175626_b(this.pos, b.func_177230_c().getLightValue(b, this.access, this.pos));
            this.sampled |= 1 << side;
        }
        return this.brightness[side];
    }
    
    @Override
    public boolean load(final CCRenderState state) {
        state.pipeline.addDependency(state.sideAttrib);
        return true;
    }
    
    @Override
    public void operate(final CCRenderState state) {
        super.operate(state);
        state.brightness = this.brightness(state.side);
    }
    
    @Override
    public int operationID() {
        return PlanarLightMatrix.operationIndex;
    }
    
    static {
        operationIndex = CCRenderState.registerOperation();
        PlanarLightMatrix.instance = new PlanarLightMatrix();
    }
}
