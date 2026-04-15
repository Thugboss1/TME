// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.api.block.property.IWardOpeningWeakPower;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.tile.CapabilityWardedTile;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedTile;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IWardOpeningBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.UUID;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.ITickable;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;

public final class WardHelper
{
    private static final long VERSION_MASK = 61440L;
    
    private WardHelper() {
    }
    
    public static boolean doesEntityHaveSpecialPermission(final EntityLivingBase entity) {
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (TAConfig.opWardOverride.getValue() && FMLCommonHandler.instance().getSide() == Side.SERVER) {
                if (FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_152603_m().func_152683_b((Object)player.func_146103_bH()) != null) {
                    return true;
                }
            }
            else if (TAConfig.singlePlayerWardOverride.getValue() && FMLCommonHandler.instance().getSide() == Side.CLIENT && FMLClientHandler.instance().getClient().func_71356_B()) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isTileWardAllowed(@Nullable final TileEntity tile) {
        if (TAConfig.tileWardMode.getValue() != TAConfig.TileWardMode.ALL) {
            if (TAConfig.tileWardMode.getValue() == TAConfig.TileWardMode.NOTICK && tile instanceof ITickable) {
                return false;
            }
            if (TAConfig.tileWardMode.getValue() == TAConfig.TileWardMode.NONE && tile != null) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isOpenedByWardOpeningBlock(final World world, final BlockPos pos, @Nullable final UUID wardOwner) {
        boolean shouldOpen = false;
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final BlockPos p = pos.func_177972_a(facing);
            IBlockState pState = world.func_180495_p(p);
            pState = pState.func_185899_b((IBlockAccess)world, p);
            if (pState.func_177227_a().contains(IWardOpeningBlock.WARD_OPENING) && (boolean)pState.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING)) {
                boolean invalid = false;
                if (wardOwner != null) {
                    final TileEntity tile = world.func_175625_s(p);
                    if (tile != null) {
                        final IWardedTile warded = (IWardedTile)tile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
                        if (warded != null && !warded.getOwner().equals(wardOwner)) {
                            invalid = true;
                        }
                    }
                }
                if (!invalid) {
                    shouldOpen = true;
                    break;
                }
            }
            for (final EnumFacing f : EnumFacing.field_82609_l) {
                if (f != facing) {
                    final BlockPos pNew = p.func_177972_a(f);
                    pState = world.func_180495_p(pNew);
                    pState = pState.func_185899_b((IBlockAccess)world, pNew);
                    if (pState.func_177227_a().contains(IWardOpeningBlock.WARD_OPENING) && (boolean)pState.func_177229_b((IProperty)IWardOpeningBlock.WARD_OPENING) && pState.func_177227_a().contains(IWardOpeningWeakPower.WEAK_POWER) && (boolean)pState.func_177229_b((IProperty)IWardOpeningWeakPower.WEAK_POWER)) {
                        boolean invalid2 = false;
                        if (wardOwner != null) {
                            final TileEntity tile2 = world.func_175625_s(pNew);
                            if (tile2 != null) {
                                final IWardedTile warded2 = (IWardedTile)tile2.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
                                if (warded2 != null && !warded2.getOwner().equals(wardOwner)) {
                                    invalid2 = true;
                                }
                            }
                        }
                        if (!invalid2) {
                            shouldOpen = true;
                            break;
                        }
                    }
                }
            }
            if (shouldOpen) {
                break;
            }
        }
        return shouldOpen;
    }
    
    public static UUID generateSafeUUID() {
        return generateSafeUUID(ThreadLocalRandom.current());
    }
    
    public static UUID generateSafeUUID(final Random rand) {
        final long most = rand.nextLong();
        final long least = rand.nextLong();
        return new UUID(most & 0xFFFFFFFFFFFF0FFFL, least);
    }
}
