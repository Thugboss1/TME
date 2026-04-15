// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.world.World;
import mekanism.common.entity.EntityRobit;
import net.minecraft.entity.ai.EntityAIBase;

public abstract class RobitAIBase extends EntityAIBase
{
    protected EntityRobit theRobit;
    protected World world;
    protected float moveSpeed;
    protected PathNavigateGround thePathfinder;
    protected int ticker;
    protected float oldWaterCost;
    
    protected RobitAIBase(final EntityRobit entityRobit, final float speed) {
        this.theRobit = entityRobit;
        this.world = entityRobit.field_70170_p;
        this.moveSpeed = speed;
        this.thePathfinder = entityRobit.getNavigator();
    }
    
    public void func_75249_e() {
        this.ticker = 0;
        this.oldWaterCost = this.theRobit.func_184643_a(PathNodeType.WATER);
        this.theRobit.func_184644_a(PathNodeType.WATER, 0.0f);
    }
    
    public void func_75251_c() {
        this.thePathfinder.func_75499_g();
        this.theRobit.func_184644_a(PathNodeType.WATER, this.oldWaterCost);
    }
    
    protected void updateTask(final Entity target) {
        this.theRobit.func_70671_ap().func_75651_a(target, 6.0f, (float)(this.theRobit.func_70646_bf() / 10));
        final int ticker = this.ticker - 1;
        this.ticker = ticker;
        if (ticker <= 0) {
            this.ticker = 10;
            if (!this.thePathfinder.func_75497_a(target, (double)this.moveSpeed) && this.theRobit.func_70068_e(target) >= 144.0) {
                final int x = MathHelper.func_76128_c(target.field_70165_t) - 2;
                final int y = MathHelper.func_76128_c(target.func_174813_aQ().field_72338_b);
                final int z = MathHelper.func_76128_c(target.field_70161_v) - 2;
                for (int l = 0; l <= 4; ++l) {
                    for (int i1 = 0; i1 <= 4; ++i1) {
                        final BlockPos pos = new BlockPos(x + l, y, z + i1);
                        final BlockPos under = new BlockPos(x + l, y - 1, z + i1);
                        if ((l < 1 || i1 < 1 || l > 3 || i1 > 3) && this.world.func_180495_p(under).isSideSolid((IBlockAccess)this.world, under, EnumFacing.UP) && this.isEmptyBlock(pos) && this.isEmptyBlock(new BlockPos(x + l, y + 1, z + i1))) {
                            this.theRobit.func_70012_b((double)(x + l + 0.5f), (double)y, (double)(z + i1 + 0.5f), this.theRobit.field_70177_z, this.theRobit.field_70125_A);
                            this.thePathfinder.func_75499_g();
                            return;
                        }
                    }
                }
            }
        }
    }
    
    private boolean isEmptyBlock(final BlockPos pos) {
        final IBlockState iblockstate = this.world.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        return block == Blocks.field_150350_a || !iblockstate.func_185917_h();
    }
}
