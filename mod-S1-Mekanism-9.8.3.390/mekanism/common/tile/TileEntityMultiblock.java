// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import mekanism.common.multiblock.UpdateProtocol;
import java.util.Iterator;
import mekanism.common.util.MekanismUtils;
import mekanism.common.multiblock.IStructuralMultiblock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import mekanism.api.Coord4D;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.multiblock.MultiblockManager;
import mekanism.common.Mekanism;
import mekanism.common.multiblock.MultiblockCache;
import javax.annotation.Nullable;
import mekanism.common.multiblock.IMultiblock;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.multiblock.SynchronizedData;

public abstract class TileEntityMultiblock<T extends SynchronizedData<T>> extends TileEntityContainerBlock implements IMultiblock<T>
{
    @Nullable
    public T structure;
    public boolean sendStructure;
    public boolean prevStructure;
    public boolean clientHasStructure;
    public boolean isRendering;
    public MultiblockCache<T> cachedData;
    @Nullable
    public String cachedID;
    
    public TileEntityMultiblock(final String name) {
        super(name);
        this.cachedData = this.getNewCache();
        this.cachedID = null;
    }
    
    @Override
    public void onUpdate() {
        if (this.field_145850_b.field_72995_K) {
            if (this.structure == null) {
                this.structure = this.getNewStructure();
            }
            if (this.structure != null && this.structure.renderLocation != null && this.clientHasStructure && this.isRendering && !this.prevStructure) {
                final TileEntity tile;
                Mekanism.proxy.doMultiblockSparkle(this, this.structure.renderLocation.getPos(), this.structure.volLength, this.structure.volWidth, this.structure.volHeight, tile -> MultiblockManager.areEqual(this, tile));
            }
            this.prevStructure = this.clientHasStructure;
        }
        if (this.playersUsing.size() > 0 && ((this.field_145850_b.field_72995_K && !this.clientHasStructure) || (!this.field_145850_b.field_72995_K && this.structure == null))) {
            for (final EntityPlayer player : this.playersUsing) {
                player.func_71053_j();
            }
        }
        if (!this.field_145850_b.field_72995_K) {
            if (this.structure == null) {
                this.isRendering = false;
                if (this.cachedID != null) {
                    this.getManager().updateCache(this);
                }
                if (this.ticker == 5) {
                    this.doUpdate();
                }
            }
            if (this.prevStructure == (this.structure == null)) {
                if (this.structure != null && !this.structure.hasRenderer) {
                    this.structure.hasRenderer = true;
                    this.isRendering = true;
                    this.sendStructure = true;
                }
                final Coord4D thisCoord = Coord4D.get(this);
                for (final EnumFacing side : EnumFacing.field_82609_l) {
                    final Coord4D obj = thisCoord.offset(side);
                    Label_0448: {
                        if (this.structure != null) {
                            if (this.structure.locations.contains(obj)) {
                                break Label_0448;
                            }
                            if (this.structure.internalLocations.contains(obj)) {
                                break Label_0448;
                            }
                        }
                        final TileEntity tile = obj.getTileEntity((IBlockAccess)this.field_145850_b);
                        if (!obj.isAirBlock((IBlockAccess)this.field_145850_b) && (tile == null || tile.getClass() != this.getClass()) && !(tile instanceof IStructuralMultiblock) && !(tile instanceof IMultiblock)) {
                            MekanismUtils.notifyNeighborofChange(this.field_145850_b, obj, this.func_174877_v());
                        }
                    }
                }
                Mekanism.packetHandler.sendUpdatePacket(this);
            }
            this.prevStructure = (this.structure != null);
            if (this.structure != null) {
                this.structure.didTick = false;
                if (this.structure.inventoryID != null) {
                    this.cachedData.sync(this.structure);
                    this.cachedID = this.structure.inventoryID;
                    this.getManager().updateCache(this);
                }
            }
        }
    }
    
    @Override
    public void doUpdate() {
        if (!this.field_145850_b.field_72995_K && (this.structure == null || !this.structure.didTick)) {
            this.getProtocol().doUpdate();
            if (this.structure != null) {
                this.structure.didTick = true;
            }
        }
    }
    
    public void sendPacketToRenderer() {
        if (this.structure != null) {
            for (final Coord4D obj : this.structure.locations) {
                final TileEntityMultiblock<T> tileEntity = (TileEntityMultiblock<T>)obj.getTileEntity((IBlockAccess)this.field_145850_b);
                if (tileEntity != null && tileEntity.isRendering) {
                    Mekanism.packetHandler.sendUpdatePacket(tileEntity);
                }
            }
        }
    }
    
    protected abstract T getNewStructure();
    
    public abstract MultiblockCache<T> getNewCache();
    
    protected abstract UpdateProtocol<T> getProtocol();
    
    public abstract MultiblockManager<T> getManager();
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.isRendering);
        data.add((Object)(this.structure != null));
        if (this.structure != null && this.isRendering) {
            if (this.sendStructure) {
                this.sendStructure = false;
                data.add((Object)true);
                data.add((Object)this.structure.volHeight);
                data.add((Object)this.structure.volWidth);
                data.add((Object)this.structure.volLength);
                this.structure.renderLocation.write(data);
                data.add((Object)(this.structure.inventoryID != null));
                if (this.structure.inventoryID != null) {
                    data.add((Object)this.structure.inventoryID);
                }
            }
            else {
                data.add((Object)false);
            }
        }
        return data;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            if (this.structure == null) {
                this.structure = this.getNewStructure();
            }
            this.isRendering = dataStream.readBoolean();
            this.clientHasStructure = dataStream.readBoolean();
            if (this.clientHasStructure && this.isRendering && dataStream.readBoolean()) {
                this.structure.volHeight = dataStream.readInt();
                this.structure.volWidth = dataStream.readInt();
                this.structure.volLength = dataStream.readInt();
                this.structure.renderLocation = Coord4D.read(dataStream);
                if (dataStream.readBoolean()) {
                    this.structure.inventoryID = PacketHandler.readString(dataStream);
                }
                else {
                    this.structure.inventoryID = null;
                }
            }
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (this.structure == null && nbtTags.func_74764_b("cachedID")) {
            this.cachedID = nbtTags.func_74779_i("cachedID");
            this.cachedData.load(nbtTags);
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.cachedID != null) {
            nbtTags.func_74778_a("cachedID", this.cachedID);
            this.cachedData.save(nbtTags);
        }
        return nbtTags;
    }
    
    @Override
    protected NonNullList<ItemStack> getInventory() {
        return (this.structure != null) ? this.structure.getInventory() : null;
    }
    
    @Override
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final ItemStack stack) {
        return false;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntityMultiblock.INFINITE_EXTENT_AABB;
    }
    
    @Override
    public boolean handleInventory() {
        return false;
    }
    
    @Override
    public T getSynchronizedData() {
        return this.structure;
    }
}
