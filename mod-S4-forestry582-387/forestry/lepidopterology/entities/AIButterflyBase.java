// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.entities;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.ai.EntityAIBase;

public abstract class AIButterflyBase extends EntityAIBase
{
    protected final EntityButterfly entity;
    
    protected AIButterflyBase(final EntityButterfly entity) {
        this.entity = entity;
    }
    
    @Nullable
    protected Vec3d getRandomDestination() {
        if (this.entity.func_70090_H()) {
            return this.getRandomDestinationUpwards();
        }
        final Vec3d entityPos = new Vec3d(this.entity.field_70165_t, this.entity.field_70163_u, this.entity.field_70161_v);
        final Vec3d randomTarget = RandomPositionGenerator.func_75461_b((EntityCreature)this.entity, 16, 7, entityPos);
        if (randomTarget != null && this.validateDestination(randomTarget, false)) {
            return randomTarget;
        }
        return null;
    }
    
    @Nullable
    protected Vec3d getRandomDestinationUpwards() {
        final Vec3d destination = new Vec3d(this.entity.field_70165_t, this.entity.field_70163_u + this.entity.func_70681_au().nextInt(10) + 2.0, this.entity.field_70161_v);
        if (this.validateDestination(destination, true)) {
            return destination;
        }
        return null;
    }
    
    private boolean validateDestination(final Vec3d dest, final boolean allowFluids) {
        if (dest.field_72448_b < 1.0) {
            return false;
        }
        final BlockPos pos = new BlockPos(dest);
        if (!this.entity.field_70170_p.func_175667_e(pos)) {
            return false;
        }
        final IBlockState blockState = this.entity.field_70170_p.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        return (allowFluids || !blockState.func_185904_a().func_76224_d()) && block.func_176205_b((IBlockAccess)this.entity.field_70170_p, pos) && this.entity.getButterfly().isAcceptedEnvironment(this.entity.field_70170_p, dest.field_72450_a, dest.field_72448_b, dest.field_72449_c);
    }
}
