// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.projectile.EntityTippedArrow;
import java.util.Iterator;
import java.util.List;
import javax.vecmath.Vector2d;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArrow;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLiving;

public class AlchemyArrayEffectArrowTurret extends AlchemyArrayEffect
{
    public EntityLiving target;
    public int arrowTimer;
    public static final int ARROW_WINDUP = 50;
    private int lastChestSlot;
    private double pitch;
    private double lastPitch;
    private double yaw;
    private double lastYaw;
    
    public AlchemyArrayEffectArrowTurret(final String key) {
        super(key);
        this.lastChestSlot = -1;
        this.pitch = 0.0;
        this.lastPitch = 0.0;
        this.yaw = 0.0;
        this.lastYaw = 0.0;
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        final BlockPos pos = tile.func_174877_v();
        final World world = tile.func_145831_w();
        final BlockPos chestPos = pos.func_177977_b();
        final TileEntity chestTile = world.func_175625_s(chestPos);
        if (chestTile == null) {
            return false;
        }
        final IItemHandler itemHandler = Utils.getInventory(chestTile, EnumFacing.UP);
        if (itemHandler == null) {
            return false;
        }
        ItemStack arrowStack = new ItemStack(Items.field_190931_a);
        if (this.lastChestSlot >= 0 && this.lastChestSlot < itemHandler.getSlots()) {
            final ItemStack testStack = itemHandler.extractItem(this.lastChestSlot, 1, true);
            if (testStack.func_190926_b() || !(testStack.func_77973_b() instanceof ItemArrow)) {
                this.lastChestSlot = -1;
            }
            else {
                arrowStack = testStack;
            }
        }
        if (this.lastChestSlot < 0) {
            for (int i = 0; i < itemHandler.getSlots(); ++i) {
                final ItemStack testStack2 = itemHandler.extractItem(i, 1, true);
                if (!testStack2.func_190926_b() && testStack2.func_77973_b() instanceof ItemArrow) {
                    arrowStack = testStack2;
                    this.lastChestSlot = i;
                    break;
                }
            }
        }
        if (this.lastChestSlot < 0) {
            return false;
        }
        if (this.canFireOnMob(world, pos, (Entity)this.target)) {
            final Vector2d pitchYaw = getPitchYaw(pos, (Entity)this.target);
            this.lastPitch = this.pitch;
            this.lastYaw = this.yaw;
            this.pitch = pitchYaw.x;
            this.yaw = pitchYaw.y;
            ++this.arrowTimer;
            if (this.arrowTimer >= 50) {
                this.fireOnTarget(world, pos, arrowStack, this.target);
                if (!world.field_72995_K) {
                    itemHandler.extractItem(this.lastChestSlot, 1, false);
                }
                this.arrowTimer = 0;
            }
            return false;
        }
        this.target = null;
        this.arrowTimer = -1;
        final List<EntityMob> mobsInRange = world.func_72872_a((Class)EntityMob.class, this.getBounds(pos));
        for (final EntityMob entity : mobsInRange) {
            if (this.canFireOnMob(world, pos, (Entity)entity)) {
                this.target = (EntityLiving)entity;
                this.arrowTimer = 0;
                return false;
            }
        }
        this.arrowTimer = -1;
        this.target = null;
        return false;
    }
    
    public double getPitch() {
        return this.pitch;
    }
    
    public double getLastPitch() {
        return this.lastPitch;
    }
    
    public double getYaw() {
        return this.yaw;
    }
    
    public double getLastYaw() {
        return this.lastYaw;
    }
    
    public void fireOnTarget(final World world, final BlockPos pos, final ItemStack arrowStack, final EntityLiving targetMob) {
        final float vel = 3.0f;
        final double damage = 2.0;
        if (!world.field_72995_K && arrowStack.func_77973_b() instanceof ItemArrow) {
            final EntityTippedArrow entityarrow = new EntityTippedArrow(world);
            entityarrow.func_184555_a(arrowStack);
            entityarrow.field_70165_t = pos.func_177958_n() + 0.5;
            entityarrow.field_70163_u = pos.func_177956_o() + 0.5;
            entityarrow.field_70161_v = pos.func_177952_p() + 0.5;
            final double d0 = targetMob.field_70165_t - (pos.func_177958_n() + 0.5);
            final double d2 = targetMob.field_70163_u + targetMob.field_70131_O - (pos.func_177956_o() + 0.5);
            final double d3 = targetMob.field_70161_v - (pos.func_177952_p() + 0.5);
            final double d4 = MathHelper.func_76133_a(d0 * d0 + d3 * d3);
            entityarrow.func_70239_b(damage);
            entityarrow.func_70186_c(d0, d2 + d4 * 0.05, d3, vel, 0.0f);
            world.func_72838_d((Entity)entityarrow);
        }
    }
    
    public static Vector2d getPitchYaw(final BlockPos pos, final Entity entityIn) {
        if (entityIn == null) {
            return new Vector2d(0.0, 0.0);
        }
        final double distanceX = entityIn.field_70165_t - (pos.func_177958_n() + 0.5);
        final double distanceY = entityIn.field_70163_u + entityIn.func_70047_e() - (pos.func_177956_o() + 0.5);
        final double distanceZ = entityIn.field_70161_v - (pos.func_177952_p() + 0.5);
        final double radialDistance = Math.sqrt(distanceX * distanceX + distanceZ * distanceZ);
        final double yaw = Math.atan2(-distanceX, distanceZ) * 180.0 / 3.141592653589793;
        final double pitch = -Math.atan2(distanceY, radialDistance) * 180.0 / 3.141592653589793;
        return new Vector2d(pitch, yaw);
    }
    
    public boolean canEntityBeSeen(final World world, final BlockPos pos, final Entity entityIn) {
        return world.func_147447_a(new Vec3d(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5), new Vec3d(entityIn.field_70165_t, entityIn.field_70163_u + entityIn.func_70047_e(), entityIn.field_70161_v), false, true, false) == null;
    }
    
    public boolean canFireOnMob(final World world, final BlockPos pos, final Entity entityIn) {
        return entityIn != null && !entityIn.field_70128_L && entityIn.func_174831_c(pos) <= this.getRange() * this.getRange() && entityIn.func_174831_c(pos) >= this.getMinRange() * this.getMinRange() && this.canEntityBeSeen(world, pos, entityIn);
    }
    
    public AxisAlignedBB getBounds(final BlockPos pos) {
        return new AxisAlignedBB(pos).func_72314_b((double)this.getRange(), (double)this.getRange(), (double)this.getRange());
    }
    
    public float getRange() {
        return 32.0f;
    }
    
    public float getMinRange() {
        return 3.0f;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectArrowTurret(this.key);
    }
}
