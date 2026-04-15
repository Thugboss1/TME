// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import forestry.api.multiblock.IMultiblockController;
import forestry.api.multiblock.IMultiblockLogic;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import java.util.List;
import forestry.api.multiblock.IMultiblockComponent;
import net.minecraft.world.World;

public class MultiblockUtil
{
    public static List<IMultiblockComponent> getNeighboringParts(final World world, final IMultiblockComponent part) {
        final BlockPos partCoord = part.getCoordinates();
        final List<BlockPos> neighbors = new ArrayList<BlockPos>(EnumFacing.values().length);
        for (final EnumFacing facing : EnumFacing.values()) {
            BlockPos neighborCoord = new BlockPos((Vec3i)partCoord);
            neighborCoord = neighborCoord.func_177972_a(facing);
            neighbors.add(neighborCoord);
        }
        final List<IMultiblockComponent> neighborParts = new ArrayList<IMultiblockComponent>();
        final IChunkProvider chunkProvider = world.func_72863_F();
        for (final BlockPos neighbor : neighbors) {
            if (chunkProvider.func_186026_b(neighbor.func_177958_n() >> 4, neighbor.func_177952_p() >> 4) == null) {
                continue;
            }
            TileUtil.actOnTile((IBlockAccess)world, neighbor, IMultiblockComponent.class, neighborParts::add);
        }
        return neighborParts;
    }
    
    @Nullable
    public static <C extends IMultiblockComponent> C getComponent(final IBlockAccess world, final BlockPos pos, final Class<C> componentClass) {
        return TileUtil.getTile(world, pos, componentClass);
    }
    
    @Nullable
    public static <C extends IMultiblockComponent, L extends IMultiblockLogic> L getLogic(final IBlockAccess world, final BlockPos pos, final Class<C> componentClass) {
        final C component = getComponent(world, pos, componentClass);
        if (component == null) {
            return null;
        }
        return (L)component.getMultiblockLogic();
    }
    
    @Nullable
    public static <C extends IMultiblockComponent, L extends IMultiblockLogic, M extends IMultiblockController> M getController(final IBlockAccess world, final BlockPos pos, final Class<C> componentClass) {
        final L logic = getLogic(world, pos, componentClass);
        if (logic == null || !logic.isConnected()) {
            return null;
        }
        return (M)logic.getController();
    }
}
