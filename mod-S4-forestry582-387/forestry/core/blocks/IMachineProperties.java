// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.util.IStringSerializable;
import forestry.core.tiles.TileForestry;

public interface IMachineProperties<T extends TileForestry> extends IStringSerializable
{
    Class<T> getTeClass();
    
    void registerTileEntity();
    
    @SideOnly(Side.CLIENT)
    void registerModel(final Item p0, final IModelManager p1);
    
    TileEntity createTileEntity();
    
    void setBlock(final Block p0);
    
    @Nullable
    Block getBlock();
    
    boolean isFullCube(final IBlockState p0);
    
    AxisAlignedBB getBoundingBox(final IBlockAccess p0, final BlockPos p1, final IBlockState p2);
    
    @Nullable
    RayTraceResult collisionRayTrace(final World p0, final BlockPos p1, final IBlockState p2, final Vec3d p3, final Vec3d p4);
}
