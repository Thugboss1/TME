// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class TileEntityConveyorVertical extends TileEntityConveyorBelt
{
    @Override
    public void onEntityCollision(final World world, final Entity entity) {
        if (entity != null && !entity.field_70128_L) {
            if (world.func_175687_A(this.field_174879_c) > 0) {
                return;
            }
            final double vBase = (entity instanceof EntityLivingBase) ? 1.5 : 1.15;
            final double distY = Math.abs(this.func_174877_v().func_177982_a(0, 1, 0).func_177956_o() + 0.5 - entity.field_70163_u);
            final double treshold = 0.9;
            final boolean contact = distY < treshold;
            double vX = entity.field_70159_w;
            double vY = 0.1 * vBase;
            double vZ = entity.field_70179_y;
            if (entity.field_70181_x < 0.0) {
                vY += entity.field_70181_x * 0.9;
            }
            if (!(entity instanceof EntityPlayer)) {
                vX = 0.05 * this.facing.func_82601_c();
                vZ = 0.05 * this.facing.func_82599_e();
                if (this.facing == EnumFacing.WEST || this.facing == EnumFacing.EAST) {
                    if (entity.field_70161_v > this.func_174877_v().func_177952_p() + 0.65) {
                        vZ = -0.1 * vBase;
                    }
                    else if (entity.field_70161_v < this.func_174877_v().func_177952_p() + 0.35) {
                        vZ = 0.1 * vBase;
                    }
                }
                else if (this.facing == EnumFacing.NORTH || this.facing == EnumFacing.SOUTH) {
                    if (entity.field_70165_t > this.func_174877_v().func_177958_n() + 0.65) {
                        vX = -0.1 * vBase;
                    }
                    else if (entity.field_70165_t < this.func_174877_v().func_177958_n() + 0.35) {
                        vX = 0.1 * vBase;
                    }
                }
            }
            if (contact && !(world.func_175625_s(this.func_174877_v().func_177982_a(0, 1, 0)) instanceof TileEntityConveyorVertical)) {
                vY *= 2.25;
            }
            entity.field_70122_E = false;
            if (entity.field_70143_R < 3.0f) {
                entity.field_70143_R = 0.0f;
            }
            else {
                entity.field_70143_R *= (float)0.9;
            }
            entity.field_70159_w = vX;
            entity.field_70181_x = vY;
            entity.field_70179_y = vZ;
            if (entity instanceof EntityItem) {
                ((EntityItem)entity).func_174873_u();
                final TileEntity inventoryTile = world.func_175625_s(this.func_174877_v().func_177982_a(0, 1, 0));
                if (!world.field_72995_K && contact && inventoryTile != null && !(inventoryTile instanceof TileEntityConveyorBelt)) {
                    final ItemStack stack = ((EntityItem)entity).func_92059_d();
                    if (!stack.func_190926_b()) {
                        final ItemStack ret = Utils.insertStackIntoInventory(inventoryTile, stack, EnumFacing.DOWN);
                        if (ret.func_190926_b()) {
                            entity.func_70106_y();
                        }
                        else if (ret.func_190916_E() < stack.func_190916_E()) {
                            ((EntityItem)entity).func_92058_a(ret);
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    @Override
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return true;
    }
    
    @Override
    public float[] getBlockBounds() {
        final float minX = (this.facing == EnumFacing.EAST) ? 0.875f : 0.0f;
        final float maxX = (this.facing == EnumFacing.WEST) ? 0.125f : 1.0f;
        final float minZ = (this.facing == EnumFacing.SOUTH) ? 0.875f : 0.0f;
        final float maxZ = (this.facing == EnumFacing.NORTH) ? 0.125f : 1.0f;
        return new float[] { minX, 0.0f, minZ, maxX, 1.0f, maxZ };
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedColisionBounds() {
        return null;
    }
}
