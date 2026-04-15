// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.vecmath.Matrix4f;
import com.google.common.collect.Lists;
import java.util.List;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.LinkedHashMap;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.util.HashSet;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import java.util.function.BiConsumer;
import net.minecraft.tileentity.TileEntity;
import java.util.function.Function;
import java.util.Set;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;

public class ConveyorHandler
{
    public static HashMap<ResourceLocation, Class<? extends IConveyorBelt>> classRegistry;
    public static HashMap<ResourceLocation, Set<ResourceLocation>> substituteRegistry;
    public static HashMap<ResourceLocation, Function<TileEntity, ? extends IConveyorBelt>> functionRegistry;
    public static HashMap<Class<? extends IConveyorBelt>, ResourceLocation> reverseClassRegistry;
    public static Set<BiConsumer<Entity, IConveyorTile>> magnetSupressionFunctions;
    public static Set<BiConsumer<Entity, IConveyorTile>> magnetSupressionReverse;
    public static Block conveyorBlock;
    public static ResourceLocation textureConveyorColour;
    
    public static <T extends IConveyorBelt> boolean registerConveyorHandler(final ResourceLocation key, final Class<T> conveyorClass, final Function<TileEntity, T> function) {
        if (ConveyorHandler.classRegistry.containsKey(key)) {
            return false;
        }
        ConveyorHandler.classRegistry.put(key, conveyorClass);
        ConveyorHandler.reverseClassRegistry.put(conveyorClass, key);
        ConveyorHandler.functionRegistry.put(key, function);
        return true;
    }
    
    public static void registerSubstitute(final ResourceLocation key, final ResourceLocation substitute) {
        final Set<ResourceLocation> registeredSubstitutes = ConveyorHandler.substituteRegistry.computeIfAbsent(key, k -> new HashSet());
        registeredSubstitutes.add(substitute);
    }
    
    public static IConveyorBelt getConveyor(final ResourceLocation key, @Nullable final TileEntity tile) {
        final Function<TileEntity, ? extends IConveyorBelt> func = ConveyorHandler.functionRegistry.get(key);
        if (func != null) {
            return (IConveyorBelt)func.apply(tile);
        }
        return null;
    }
    
    public static ItemStack getConveyorStack(final String key) {
        final ItemStack stack = new ItemStack(ConveyorHandler.conveyorBlock);
        stack.func_77982_d(new NBTTagCompound());
        stack.func_77978_p().func_74778_a("conveyorType", key);
        return stack;
    }
    
