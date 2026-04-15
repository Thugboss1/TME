// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.entity;

import io.netty.buffer.ByteBuf;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.entity.EntityProjectileBase;

public class EntityArrow extends EntityProjectileBase
{
    public int roll;
    public int rollSpeed;
    
    public EntityArrow(final World world) {
        super(world);
        this.roll = 0;
        this.rollSpeed = 80;
    }
    
    public EntityArrow(final World world, final double d, final double d1, final double d2) {
        super(world, d, d1, d2);
        this.roll = 0;
        this.rollSpeed = 80;
    }
    
    public EntityArrow(final World world, final EntityPlayer player, final float speed, final float inaccuracy, final float power, final ItemStack stack, final ItemStack launchingStack) {
        super(world, player, speed, inaccuracy, power, stack, launchingStack);
        this.roll = 0;
        this.rollSpeed = 80;
    }
    
    @Override
    protected void onEntityHit(final Entity entityHit) {
        super.onEntityHit(entityHit);
        if (!this.func_130014_f_().field_72995_K && entityHit instanceof EntityLivingBase) {
            final EntityLivingBase entityLivingBaseHit = (EntityLivingBase)entityHit;
            entityLivingBaseHit.func_85034_r(entityLivingBaseHit.func_85035_bI() + 1);
        }
    }
    
    @Override
    protected void playHitBlockSound(final float speed, final IBlockState state) {
        this.func_184185_a(SoundEvents.field_187731_t, 1.0f, 1.2f / (this.field_70146_Z.nextFloat() * 0.2f + 0.9f));
    }
    
    @Override
    public void readSpawnData(final ByteBuf data) {
        super.readSpawnData(data);
        final int rollDir = this.field_70146_Z.nextBoolean() ? -1 : 1;
        this.rollSpeed = (int)(this.getSpeed() * 80.0f / 3.0f) * rollDir;
    }
}
