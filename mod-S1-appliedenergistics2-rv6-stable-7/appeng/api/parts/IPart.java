// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nonnull;
import java.util.Random;
import net.minecraft.world.World;
import appeng.api.util.AECableType;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.AEPartLocation;
import net.minecraft.entity.Entity;
import appeng.api.networking.IGridNode;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;

public interface IPart extends IBoxProvider, ICustomCableConnection
{
    ItemStack getItemStack(final PartItemStack p0);
    
    @SideOnly(Side.CLIENT)
    default void renderDynamic(final double x, final double y, final double z, final float partialTicks, final int destroyStage) {
    }
    
    boolean requireDynamicRender();
    
    boolean isSolid();
    
    boolean canConnectRedstone();
    
    void writeToNBT(final NBTTagCompound p0);
    
    void readFromNBT(final NBTTagCompound p0);
    
    int getLightLevel();
    
    boolean isLadder(final EntityLivingBase p0);
    
    void onNeighborChanged(final IBlockAccess p0, final BlockPos p1, final BlockPos p2);
    
    int isProvidingStrongPower();
    
    int isProvidingWeakPower();
    
    void writeToStream(final ByteBuf p0) throws IOException;
    
    boolean readFromStream(final ByteBuf p0) throws IOException;
    
    IGridNode getGridNode();
    
    void onEntityCollision(final Entity p0);
    
    void removeFromWorld();
    
    void addToWorld();
    
    IGridNode getExternalFacingNode();
    
    void setPartHostInfo(final AEPartLocation p0, final IPartHost p1, final TileEntity p2);
    
    boolean onActivate(final EntityPlayer p0, final EnumHand p1, final Vec3d p2);
    
    boolean onShiftActivate(final EntityPlayer p0, final EnumHand p1, final Vec3d p2);
    
    default boolean onClicked(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        return false;
    }
    
    default boolean onShiftClicked(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        return false;
    }
    
    void getDrops(final List<ItemStack> p0, final boolean p1);
    
    float getCableConnectionLength(final AECableType p0);
    
    void randomDisplayTick(final World p0, final BlockPos p1, final Random p2);
    
    void onPlacement(final EntityPlayer p0, final EnumHand p1, final ItemStack p2, final AEPartLocation p3);
    
    boolean canBePlacedOn(final BusSupport p0);
    
    @Nonnull
    default IPartModel getStaticModels() {
        return new IPartModel() {};
    }
    
    default boolean hasCapability(final Capability<?> capabilityClass) {
        return false;
    }
    
    default <T> T getCapability(final Capability<T> capabilityClass) {
        return null;
    }
    
    default Long getRenderFlag() {
        return null;
    }
}
