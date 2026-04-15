// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.MigrationHelper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.tileentity.TileEntity;

public abstract class TileUtil
{
    public static void registerTile(final Class<? extends TileEntity> tileClass, final String key) {
        GameRegistry.registerTileEntity((Class)tileClass, new ResourceLocation("forestry", key));
        MigrationHelper.addTileName(key);
    }
    
    public static boolean isUsableByPlayer(final EntityPlayer player, final TileEntity tile) {
        final BlockPos pos = tile.func_174877_v();
        final World world = tile.func_145831_w();
        return !tile.func_145837_r() && getTile((IBlockAccess)world, pos) == tile && player.func_70092_e(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5) <= 64.0;
    }
    
    @Nullable
    public static TileEntity getTile(final IBlockAccess world, final BlockPos pos) {
        if (world instanceof ChunkCache) {
            final ChunkCache chunkCache = (ChunkCache)world;
            return chunkCache.func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK);
        }
        return world.func_175625_s(pos);
    }
    
    @Nullable
    public static <T> T getTile(final IBlockAccess world, final BlockPos pos, final Class<T> tileClass) {
        final TileEntity tileEntity = getTile(world, pos);
        if (tileClass.isInstance(tileEntity)) {
            return tileClass.cast(tileEntity);
        }
        return null;
    }
    
    @Nullable
    public static <T, R> R getResultFromTile(final IBlockAccess world, final BlockPos pos, final Class<T> tileClass, final ITileGetResult<T, R> tileGetResult) {
        final T tile = getTile(world, pos, tileClass);
        if (tile != null) {
            return tileGetResult.getResult(tile);
        }
        return null;
    }
    
    public static <T> void actOnTile(final IBlockAccess world, final BlockPos pos, final Class<T> tileClass, final ITileAction<T> tileAction) {
        final T tile = getTile(world, pos, tileClass);
        if (tile != null) {
            tileAction.actOnTile(tile);
        }
    }
    
    @Nullable
    public static IItemHandler getInventoryFromTile(@Nullable final TileEntity tile, @Nullable final EnumFacing side) {
        if (tile == null) {
            return null;
        }
        if (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
            return (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
        }
        if (tile instanceof ISidedInventory) {
            return (IItemHandler)new SidedInvWrapper((ISidedInventory)tile, side);
        }
        if (tile instanceof IInventory) {
            return (IItemHandler)new InvWrapper((IInventory)tile);
        }
        return null;
    }
    
    @Nullable
    public static <T> T getInterface(final World world, final BlockPos pos, final Capability<T> capability, @Nullable final EnumFacing facing) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity == null || !tileEntity.hasCapability((Capability)capability, facing)) {
            return null;
        }
        return (T)tileEntity.getCapability((Capability)capability, facing);
    }
    
    public interface ITileAction<T>
    {
        void actOnTile(final T p0);
    }
    
    public interface ITileGetResult<T, R>
    {
        @Nullable
        R getResult(final T p0);
    }
}
