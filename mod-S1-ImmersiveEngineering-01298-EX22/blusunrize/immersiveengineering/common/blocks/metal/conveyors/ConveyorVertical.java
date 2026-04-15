// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal.conveyors;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Collection;
import blusunrize.immersiveengineering.client.models.ModelConveyor;
import blusunrize.immersiveengineering.client.ClientUtils;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import javax.vecmath.Matrix4f;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;

public class ConveyorVertical extends ConveyorBasic
{
    static final AxisAlignedBB[] verticalBounds;
    public static ResourceLocation texture_on;
    public static ResourceLocation texture_off;
    
    @Override
    public boolean renderWall(final TileEntity tile, final EnumFacing facing, final int wall) {
        return true;
    }
    
    @Override
    public boolean changeConveyorDirection() {
        return false;
    }
    
    @Override
    public boolean setConveyorDirection(final ConveyorHandler.ConveyorDirection dir) {
        return false;
    }
    
    @Override
    public String getModelCacheKey(final TileEntity tile, final EnumFacing facing) {
        String key = ConveyorHandler.reverseClassRegistry.get(this.getClass()).toString();
        key = key + "f" + facing.ordinal();
        key = key + "a" + (this.isActive(tile) ? 1 : 0);
        key = key + "b" + (this.renderBottomBelt(tile, facing) ? ("1" + (this.renderBottomWall(tile, facing, 0) ? "1" : "0") + (this.renderBottomWall(tile, facing, 1) ? "1" : "0")) : "000");
        key = key + "c" + this.getDyeColour();
        return key;
    }
    
