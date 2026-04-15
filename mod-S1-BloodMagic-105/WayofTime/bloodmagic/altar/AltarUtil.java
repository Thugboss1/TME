// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.altar;

import javax.annotation.Nullable;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.world.IBlockAccess;
import WayofTime.bloodmagic.block.BlockBloodRune;
import javax.annotation.Nonnull;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.tile.TileAltar;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class AltarUtil
{
    @Nonnull
    public static AltarTier getTier(final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileAltar)) {
            return AltarTier.ONE;
        }
        AltarTier lastCheck = AltarTier.ONE;
        for (final AltarTier tier : AltarTier.values()) {
            for (final AltarComponent component : tier.getAltarComponents()) {
                final BlockPos componentPos = pos.func_177971_a((Vec3i)component.getOffset());
                final IBlockState worldState = world.func_180495_p(componentPos);
                if (worldState.func_177230_c() instanceof IAltarComponent && ((IAltarComponent)worldState.func_177230_c()).getType(world, worldState, componentPos) == component.getComponent()) {
                    continue;
                }
                if (component.getComponent() == ComponentType.NOTAIR && worldState.func_185904_a() != Material.field_151579_a && !worldState.func_185904_a().func_76224_d()) {
                    continue;
                }
                final List<IBlockState> validStates = BloodMagicAPI.INSTANCE.getComponentStates(component.getComponent());
                if (!validStates.contains(worldState)) {
                    return lastCheck;
                }
            }
            lastCheck = tier;
        }
        return lastCheck;
    }
    
    @Nonnull
    public static AltarUpgrade getUpgrades(final World world, final BlockPos pos, final AltarTier currentTier) {
        final AltarUpgrade upgrades = new AltarUpgrade();
        for (final AltarComponent component : currentTier.getAltarComponents()) {
            if (component.isUpgradeSlot()) {
                if (component.getComponent() != ComponentType.BLOODRUNE) {
                    continue;
                }
                final BlockPos componentPos = pos.func_177971_a((Vec3i)component.getOffset());
                final IBlockState state = world.func_180495_p(componentPos);
                if (!(state.func_177230_c() instanceof BlockBloodRune)) {
                    continue;
                }
                upgrades.upgrade(((BlockBloodRune)state.func_177230_c()).getBloodRune((IBlockAccess)world, componentPos, state));
            }
        }
        return upgrades;
    }
    
    @Nullable
    public static Pair<BlockPos, ComponentType> getFirstMissingComponent(final World world, final BlockPos pos, final int altarTier) {
        if (altarTier >= AltarTier.MAXTIERS) {
            return null;
        }
        for (final AltarTier tier : AltarTier.values()) {
            for (final AltarComponent component : tier.getAltarComponents()) {
                final BlockPos componentPos = pos.func_177971_a((Vec3i)component.getOffset());
                final IBlockState worldState = world.func_180495_p(componentPos);
                if (component.getComponent() == ComponentType.NOTAIR && worldState.func_185904_a() != Material.field_151579_a && !worldState.func_185904_a().func_76224_d()) {
                    continue;
                }
                final List<IBlockState> validStates = BloodMagicAPI.INSTANCE.getComponentStates(component.getComponent());
                if (!validStates.contains(worldState)) {
                    return (Pair<BlockPos, ComponentType>)Pair.of((Object)componentPos, (Object)component.getComponent());
                }
            }
        }
        return null;
    }
}
