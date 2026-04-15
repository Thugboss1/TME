// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.world.World;

public interface IWailaDataAccessor
{
    @Nonnull
    World getWorld();
    
    @Nonnull
    EntityPlayer getPlayer();
    
    @Nonnull
    Block getBlock();
    
    int getMetadata();
    
    @Nonnull
    IBlockState getBlockState();
    
    @Nullable
    TileEntity getTileEntity();
    
    @Nonnull
    RayTraceResult getMOP();
    
    @Nonnull
    BlockPos getPosition();
    
    @Nullable
    Vec3d getRenderingPosition();
    
    @Nonnull
    NBTTagCompound getNBTData();
    
    int getNBTInteger(final NBTTagCompound p0, final String p1);
    
    double getPartialFrame();
    
    @Nonnull
    EnumFacing getSide();
    
    @Nonnull
    ItemStack getStack();
}
