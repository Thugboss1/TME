// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import thaumcraft.api.aspects.Aspect;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.concurrent.ThreadLocalRandom;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileCastedLight extends TileEntity implements ITickable
{
    protected boolean lastRenderState;
    protected int ticks;
    
    public TileCastedLight() {
        this.lastRenderState = TAConfig.reducedEffects.getValue();
        this.ticks = ThreadLocalRandom.current().nextInt(20);
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K && this.ticks++ % 5 == 0) {
            if (this.lastRenderState != TAConfig.reducedEffects.getValue()) {
                this.lastRenderState = !this.lastRenderState;
                this.field_145850_b.func_147458_c(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p(), this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
            }
            if (!this.lastRenderState) {
                ThaumicAugmentation.proxy.getRenderHelper().renderGlowingSphere(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5f, this.field_174879_c.func_177956_o() + 0.5f, this.field_174879_c.func_177952_p() + 0.5f, Aspect.LIGHT.getColor());
            }
        }
    }
}
