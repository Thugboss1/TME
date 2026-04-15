// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.api.items.IVampirismCrossbowArrow;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Random;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.items.IEntityCrossbowArrow;
import net.minecraft.entity.projectile.EntityArrow;

public class EntityCrossbowArrow extends EntityArrow implements IEntityCrossbowArrow
{
    @Nonnull
    private ItemStack arrowStack;
    private boolean ignoreHurtTimer;
    
    public static EntityCrossbowArrow createWithShooter(final World world, final EntityLivingBase shooter, final double heightOffset, final double centerOffset, final boolean rightHanded, final ItemStack arrow) {
        double yaw = (shooter.field_70177_z - 90.0f) / 180.0f * 3.141592653589793;
        if (rightHanded) {
            yaw += 3.141592653589793;
        }
        final double posX = shooter.field_70165_t - Math.sin(yaw) * centerOffset;
        final double posZ = shooter.field_70161_v + Math.cos(yaw) * centerOffset;
        final EntityCrossbowArrow entityArrow = new EntityCrossbowArrow(world, posX, shooter.field_70163_u + shooter.func_70047_e() - 0.10000000149011612 + heightOffset, posZ, arrow);
        entityArrow.field_70250_c = (Entity)shooter;
        if (shooter instanceof EntityPlayer) {
            entityArrow.field_70251_a = EntityArrow.PickupStatus.ALLOWED;
        }
        return entityArrow;
    }
    
    public EntityCrossbowArrow(final World world) {
        super(world);
        this.arrowStack = new ItemStack((Item)ModItems.crossbow_arrow);
        this.ignoreHurtTimer = false;
    }
    
    public EntityCrossbowArrow(final World worldIn, final double x, final double y, final double z, final ItemStack arrow) {
        this(worldIn);
        this.func_70107_b(x, y, z);
        (this.arrowStack = arrow.func_77946_l()).func_190920_e(1);
    }
    
    public Random getRNG() {
        return this.field_70146_Z;
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.arrowStack.deserializeNBT(compound.func_74775_l("arrowStack"));
    }
    
    public void setIgnoreHurtTimer() {
        this.ignoreHurtTimer = true;
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74782_a("arrowStack", (NBTBase)this.arrowStack.func_77955_b(new NBTTagCompound()));
    }
    
    protected void func_184548_a(final EntityLivingBase living) {
        super.func_184548_a(living);
        final Item item = this.arrowStack.func_77973_b();
        if (item instanceof IVampirismCrossbowArrow) {
            if (this.ignoreHurtTimer && living.field_70172_ad > 0) {
                living.field_70172_ad = 0;
            }
            ((IVampirismCrossbowArrow)item).onHitEntity(this.arrowStack, living, this, (Entity)((this.field_70250_c == null) ? this : this.field_70250_c));
        }
    }
    
    protected ItemStack func_184550_j() {
        return this.arrowStack;
    }
    
    protected void func_184549_a(final RayTraceResult raytraceResultIn) {
        if (raytraceResultIn.field_72308_g == null) {
            final Item item = this.arrowStack.func_77973_b();
            if (item instanceof IVampirismCrossbowArrow) {
                ((IVampirismCrossbowArrow)item).onHitBlock(this.arrowStack, raytraceResultIn.func_178782_a(), this, (Entity)((this.field_70250_c == null) ? this : this.field_70250_c));
            }
        }
        super.func_184549_a(raytraceResultIn);
    }
}
