// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import net.minecraftforge.common.capabilities.Capability;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.network.PacketTileInfo;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.network.PacketBase;
import cofh.thermaldynamics.block.BlockDuct;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import cofh.thermaldynamics.multiblock.MultiBlockFormer;
import javax.annotation.OverridingMethodsMustInvokeSuper;
import cofh.thermaldynamics.duct.ConnectionType;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.multiblock.ISingleTick;
import cofh.thermaldynamics.multiblock.IGridTile;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;

public abstract class DuctUnit<T extends DuctUnit<T, G, C>, G extends MultiBlockGrid<T>, C> implements IGridTile<T, G>, ISingleTick
{
    public final TileGrid parent;
    public final C[] tileCache;
    public final T[] ductCache;
    final Duct duct;
    @Nullable
    protected G grid;
    protected byte nodeMask;
    protected byte inputMask;
    private boolean isValidForForming;
    
    public DuctUnit(final TileGrid parent, final Duct duct) {
        this.tileCache = this.createTileCache();
        this.ductCache = this.createDuctCache();
        this.isValidForForming = true;
        this.parent = parent;
        this.duct = duct;
    }
    
    public static String getSideArrayNonNull(final Object[] array) {
        final StringBuilder builder = new StringBuilder("[");
        for (int i = 0; i < 6; ++i) {
            if (array[i] != null) {
                builder.append(EnumFacing.field_82609_l[i].toString().substring(0, 1));
            }
        }
        builder.append("]");
        return builder.toString();
    }
    
    protected abstract C[] createTileCache();
    
    protected abstract T[] createDuctCache();
    
    @Override
    public String toString() {
        return "Duct{" + this.getClass().getSimpleName() + "," + getSideArrayNonNull(this.tileCache) + ",d=" + getSideArrayNonNull(this.ductCache) + "}";
    }
    
    @Nonnull
    public abstract DuctToken<T, G, C> getToken();
    
    @Nullable
    @Override
    public G getGrid() {
        return this.grid;
    }
    
    @Override
    public void setGrid(@Nullable final G newGrid) {
        this.grid = newGrid;
    }
    
    @Override
    public abstract G createGrid();
    
    @Override
    public void setInvalidForForming() {
        this.isValidForForming = false;
    }
    
    @Override
    public void setValidForForming() {
        this.isValidForForming = true;
    }
    
    @Override
    public boolean isValidForForming() {
        return this.isValidForForming;
    }
    
    @Override
    public T getConnectedSide(final int side) {
        return this.ductCache[side];
    }
    
    public void handleTileSideUpdate(@Nullable final TileEntity tile, @Nullable final IDuctHolder holder, final byte side, @Nonnull final ConnectionType type) {
        this.handleTileSideUpdate(tile, holder, side, type, (byte)(side ^ 0x1));
    }
    
    protected void handleTileSideUpdate(@Nullable final TileEntity tile, @Nullable final IDuctHolder holder, final byte side, @Nonnull final ConnectionType type, final byte oppositeSide) {
        this.nodeMask &= (byte)~(1 << side);
        this.inputMask &= (byte)~(1 << side);
        this.setSideToNone(side);
        if (tile == null || !type.allowTransfer) {
            if (this.isInputTile(tile, side)) {
                this.inputMask |= (byte)(1 << side);
                this.nodeMask |= (byte)(1 << side);
            }
            return;
        }
        if (holder != null && !holder.isSideBlocked(oppositeSide)) {
            final DuctUnit<T, G, C> adjDuct = holder.getDuct((DuctToken<DuctUnit<T, G, C>, MultiBlockGrid, Object>)this.getToken());
            if (adjDuct != null && this.canConnectToOtherDuct(adjDuct, side, oppositeSide) && adjDuct.canConnectToOtherDuct(this, oppositeSide, side)) {
                this.ductCache[side] = adjDuct.cast();
                return;
            }
        }
        this.loadSignificantCache(tile, side);
    }
    
