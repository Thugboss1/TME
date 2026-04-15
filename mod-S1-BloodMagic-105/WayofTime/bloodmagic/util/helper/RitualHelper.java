// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import org.apache.commons.lang3.tuple.Pair;
import WayofTime.bloodmagic.tile.TileMasterRitualStone;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import java.util.List;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.ritual.RitualComponent;
import com.google.common.collect.Lists;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.ritual.Ritual;
import net.minecraftforge.common.capabilities.CapabilityInject;
import WayofTime.bloodmagic.ritual.IRitualStone;
import net.minecraftforge.common.capabilities.Capability;

public class RitualHelper
{
    @CapabilityInject(IRitualStone.Tile.class)
    static Capability<IRitualStone.Tile> RUNE_CAPABILITY;
    
    public static boolean canCrystalActivate(final Ritual ritual, final int crystalLevel) {
        return ritual.getCrystalLevel() <= crystalLevel && BloodMagic.RITUAL_MANAGER.enabled(BloodMagic.RITUAL_MANAGER.getId(ritual), false);
    }
    
    public static String getValidRitual(final World world, final BlockPos pos) {
        for (final Ritual ritual : BloodMagic.RITUAL_MANAGER.getRituals()) {
            for (final EnumFacing direction : EnumFacing.field_176754_o) {
                if (checkValidRitual(world, pos, ritual, direction)) {
                    return BloodMagic.RITUAL_MANAGER.getId(ritual);
                }
            }
        }
        return "";
    }
    
    public static EnumFacing getDirectionOfRitual(final World world, final BlockPos pos, final Ritual ritual) {
        for (final EnumFacing direction : EnumFacing.field_176754_o) {
            if (checkValidRitual(world, pos, ritual, direction)) {
                return direction;
            }
        }
        return null;
    }
    
