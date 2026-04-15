// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.lighting;

import codechicken.lib.render.pipeline.VertexAttribute;
import codechicken.lib.render.CCRenderState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import codechicken.lib.render.pipeline.IVertexOperation;

public class SimpleBrightnessModel implements IVertexOperation
{
    public static final int operationIndex;
    public static SimpleBrightnessModel instance;
    public IBlockAccess access;
    public BlockPos pos;
    private int sampled;
    private int[] samples;
    private BlockPos c;
    
    public SimpleBrightnessModel() {
        this.pos = BlockPos.field_177992_a;
        this.sampled = 0;
        this.samples = new int[6];
        this.c = BlockPos.field_177992_a;
    }
    
    public void locate(final IBlockAccess a, final BlockPos bPos) {
        this.access = a;
        this.pos = bPos;
        this.sampled = 0;
    }
    
    public int sample(final int side) {
        if ((this.sampled & 1 << side) == 0x0) {
            this.c = this.pos.func_177972_a(EnumFacing.field_82609_l[side]);
            final IBlockState b = this.access.func_180495_p(this.c);
            this.samples[side] = this.access.func_175626_b(this.c, b.func_177230_c().getLightValue(b, this.access, this.c));
            this.sampled |= 1 << side;
        }
        return this.samples[side];
    }
    
    @Override
    public boolean load(final CCRenderState state) {
        state.pipeline.addDependency(state.sideAttrib);
        return true;
    }
    
    @Override
    public void operate(final CCRenderState state) {
        state.brightness = this.sample(state.side);
    }
    
    @Override
    public int operationID() {
        return SimpleBrightnessModel.operationIndex;
    }
    
    static {
        operationIndex = CCRenderState.registerOperation();
        SimpleBrightnessModel.instance = new SimpleBrightnessModel();
    }
}