    public abstract boolean canConnectToOtherDuct(final DuctUnit<T, G, C> p0, final byte p1, final byte p2);
    
    protected void setSideToNone(final byte side) {
        this.ductCache[side] = null;
        this.clearCache(side);
    }
    
    public boolean loadSignificantCache(final TileEntity tile, final byte side) {
        if (tile == null) {
            this.tileCache[side] = null;
            return false;
        }
        final C c = this.cacheTile(tile, side);
        if (c != null) {
            this.tileCache[side] = c;
            if (this.isNode(c)) {
                this.nodeMask |= (byte)(1 << side);
            }
            return true;
        }
        if (this.isInputTile(tile, side)) {
            this.inputMask |= (byte)(1 << side);
            this.nodeMask |= (byte)(1 << side);
        }
        this.tileCache[side] = null;
        return false;
    }
    
    public boolean isInputTile(@Nullable final TileEntity tile, final byte side) {
        return false;
    }
    
    public boolean isInput(final int side) {
        return (this.inputMask & 1 << side) != 0x0;
    }
    
    @Nullable
    public abstract C cacheTile(@Nonnull final TileEntity p0, final byte p1);
    
    public boolean isNode(final C cache) {
        return true;
    }
    
    public void clearCache(final byte side) {
        this.tileCache[side] = null;
    }
    
    @OverridingMethodsMustInvokeSuper
    public void onChunkUnload() {
        if (this.grid != null) {
            this.grid.removeBlock(this.cast());
        }
    }
    
    @OverridingMethodsMustInvokeSuper
    public void invalidate() {
        if (this.grid != null) {
            this.grid.removeBlock(this.cast());
        }
    }
    
    public void updateSide(final TileEntity tile, final IDuctHolder holder, final byte side) {
        final int nodeState = this.nodeMask;
        this.handleTileSideUpdate(tile, holder, side, this.parent.getConnectionType(side));
        if (this.grid != null && this.nodeMask != nodeState) {
            if (this.nodeMask == 0 || nodeState == 0) {
                this.grid.addBlock(this.cast());
            }
            else {
                this.grid.onMinorGridChange();
            }
        }
    }
    
    public void updateAllSides(final TileEntity[] tiles, final IDuctHolder[] holders) {
        final int nodeState = this.nodeMask;
        this.nodeMask = 0;
        for (byte side = 0; side < 6; ++side) {
            this.handleTileSideUpdate(tiles[side], holders[side], side, this.parent.getConnectionType(side));
        }
        if (this.grid != null && this.nodeMask != nodeState) {
            if (this.nodeMask == 0 || nodeState == 0) {
                this.grid.addBlock(this.cast());
            }
            else {
                this.grid.onMinorGridChange();
            }
        }
    }
    
    public final T cast() {
        return (T)this;
    }
    
    public void formGrid() {
        if (this.grid == null) {
            final MultiBlockFormer<T, G, C> multiBlockFormer = new MultiBlockFormer<T, G, C>();
            multiBlockFormer.formGrid(this.cast());
        }
    }
    
    @Override
    public World world() {
        return this.parent.func_145831_w();
    }
    
    @Override
    public BlockPos pos() {
        return this.parent.func_174877_v();
    }
    
    @Override
    public boolean isNode() {
        return this.nodeMask != 0;
    }
    
    @Override
    public boolean isSideConnected(final byte side) {
        return this.ductCache[side] != null;
    }
    
    @Override
    public void onNeighborBlockChange() {
        this.parent.onNeighborBlockChange();
    }
    
    @OverridingMethodsMustInvokeSuper
    @Override
    public boolean tickPass(final int pass) {
        return !this.parent.checkForChunkUnload();
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        return nbt;
    }
    
    @Nullable
    public NBTTagCompound saveToNBT() {
        NBTTagCompound nbt = new NBTTagCompound();
        nbt = this.writeToNBT(nbt);
        return nbt;
    }
    