    public static boolean checkValidRitual(final World world, final BlockPos pos, final Ritual ritual, final EnumFacing direction) {
        if (ritual == null) {
            return false;
        }
        final List<RitualComponent> components = Lists.newArrayList();
        ritual.gatherComponents(components::add);
        for (final RitualComponent component : components) {
            final BlockPos newPos = pos.func_177971_a((Vec3i)component.getOffset(direction));
            if (!isRuneType(world, newPos, component.getRuneType())) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isRuneType(final World world, final BlockPos pos, final EnumRuneType type) {
        if (world == null) {
            return false;
        }
        final Block block = world.func_180495_p(pos).func_177230_c();
        final TileEntity tile = world.func_175625_s(pos);
        if (block instanceof IRitualStone) {
            return ((IRitualStone)block).isRuneType(world, pos, type);
        }
        if (tile instanceof IRitualStone.Tile) {
            return ((IRitualStone.Tile)tile).isRuneType(type);
        }
        return tile != null && tile.hasCapability((Capability)RitualHelper.RUNE_CAPABILITY, (EnumFacing)null) && ((IRitualStone.Tile)tile.getCapability((Capability)RitualHelper.RUNE_CAPABILITY, (EnumFacing)null)).isRuneType(type);
    }
    
    public static boolean isRune(final World world, final BlockPos pos) {
        if (world == null) {
            return false;
        }
        final Block block = world.func_180495_p(pos).func_177230_c();
        final TileEntity tile = world.func_175625_s(pos);
        return block instanceof IRitualStone || tile instanceof IRitualStone.Tile || (tile != null && tile.hasCapability((Capability)RitualHelper.RUNE_CAPABILITY, (EnumFacing)null));
    }
    
    public static void setRuneType(final World world, final BlockPos pos, final EnumRuneType type) {
        if (world == null) {
            return;
        }
        final IBlockState state = world.func_180495_p(pos);
        final TileEntity tile = world.func_175625_s(pos);
        if (state.func_177230_c() instanceof IRitualStone) {
            ((IRitualStone)state.func_177230_c()).setRuneType(world, pos, type);
        }
        else if (tile instanceof IRitualStone.Tile) {
            ((IRitualStone.Tile)tile).setRuneType(type);
        }
        else if (tile != null && tile.hasCapability((Capability)RitualHelper.RUNE_CAPABILITY, (EnumFacing)null)) {
            ((IRitualStone.Tile)tile.getCapability((Capability)RitualHelper.RUNE_CAPABILITY, (EnumFacing)null)).setRuneType(type);
            world.func_184138_a(pos, state, state, 3);
        }
    }
    
    public static boolean createRitual(final World world, final BlockPos pos, final EnumFacing direction, final Ritual ritual, final boolean safe) {
        final List<RitualComponent> components = Lists.newArrayList();
        ritual.gatherComponents(components::add);
        if (abortConstruction(world, pos, direction, safe, components)) {
            return false;
        }
        final IBlockState mrs = RegistrarBloodMagicBlocks.RITUAL_CONTROLLER.func_176223_P();
        world.func_175656_a(pos, mrs);
        setRitualStones(direction, world, pos, components);
        return true;
    }
    
    public static boolean abortConstruction(final World world, final BlockPos pos, final EnumFacing direction, final boolean safe, final List<RitualComponent> components) {
        for (final RitualComponent component : components) {
            final BlockPos offset = component.getOffset(direction);
            final BlockPos newPos = pos.func_177971_a((Vec3i)offset);
            if (world.func_189509_E(newPos) || (safe && !world.func_175623_d(newPos))) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean repairRitualFromRuins(final TileMasterRitualStone tile, final boolean safe) {
        Ritual ritual = tile.getCurrentRitual();
        EnumFacing direction;
        if (ritual == null) {
            final Pair<Ritual, EnumFacing> pair = getRitualFromRuins(tile);
            ritual = (Ritual)pair.getKey();
            direction = (EnumFacing)pair.getValue();
        }
        else {
            direction = tile.getDirection();
        }
        final World world = tile.func_145831_w();
        final BlockPos pos = tile.func_174877_v();
        final List<RitualComponent> components = Lists.newArrayList();
        ritual.gatherComponents(components::add);
        if (abortConstruction(world, pos, direction, safe, components)) {
            return false;
        }
        setRitualStones(direction, world, pos, components);
        return true;
    }
    
    public static void setRitualStones(final EnumFacing direction, final World world, final BlockPos pos, final List<RitualComponent> gatheredComponents) {
        for (final RitualComponent component : gatheredComponents) {
            final BlockPos offset = component.getOffset(direction);
            final BlockPos newPos = pos.func_177971_a((Vec3i)offset);
            final int meta = component.getRuneType().ordinal();
            final IBlockState newState = RegistrarBloodMagicBlocks.RITUAL_STONE.func_176203_a(meta);
            world.func_175656_a(newPos, newState);
        }
    }
    
    public static Pair<Ritual, EnumFacing> getRitualFromRuins(final TileMasterRitualStone tile) {
        final BlockPos pos = tile.func_174877_v();
        final World world = tile.func_145831_w();
        Ritual possibleRitual = tile.getCurrentRitual();
        EnumFacing possibleDirection = tile.getDirection();
        int highestCount = 0;
        if (possibleRitual == null || possibleDirection == null) {
            for (final Ritual ritual : BloodMagic.RITUAL_MANAGER.getRituals()) {
                for (final EnumFacing direction : EnumFacing.field_176754_o) {
                    final List<RitualComponent> components = Lists.newArrayList();
                    ritual.gatherComponents(components::add);
                    int currentCount = 0;
                    for (final RitualComponent component : components) {
                        final BlockPos newPos = pos.func_177971_a((Vec3i)component.getOffset(direction));
                        if (isRuneType(world, newPos, component.getRuneType())) {
                            ++currentCount;
                        }
                    }
                    if (currentCount > highestCount) {
                        highestCount = currentCount;
                        possibleRitual = ritual;
                        possibleDirection = direction;
                    }
                }
            }
        }
        return (Pair<Ritual, EnumFacing>)Pair.of((Object)possibleRitual, (Object)possibleDirection);
    }
    
    static {
        RitualHelper.RUNE_CAPABILITY = null;
    }
}
