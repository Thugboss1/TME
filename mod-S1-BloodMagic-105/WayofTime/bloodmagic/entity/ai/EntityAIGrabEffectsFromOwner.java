// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.entity.mob.EntitySentientSpecter;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIGrabEffectsFromOwner extends EntityAIBase
{
    World theWorld;
    float minDist;
    private EntitySentientSpecter thePet;
    private EntityLivingBase theOwner;
    private double followSpeed;
    private PathNavigate petPathfinder;
    private int timeToRecalcPath;
    private float oldWaterCost;
    
    public EntityAIGrabEffectsFromOwner(final EntitySentientSpecter thePetIn, final double followSpeedIn, final float minDistIn) {
        this.thePet = thePetIn;
        this.theWorld = thePetIn.func_130014_f_();
        this.followSpeed = followSpeedIn;
        this.petPathfinder = thePetIn.func_70661_as();
        this.minDist = minDistIn;
        this.func_75248_a(3);
        if (!(thePetIn.func_70661_as() instanceof PathNavigateGround)) {
            throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
        }
    }
    
    public boolean func_75250_a() {
        final EntityLivingBase entitylivingbase = this.thePet.getOwner();
        if (entitylivingbase == null) {
            return false;
        }
        if (entitylivingbase instanceof EntityPlayer && ((EntityPlayer)entitylivingbase).func_175149_v()) {
            return false;
        }
        if (this.thePet.isStationary()) {
            return false;
        }
        if (!this.thePet.canStealEffectFromOwner(entitylivingbase)) {
            return false;
        }
        this.theOwner = entitylivingbase;
        return true;
    }
    
    public boolean continueExecuting() {
        return this.thePet.canStealEffectFromOwner(this.theOwner);
    }
    
    public void func_75249_e() {
        this.timeToRecalcPath = 0;
        this.oldWaterCost = this.thePet.func_184643_a(PathNodeType.WATER);
        this.thePet.func_184644_a(PathNodeType.WATER, 0.0f);
    }
    
    public void func_75251_c() {
        this.theOwner = null;
        this.petPathfinder.func_75499_g();
        this.thePet.func_184644_a(PathNodeType.WATER, this.oldWaterCost);
    }
    
    private boolean isEmptyBlock(final BlockPos pos) {
        final IBlockState iblockstate = this.theWorld.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        return block == Blocks.field_150350_a || !iblockstate.func_185917_h();
    }
    
    public void func_75246_d() {
        this.thePet.func_70671_ap().func_75651_a((Entity)this.theOwner, 10.0f, (float)this.thePet.func_70646_bf());
        if (this.thePet.func_70068_e((Entity)this.theOwner) < this.minDist * this.minDist && this.thePet.stealEffectsFromOwner(this.theOwner)) {
            return;
        }
        if (!this.thePet.isStationary() && --this.timeToRecalcPath <= 0) {
            this.timeToRecalcPath = 10;
            if (!this.petPathfinder.func_75497_a((Entity)this.theOwner, this.followSpeed) && !this.thePet.func_110167_bD() && this.thePet.func_70068_e((Entity)this.theOwner) >= 144.0) {
                final int i = MathHelper.func_76128_c(this.theOwner.field_70165_t) - 2;
                final int j = MathHelper.func_76128_c(this.theOwner.field_70161_v) - 2;
                final int k = MathHelper.func_76128_c(this.theOwner.func_174813_aQ().field_72338_b);
                for (int l = 0; l <= 4; ++l) {
                    for (int i2 = 0; i2 <= 4; ++i2) {
                        if ((l < 1 || i2 < 1 || l > 3 || i2 > 3) && this.theWorld.func_180495_p(new BlockPos(i + l, k - 1, j + i2)).func_185896_q() && this.isEmptyBlock(new BlockPos(i + l, k, j + i2)) && this.isEmptyBlock(new BlockPos(i + l, k + 1, j + i2))) {
                            this.thePet.func_70012_b((double)(i + l + 0.5f), (double)k, (double)(j + i2 + 0.5f), this.thePet.field_70177_z, this.thePet.field_70125_A);
                            this.petPathfinder.func_75499_g();
                            return;
                        }
                    }
                }
            }
        }
    }
}