    boolean renderBottomBelt(final TileEntity tile, final EnumFacing facing) {
        final TileEntity te = tile.func_145831_w().func_175625_s(tile.func_174877_v().func_177982_a(0, -1, 0));
        if (te instanceof ConveyorHandler.IConveyorTile && ((ConveyorHandler.IConveyorTile)te).getConveyorSubtype() != null) {
            for (final EnumFacing f : ((ConveyorHandler.IConveyorTile)te).getConveyorSubtype().sigTransportDirections(te, ((ConveyorHandler.IConveyorTile)te).getFacing())) {
                if (f == EnumFacing.UP) {
                    return false;
                }
            }
        }
        for (final EnumFacing f : EnumFacing.field_176754_o) {
            if (f != facing && this.isInwardConveyor(tile, f)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean isInwardConveyor(final TileEntity tile, final EnumFacing f) {
        TileEntity te = tile.func_145831_w().func_175625_s(tile.func_174877_v().func_177972_a(f));
        if (te instanceof ConveyorHandler.IConveyorTile) {
            final ConveyorHandler.IConveyorBelt sub = ((ConveyorHandler.IConveyorTile)te).getConveyorSubtype();
            if (sub != null) {
                for (final EnumFacing f2 : sub.sigTransportDirections(te, ((ConveyorHandler.IConveyorTile)te).getFacing())) {
                    if (f2 == EnumFacing.UP) {
                        break;
                    }
                    if (f == f2.func_176734_d()) {
                        return true;
                    }
                }
            }
        }
        te = tile.func_145831_w().func_175625_s(tile.func_174877_v().func_177982_a(0, -1, 0).func_177972_a(f));
        if (te instanceof ConveyorHandler.IConveyorTile) {
            final ConveyorHandler.IConveyorBelt sub = ((ConveyorHandler.IConveyorTile)te).getConveyorSubtype();
            if (sub != null) {
                int b = 0;
                for (final EnumFacing f3 : sub.sigTransportDirections(te, ((ConveyorHandler.IConveyorTile)te).getFacing())) {
                    if (f == f3.func_176734_d()) {
                        ++b;
                    }
                    else if (EnumFacing.UP == f3) {
                        ++b;
                    }
                    if (b == 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    protected boolean renderBottomWall(final TileEntity tile, final EnumFacing facing, final int wall) {
        return super.renderWall(tile, facing, wall);
    }
    
    @Override
    public EnumFacing[] sigTransportDirections(final TileEntity conveyorTile, final EnumFacing facing) {
        return new EnumFacing[] { EnumFacing.UP, facing };
    }
    
    @Override
    public Vec3d getDirection(final TileEntity conveyorTile, final Entity entity, final EnumFacing facing) {
        final BlockPos posWall = conveyorTile.func_174877_v().func_177972_a(facing);
        final double d = 0.625 + entity.field_70130_N;
        final double distToWall = Math.abs(((facing.func_176740_k() == EnumFacing.Axis.Z) ? posWall.func_177952_p() : posWall.func_177958_n()) + 0.5 - ((facing.func_176740_k() == EnumFacing.Axis.Z) ? entity.field_70161_v : entity.field_70165_t));
        if (distToWall > d) {
            return super.getDirection(conveyorTile, entity, facing);
        }
        final double vBase = (entity instanceof EntityLivingBase) ? 1.5 : 1.15;
        final double distY = Math.abs(conveyorTile.func_174877_v().func_177982_a(0, 1, 0).func_177956_o() + 0.5 - entity.field_70163_u);
        final double treshold = 0.9;
        final boolean contact = distY < treshold;
        double vX = entity.field_70159_w;
        double vY = 0.1 * vBase;
        double vZ = entity.field_70179_y;
        if (entity.field_70181_x < 0.0) {
            vY += entity.field_70181_x * 0.9;
        }
        if (!(entity instanceof EntityPlayer)) {
            vX = 0.05 * facing.func_82601_c();
            vZ = 0.05 * facing.func_82599_e();
            if (facing == EnumFacing.WEST || facing == EnumFacing.EAST) {
                if (entity.field_70161_v > conveyorTile.func_174877_v().func_177952_p() + 0.65) {
                    vZ = -0.1 * vBase;
                }
                else if (entity.field_70161_v < conveyorTile.func_174877_v().func_177952_p() + 0.35) {
                    vZ = 0.1 * vBase;
                }
            }
            else if (facing == EnumFacing.NORTH || facing == EnumFacing.SOUTH) {
                if (entity.field_70165_t > conveyorTile.func_174877_v().func_177958_n() + 0.65) {
                    vX = -0.1 * vBase;
                }
                else if (entity.field_70165_t < conveyorTile.func_174877_v().func_177958_n() + 0.35) {
                    vX = 0.1 * vBase;
                }
            }
        }
        final BlockPos upForward = conveyorTile.func_174877_v().func_177982_a(0, 1, 0);
        if (contact && !(Utils.getExistingTileEntity(conveyorTile.func_145831_w(), upForward) instanceof ConveyorHandler.IConveyorTile)) {
            vY *= 2.25;
        }
        return new Vec3d(vX, vY, vZ);
    }
    
    @Override
    public void onEntityCollision(final TileEntity tile, final Entity entity, final EnumFacing facing) {
        if (!this.isActive(tile)) {
            return;
        }
        final BlockPos posWall = tile.func_174877_v().func_177972_a(facing);
        final double d = 0.625 + entity.field_70130_N;
        final double distToWall = Math.abs(((facing.func_176740_k() == EnumFacing.Axis.Z) ? posWall.func_177952_p() : posWall.func_177958_n()) + 0.5 - ((facing.func_176740_k() == EnumFacing.Axis.Z) ? entity.field_70161_v : entity.field_70165_t));
        if (distToWall > d) {
            super.onEntityCollision(tile, entity, facing);
            return;
        }
        if (entity != null && !entity.field_70128_L && (!(entity instanceof EntityPlayer) || !entity.func_70093_af())) {
            final double distY = Math.abs(tile.func_174877_v().func_177982_a(0, 1, 0).func_177956_o() + 0.5 - entity.field_70163_u);
            final double treshold = 0.9;
            final boolean contact = distY < treshold;
            entity.field_70122_E = false;
            if (entity.field_70143_R < 3.0f) {
                entity.field_70143_R = 0.0f;
            }
            else {
                entity.field_70143_R *= (float)0.9;
            }
            final Vec3d vec = this.getDirection(tile, entity, facing);
            entity.field_70159_w = vec.field_72450_a;
            entity.field_70181_x = vec.field_72448_b;
            entity.field_70179_y = vec.field_72449_c;
            if (!contact) {
                ConveyorHandler.applyMagnetSupression(entity, (ConveyorHandler.IConveyorTile)tile);
            }
            else {
                final BlockPos posTop = tile.func_174877_v().func_177982_a(0, 1, 0);
                if (!(tile.func_145831_w().func_175625_s(posTop) instanceof ConveyorHandler.IConveyorTile) && (!tile.func_145831_w().func_175623_d(posTop) || !(tile.func_145831_w().func_175625_s(posTop.func_177972_a(facing)) instanceof ConveyorHandler.IConveyorTile))) {
                    ConveyorHandler.revertMagnetSupression(entity, (ConveyorHandler.IConveyorTile)tile);
                }
            }
            if (entity instanceof EntityItem) {
                final EntityItem item = (EntityItem)entity;
                if (!contact) {
                    item.func_174873_u();
                }
                else {
                    final TileEntity inventoryTile = tile.func_145831_w().func_175625_s(tile.func_174877_v().func_177982_a(0, 1, 0));
                    if (!tile.func_145831_w().field_72995_K && inventoryTile != null && !(inventoryTile instanceof ConveyorHandler.IConveyorTile)) {
                        final ItemStack stack = item.func_92059_d();
                        if (!stack.func_190926_b()) {
                            final ItemStack ret = Utils.insertStackIntoInventory(inventoryTile, stack, EnumFacing.DOWN);
                            if (ret.func_190926_b()) {
                                entity.func_70106_y();
                            }
                            else if (ret.func_190916_E() < stack.func_190916_E()) {
                                item.func_92058_a(ret);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public List<AxisAlignedBB> getSelectionBoxes(final TileEntity tile, final EnumFacing facing) {
        final ArrayList list = new ArrayList();
        if (facing.ordinal() > 1) {
            list.add(ConveyorVertical.verticalBounds[facing.ordinal() - 2]);
        }
        if (this.renderBottomBelt(tile, facing) || list.isEmpty()) {
            list.add(ConveyorVertical.conveyorBounds);
        }
        return list;
    }
    
    @Override
    public List<AxisAlignedBB> getColisionBoxes(final TileEntity tile, final EnumFacing facing) {
        final ArrayList list = new ArrayList();
        if (facing.ordinal() > 1) {
            list.add(ConveyorVertical.verticalBounds[facing.ordinal() - 2]);
        }
        if (this.renderBottomBelt(tile, facing) || list.isEmpty()) {
            list.add(ConveyorVertical.conveyorBounds);
        }
        return list;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Matrix4f modifyBaseRotationMatrix(final Matrix4f matrix, final TileEntity tile, final EnumFacing facing) {
        return new Matrix4(matrix).translate(0.0, 1.0, 0.0).rotate(1.5707963267948966, 1.0, 0.0, 0.0).toMatrix4f();
    }
    
    @Override
    public ResourceLocation getActiveTexture() {
        return ConveyorVertical.texture_on;
    }
    
    @Override
    public ResourceLocation getInactiveTexture() {
        return ConveyorVertical.texture_off;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> modifyQuads(final List<BakedQuad> baseModel, @Nullable final TileEntity tile, final EnumFacing facing) {
        if (tile != null && this.renderBottomBelt(tile, facing)) {
            final TextureAtlasSprite sprite = ClientUtils.getSprite(this.isActive(tile) ? ConveyorBasic.texture_on : ConveyorBasic.texture_off);
            final TextureAtlasSprite spriteColour = ClientUtils.getSprite(this.getColouredStripesTexture());
            final boolean[] walls = { this.renderBottomWall(tile, facing, 0), this.renderBottomWall(tile, facing, 1) };
            baseModel.addAll(ModelConveyor.getBaseConveyor(facing, 0.875f, new Matrix4(facing), ConveyorHandler.ConveyorDirection.HORIZONTAL, sprite, walls, new boolean[] { true, false }, spriteColour, this.getDyeColour()));
        }
        return baseModel;
    }
    
    static {
        verticalBounds = new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.125), new AxisAlignedBB(0.0, 0.0, 0.875, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.125, 1.0, 1.0), new AxisAlignedBB(0.875, 0.0, 0.0, 1.0, 1.0, 1.0) };
        ConveyorVertical.texture_on = new ResourceLocation("immersiveengineering:blocks/conveyor_vertical");
        ConveyorVertical.texture_off = new ResourceLocation("immersiveengineering:blocks/conveyor_vertical_off");
    }
}