    public byte tickInternalSideCounter(final int start) {
        for (byte a = (byte)start; a < 6; ++a) {
            if (this.tileCache[a] != null) {
                return a;
            }
        }
        for (byte a = 0; a < start; ++a) {
            if (this.tileCache[a] != null) {
                return a;
            }
        }
        return 0;
    }
    
    public void onConnectionRejected(final int i) {
        this.ductCache[i] = null;
        this.parent.callBlockUpdate();
    }
    
    @Override
    public boolean existsYet() {
        final World world = this.parent.func_145831_w();
        return world != null && world.func_175667_e(this.parent.func_174877_v()) && world.func_175625_s(this.parent.func_174877_v()) == this.parent;
    }
    
    @Override
    public boolean isOutdated() {
        return this.parent.func_145837_r();
    }
    
    @Override
    public void singleTick() {
        if (this.parent.func_145837_r()) {
            return;
        }
        this.formGrid();
    }
    
    @Nonnull
    public BlockDuct.ConnectionType getRenderConnectionType(final int side) {
        if (this.tileCache[side] != null) {
            return this.getConnectionTypeTile(this.tileCache[side], side);
        }
        if (this.ductCache[side] != null) {
            return this.getConnectionTypeDuct(this.ductCache[side], side);
        }
        if (this.isInput(side)) {
            return this.getInputConnection(side);
        }
        return BlockDuct.ConnectionType.NONE;
    }
    
    @Nonnull
    public BlockDuct.ConnectionType getInputConnection(final int side) {
        return BlockDuct.ConnectionType.TILE_CONNECTION;
    }
    
    @Nonnull
    protected BlockDuct.ConnectionType getConnectionTypeTile(final C cacheValue, final int side) {
        return BlockDuct.ConnectionType.TILE_CONNECTION;
    }
    
    @Nonnull
    protected BlockDuct.ConnectionType getConnectionTypeDuct(final T duct, final int side) {
        return BlockDuct.ConnectionType.DUCT;
    }
    
    public int getLightValue() {
        return 0;
    }
    
    public void handleInfoPacket(final PacketBase payload, final boolean isServer, final EntityPlayer thePlayer) {
    }
    
    public void writeToTilePacket(final PacketBase payload) {
    }
    
    public void handleTilePacket(final PacketBase payload) {
    }
    
    public void onPlaced(final EntityLivingBase living, final ItemStack stack) {
    }
    
    public void randomDisplayTick() {
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return false;
    }
    
    public void dropAdditional(final ArrayList<ItemStack> ret) {
    }
    
    public PacketTileInfo newPacketTileInfo() {
        final PacketTileInfo packet = PacketTileInfo.newPacket((TileEntity)this.parent);
        packet.addByte(0);
        packet.addByte(this.getToken().getId());
        return packet;
    }
    
    public ItemStack addNBTToItemStackDrop(final ItemStack stack) {
        return stack;
    }
    
    public Duct getDuctType() {
        return this.duct;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBaseIcon() {
        return this.getDuctType().iconBaseTexture;
    }
    
    public boolean isOutput(final int side) {
        return this.tileCache[side] != null;
    }
    
    public boolean onWrench(final EntityPlayer player, final int side, final RayTraceResult rayTrace) {
        return false;
    }
    
    public boolean openGui(final EntityPlayer player) {
        return false;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return null;
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return null;
    }
    
    public Object getConfigGuiServer(final InventoryPlayer inventory) {
        return null;
    }
    
    public Object getConfigGuiClient(final InventoryPlayer inventory) {
        return null;
    }
    
    public boolean shouldTrackChunk(final byte i) {
        return this.isOutput(i) || this.isInput(i);
    }
    
    @Nonnull
    public Collection<BlockPos> getAdditionalImportantPositions() {
        return (Collection<BlockPos>)ImmutableList.of();
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return false;
    }
    
    public <CAP> CAP getCapability(final Capability<CAP> capability, final EnumFacing facing) {
        return null;
    }
}
