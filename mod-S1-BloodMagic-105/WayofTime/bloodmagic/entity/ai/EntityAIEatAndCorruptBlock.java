// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.inversion.CorruptionHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.entity.mob.EntityAspectedDemonBase;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIEatAndCorruptBlock extends EntityAIBase
{
    private final EntityAspectedDemonBase grassEaterEntity;
    private final World world;
    int eatingGrassTimer;
    
    public EntityAIEatAndCorruptBlock(final EntityAspectedDemonBase entity) {
        this.grassEaterEntity = entity;
        this.world = entity.func_130014_f_();
        this.func_75248_a(7);
    }
    
    public boolean func_75250_a() {
        if (this.grassEaterEntity.func_70681_au().nextInt(50) != 0) {
            return false;
        }
        final BlockPos pos = new BlockPos(this.grassEaterEntity.field_70165_t, this.grassEaterEntity.field_70163_u, this.grassEaterEntity.field_70161_v).func_177977_b();
        final IBlockState offsetState = this.world.func_180495_p(pos);
        final Block offsetBlock = offsetState.func_177230_c();
        return CorruptionHandler.isBlockCorruptible(this.world, this.grassEaterEntity.getType(), pos, offsetState, offsetBlock);
    }
    
    public void func_75249_e() {
        this.eatingGrassTimer = 40;
        this.world.func_72960_a((Entity)this.grassEaterEntity, (byte)10);
        this.grassEaterEntity.func_70661_as().func_75499_g();
    }
    
    public void func_75251_c() {
        this.eatingGrassTimer = 0;
    }
    
    public boolean continueExecuting() {
        return this.eatingGrassTimer > 0;
    }
    
    public int getEatingGrassTimer() {
        return this.eatingGrassTimer;
    }
    
    public void func_75246_d() {
        this.eatingGrassTimer = Math.max(0, this.eatingGrassTimer - 1);
        if (this.eatingGrassTimer == 4) {
            final BlockPos blockpos = new BlockPos(this.grassEaterEntity.field_70165_t, this.grassEaterEntity.field_70163_u, this.grassEaterEntity.field_70161_v);
            final BlockPos offsetPos = blockpos.func_177977_b();
            final IBlockState offsetState = this.world.func_180495_p(offsetPos);
            final Block offsetBlock = offsetState.func_177230_c();
            if (CorruptionHandler.isBlockCorruptible(this.world, this.grassEaterEntity.getType(), offsetPos, offsetState, offsetBlock)) {
                this.world.func_175718_b(2001, offsetPos, Block.func_149682_b(offsetBlock));
                CorruptionHandler.corruptSurroundingBlocks(this.world, this.grassEaterEntity.getType(), offsetPos, 2, 0.5, 0.5);
                this.grassEaterEntity.func_70615_aA();
            }
        }
    }
}