    public static boolean isConveyor(final World world, final BlockPos pos, @Nonnull final String key, @Nullable final EnumFacing facing) {
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof IConveyorTile)) {
            return false;
        }
        if (facing != null && !facing.equals((Object)((IConveyorTile)tile).getFacing())) {
            return false;
        }
        final IConveyorBelt conveyor = ((IConveyorTile)tile).getConveyorSubtype();
        if (conveyor == null) {
            return false;
        }
        final ResourceLocation rl = ConveyorHandler.reverseClassRegistry.get(conveyor.getClass());
        if (rl == null) {
            return false;
        }
        final ResourceLocation rlKey = new ResourceLocation(key);
        return key.equalsIgnoreCase(rl.toString()) || (ConveyorHandler.substituteRegistry.containsKey(rlKey) && ConveyorHandler.substituteRegistry.get(rlKey).contains(rl));
    }
    
    public static void registerMagnetSupression(final BiConsumer<Entity, IConveyorTile> function, @Nullable final BiConsumer<Entity, IConveyorTile> revert) {
        ConveyorHandler.magnetSupressionFunctions.add(function);
        if (revert != null) {
            ConveyorHandler.magnetSupressionReverse.add(revert);
        }
    }
    
    public static void applyMagnetSupression(final Entity entity, final IConveyorTile tile) {
        if (entity != null) {
            for (final BiConsumer<Entity, IConveyorTile> func : ConveyorHandler.magnetSupressionFunctions) {
                func.accept(entity, tile);
            }
        }
    }
    
    public static void revertMagnetSupression(final Entity entity, final IConveyorTile tile) {
        if (entity != null) {
            for (final BiConsumer<Entity, IConveyorTile> func : ConveyorHandler.magnetSupressionReverse) {
                func.accept(entity, tile);
            }
        }
    }
    
    static {
        ConveyorHandler.classRegistry = new LinkedHashMap<ResourceLocation, Class<? extends IConveyorBelt>>();
        ConveyorHandler.substituteRegistry = new HashMap<ResourceLocation, Set<ResourceLocation>>();
        ConveyorHandler.functionRegistry = new LinkedHashMap<ResourceLocation, Function<TileEntity, ? extends IConveyorBelt>>();
        ConveyorHandler.reverseClassRegistry = new LinkedHashMap<Class<? extends IConveyorBelt>, ResourceLocation>();
        ConveyorHandler.magnetSupressionFunctions = new HashSet<BiConsumer<Entity, IConveyorTile>>();
        ConveyorHandler.magnetSupressionReverse = new HashSet<BiConsumer<Entity, IConveyorTile>>();
        ConveyorHandler.textureConveyorColour = new ResourceLocation("immersiveengineering:blocks/conveyor_colour");
    }
    
    public interface IConveyorBelt
    {
        public static final AxisAlignedBB conveyorBounds = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.125, 1.0);
        public static final AxisAlignedBB highConveyorBounds = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.125, 1.0);
        
        default String getModelCacheKey(final TileEntity tile, final EnumFacing facing) {
            String key = ConveyorHandler.reverseClassRegistry.get(this.getClass()).toString();
            key = key + "f" + facing.ordinal();
            key = key + "d" + this.getConveyorDirection().ordinal();
            key = key + "a" + (this.isActive(tile) ? 1 : 0);
            key = key + "w0" + (this.renderWall(tile, facing, 0) ? 1 : 0);
            key = key + "w1" + (this.renderWall(tile, facing, 1) ? 1 : 0);
            key = key + "c" + this.getDyeColour();
            return key;
        }
        
        default ConveyorDirection getConveyorDirection() {
            return ConveyorDirection.HORIZONTAL;
        }
        
        boolean changeConveyorDirection();
        
        boolean setConveyorDirection(final ConveyorDirection p0);
        
        default void afterRotation(final EnumFacing oldDir, final EnumFacing newDir) {
        }
        
        boolean isActive(final TileEntity p0);
        
        boolean canBeDyed();
        
        boolean setDyeColour(final int p0);
        
        int getDyeColour();
        
        default boolean playerInteraction(final TileEntity tile, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ, final EnumFacing side) {
            return false;
        }
        
        default boolean renderWall(final TileEntity tile, final EnumFacing facing, final int wall) {
            if (this.getConveyorDirection() != ConveyorDirection.HORIZONTAL) {
                return true;
            }
            final EnumFacing side = (wall == 0) ? facing.func_176735_f() : facing.func_176746_e();
            final BlockPos pos = tile.func_174877_v().func_177972_a(side);
            TileEntity te = Utils.getExistingTileEntity(tile.func_145831_w(), pos);
            if (te instanceof IConveyorAttachable) {
                boolean b = false;
                for (final EnumFacing f : ((IConveyorAttachable)te).sigOutputDirections()) {
                    if (f == side.func_176734_d()) {
                        b = true;
                    }
                    else if (f == EnumFacing.UP) {
                        b = false;
                    }
                }
                return !b;
            }
            te = Utils.getExistingTileEntity(tile.func_145831_w(), pos.func_177982_a(0, -1, 0));
            if (te instanceof IConveyorAttachable) {
                int b2 = 0;
                for (final EnumFacing f : ((IConveyorAttachable)te).sigOutputDirections()) {
                    if (f == side.func_176734_d()) {
                        ++b2;
                    }
                    else if (f == EnumFacing.UP) {
                        ++b2;
                    }
                }
                return b2 < 2;
            }
            return true;
        }
        
        default EnumFacing[] sigTransportDirections(final TileEntity conveyorTile, final EnumFacing facing) {
            if (this.getConveyorDirection() == ConveyorDirection.UP) {
                return new EnumFacing[] { facing, EnumFacing.UP };
            }
            if (this.getConveyorDirection() == ConveyorDirection.DOWN) {
                return new EnumFacing[] { facing, EnumFacing.DOWN };
            }
            return new EnumFacing[] { facing };
        }
        
        default Vec3d getDirection(final TileEntity conveyorTile, final Entity entity, final EnumFacing facing) {
            final ConveyorDirection conveyorDirection = this.getConveyorDirection();
            final BlockPos pos = conveyorTile.func_174877_v();
            final double vBase = 1.15;
            double vX = 0.1 * vBase * facing.func_82601_c();
            double vY = entity.field_70181_x;
            double vZ = 0.1 * vBase * facing.func_82599_e();
            if (conveyorDirection == ConveyorDirection.UP) {
                vY = 0.17 * vBase;
            }
            else if (conveyorDirection == ConveyorDirection.DOWN) {
                vY = -0.07 * vBase;
            }
            if (conveyorDirection != ConveyorDirection.HORIZONTAL) {
                entity.field_70122_E = false;
            }
            if (facing == EnumFacing.WEST || facing == EnumFacing.EAST) {
                if (entity.field_70161_v > pos.func_177952_p() + 0.55) {
                    vZ = -0.1 * vBase;
                }
                else if (entity.field_70161_v < pos.func_177952_p() + 0.45) {
                    vZ = 0.1 * vBase;
                }
            }
            else if (facing == EnumFacing.NORTH || facing == EnumFacing.SOUTH) {
                if (entity.field_70165_t > pos.func_177958_n() + 0.55) {
                    vX = -0.1 * vBase;
                }
                else if (entity.field_70165_t < pos.func_177958_n() + 0.45) {
                    vX = 0.1 * vBase;
                }
            }
            return new Vec3d(vX, vY, vZ);
        }
        
        default void onEntityCollision(final TileEntity tile, final Entity entity, final EnumFacing facing) {
            if (!this.isActive(tile)) {
                return;
            }
            final BlockPos pos = tile.func_174877_v();
            final ConveyorDirection conveyorDirection = this.getConveyorDirection();
            final float heightLimit = (conveyorDirection == ConveyorDirection.HORIZONTAL) ? 0.25f : 1.0f;
            if (entity != null && !entity.field_70128_L && (!(entity instanceof EntityPlayer) || !entity.func_70093_af()) && entity.field_70163_u - pos.func_177956_o() >= 0.0 && entity.field_70163_u - pos.func_177956_o() < heightLimit) {
                final Vec3d vec = this.getDirection(tile, entity, facing);
                if (entity.field_70143_R < 3.0f) {
                    entity.field_70143_R = 0.0f;
                }
                entity.field_70159_w = vec.field_72450_a;
                entity.field_70181_x = vec.field_72448_b;
                entity.field_70179_y = vec.field_72449_c;
                final double distX = Math.abs(pos.func_177972_a(facing).func_177958_n() + 0.5 - entity.field_70165_t);
                final double distZ = Math.abs(pos.func_177972_a(facing).func_177952_p() + 0.5 - entity.field_70161_v);
                final double treshold = 0.9;
                final boolean contact = (facing.func_176740_k() == EnumFacing.Axis.Z) ? (distZ < treshold) : (distX < treshold);
                if (contact && conveyorDirection == ConveyorDirection.UP && !tile.func_145831_w().func_180495_p(pos.func_177972_a(facing).func_177984_a()).func_185913_b()) {
                    final double move = 0.4;
                    entity.func_70107_b(entity.field_70165_t + move * facing.func_82601_c(), entity.field_70163_u + 1.0 * move, entity.field_70161_v + move * facing.func_82599_e());
                }
                if (!contact) {
                    ConveyorHandler.applyMagnetSupression(entity, (IConveyorTile)tile);
                }
                else {
                    final BlockPos nextPos = tile.func_174877_v().func_177972_a(facing);
                    if (!(Utils.getExistingTileEntity(tile.func_145831_w(), nextPos) instanceof IConveyorTile)) {
                        ConveyorHandler.revertMagnetSupression(entity, (IConveyorTile)tile);
                    }
                }
                if (entity instanceof EntityItem && entity.field_70173_aa > 1) {
                    final EntityItem item = (EntityItem)entity;
                    if (!contact) {
                        item.func_174873_u();
                    }
                    else {
                        this.handleInsertion(tile, item, facing, conveyorDirection, distX, distZ);
                    }
                }
            }
        }
        
        default void onItemDeployed(final TileEntity tile, final EntityItem entity, final EnumFacing facing) {
        }
        
        default void handleInsertion(final TileEntity tile, final EntityItem entity, final EnumFacing facing, final ConveyorDirection conDir, final double distX, final double distZ) {
            final BlockPos invPos = tile.func_174877_v().func_177972_a(facing).func_177982_a(0, (conDir == ConveyorDirection.UP) ? 1 : ((conDir == ConveyorDirection.DOWN) ? -1 : 0), 0);
            final World world = tile.func_145831_w();
            final TileEntity inventoryTile = Utils.getExistingTileEntity(world, invPos);
            final boolean contact = (facing.func_176740_k() == EnumFacing.Axis.Z) ? (distZ < 0.7) : (distX < 0.7);
            if (!tile.func_145831_w().field_72995_K && contact && inventoryTile != null && !(inventoryTile instanceof IConveyorTile)) {
                final ItemStack stack = entity.func_92059_d();
                if (!stack.func_190926_b()) {
                    final ItemStack ret = ApiUtils.insertStackIntoInventory(inventoryTile, stack, facing.func_176734_d());
                    if (ret.func_190926_b()) {
                        entity.func_70106_y();
                    }
                    else if (ret.func_190916_E() < stack.func_190916_E()) {
                        entity.func_92058_a(ret);
                    }
                }
            }
        }
        
        default boolean isTicking(final TileEntity tile) {
            return false;
        }
        
        default void onUpdate(final TileEntity tile, final EnumFacing facing) {
        }
        
        default List<AxisAlignedBB> getSelectionBoxes(final TileEntity tile, final EnumFacing facing) {
            return (this.getConveyorDirection() == ConveyorDirection.HORIZONTAL) ? Lists.newArrayList((Object[])new AxisAlignedBB[] { IConveyorBelt.conveyorBounds }) : Lists.newArrayList((Object[])new AxisAlignedBB[] { IConveyorBelt.highConveyorBounds });
        }
        
        default List<AxisAlignedBB> getColisionBoxes(final TileEntity tile, final EnumFacing facing) {
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { IConveyorBelt.conveyorBounds });
        }
        
        NBTTagCompound writeConveyorNBT();
        
        void readConveyorNBT(final NBTTagCompound p0);
        
        @SideOnly(Side.CLIENT)
        default Matrix4f modifyBaseRotationMatrix(final Matrix4f matrix, @Nullable final TileEntity tile, final EnumFacing facing) {
            return matrix;
        }
        
        @SideOnly(Side.CLIENT)
        ResourceLocation getActiveTexture();
        
        @SideOnly(Side.CLIENT)
        ResourceLocation getInactiveTexture();
        
        @SideOnly(Side.CLIENT)
        default ResourceLocation getColouredStripesTexture() {
            return ConveyorHandler.textureConveyorColour;
        }
        
        @SideOnly(Side.CLIENT)
        default List<BakedQuad> modifyQuads(final List<BakedQuad> baseModel, @Nullable final TileEntity tile, final EnumFacing facing) {
            return baseModel;
        }
    }
    
    public enum ConveyorDirection
    {
        HORIZONTAL, 
        UP, 
        DOWN;
    }
    
    public interface IConveyorTile extends IConveyorAttachable
    {
        IConveyorBelt getConveyorSubtype();
        
        void setConveyorSubtype(final IConveyorBelt p0);
        
        default EnumFacing[] sigOutputDirections() {
            final IConveyorBelt subtype = this.getConveyorSubtype();
            if (subtype != null) {
                return subtype.sigTransportDirections((TileEntity)this, this.getFacing());
            }
            return new EnumFacing[0];
        }
    }
    
    public interface IConveyorAttachable
    {
        EnumFacing getFacing();
        
        EnumFacing[] sigOutputDirections();
    }
}
