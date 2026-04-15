// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import jeresources.entry.WorldGenEntry;
import jeresources.api.restrictions.Restriction;
import jeresources.api.drop.LootDrop;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.IPlantable;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import java.util.concurrent.ExecutionException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import com.google.common.cache.Cache;

public class MapKeys
{
    private static final Cache<IBlockState, String> keyCache;
    
    @Nullable
    public static String getKey(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final Block block = state.func_177230_c();
        if (!block.hasTileEntity(state)) {
            try {
                return (String)MapKeys.keyCache.get((Object)state, () -> getKeyUncached(block, state, target, world, pos, player));
            }
            catch (final ExecutionException e) {
                LogHelper.error("Cache error", e);
            }
        }
        return getKeyUncached(block, state, target, world, pos, player);
    }
    
    @Nullable
    private static String getKeyUncached(final Block block, final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final int meta = block.func_176201_c(state);
        ItemStack pickBlock = null;
        try {
            pickBlock = block.getPickBlock(state, target, world, pos, player);
        }
        catch (final Exception ex) {}
        if (pickBlock == null || pickBlock.func_77973_b() == null) {
            return block.getRegistryName().toString() + ':' + meta;
        }
        return getKey(pickBlock);
    }
    
    @Nullable
    public static String getKey(final ItemStack drop) {
        if (drop == null) {
            return null;
        }
        final Item item = drop.func_77973_b();
        if (item == null) {
            return null;
        }
        final String registryName = item.getRegistryName().toString();
        final StringBuilder key = new StringBuilder(registryName);
        key.append(":").append(drop.func_77960_j());
        if (drop.func_77978_p() != null) {
            key.append(":").append(drop.func_77978_p());
        }
        return key.toString();
    }
    
    public static String getKey(final IPlantable plant) {
        return plant.getPlant((IBlockAccess)null, (BlockPos)null).func_177230_c().func_149739_a();
    }
    
    public static String getKey(final LootDrop dropItem) {
        return getKey(dropItem.item);
    }
    
    public static String getKey(final ItemStack drop, final Restriction restriction) {
        return getKey(drop) + ":" + restriction.toString();
    }
    
    public static String getKey(final WorldGenEntry entry) {
        return getKey(entry.getBlock(), entry.getRestriction());
    }
    
    static {
        keyCache = CacheBuilder.newBuilder().expireAfterAccess(30L, TimeUnit.SECONDS).build();
    }
}
