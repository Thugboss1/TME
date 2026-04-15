// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import cofh.thermaldynamics.init.TDProps;
import net.minecraft.util.text.ITextComponent;
import cofh.thermaldynamics.duct.energy.DuctUnitEnergy;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import cofh.core.render.hitbox.CustomHitBox;
import org.apache.commons.lang3.Validate;
import cofh.core.util.helpers.WrenchHelper;
import codechicken.lib.raytracer.IndexedCuboid6;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.attachments.cover.CoverHoleRender;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import cofh.thermaldynamics.duct.AttachmentRegistry;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import cofh.thermaldynamics.multiblock.ISingleTick;
import cofh.thermaldynamics.util.TickHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.RayTraceResult;
import cofh.core.util.RayTracer;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermaldynamics.duct.attachments.cover.Cover;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import cofh.core.util.helpers.BlockHelper;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import java.util.Iterator;
import cofh.core.util.helpers.ServerHelper;
import cofh.thermaldynamics.duct.Attachment;
import net.minecraft.util.math.AxisAlignedBB;
import cofh.thermaldynamics.duct.ConnectionType;
import cofh.thermaldynamics.block.BlockDuct;
import javax.annotation.Nullable;
import net.minecraft.world.chunk.Chunk;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import codechicken.lib.vec.Cuboid6;
import cofh.api.tileentity.ITileInfo;
import cofh.core.render.hitbox.ICustomHitBox;
import cofh.core.network.ITilePacketHandler;
import cofh.core.network.ITileInfoPacketHandler;
import cofh.api.core.IPortableData;
import cofh.core.block.TileCore;

public abstract class TileGrid extends TileCore implements IDuctHolder, IPortableData, ITileInfoPacketHandler, ITilePacketHandler, ICustomHitBox, ITileInfo
{
    static final int ATTACHMENT_SUB_HIT = 14;
    static final int COVER_SUB_HIT = 20;
    public static Cuboid6[] subSelection;
    public static Cuboid6 selection;
    public static Cuboid6[] subSelection_large;
    public static Cuboid6 selectionlarge;
    @Nullable
    private LinkedList<WeakReference<Chunk>> neighborChunks;
    @Nullable
    public AttachmentData attachmentData;
    @Nullable
    public BlockDuct.ConnectionType[] clientConnections;
    @Nullable
    private ConnectionType[] connectionTypes;
    private AxisAlignedBB boundingBox;
    
    public static void genSelectionBoxes(final Cuboid6[] subSelection, final int i, final double min, final double min2, final double max2) {
        subSelection[i] = new Cuboid6(min2, 0.0, min2, max2, min, max2);
        subSelection[i + 1] = new Cuboid6(min2, 1.0 - min, min2, max2, 1.0, max2);
        subSelection[i + 2] = new Cuboid6(min2, min2, 0.0, max2, max2, min);
        subSelection[i + 3] = new Cuboid6(min2, min2, 1.0 - min, max2, max2, 1.0);
        subSelection[i + 4] = new Cuboid6(0.0, min2, min2, min, max2, max2);
        subSelection[i + 5] = new Cuboid6(1.0 - min, min2, min2, 1.0, max2, max2);
    }
    
    public String getDataType() {
        return "tile.thermaldynamics.duct";
    }
    
    public abstract Iterable<DuctUnit> getDuctUnits();
    
    public boolean isSideBlocked(final int side) {
        final Attachment attachment = this.getAttachment(side);
        return (attachment != null && !attachment.allowDuctConnection()) || (this.connectionTypes != null && !this.connectionTypes[side].allowTransfer);
    }
    
    public void onLoad() {
    }
    
    public void onChunkUnload() {
        if (ServerHelper.isServerWorld(this.field_145850_b)) {
            for (final DuctUnit unit : this.getDuctUnits()) {
                unit.onChunkUnload();
            }
        }
        super.onChunkUnload();
    }
    
    public void func_145843_s() {
        if (ServerHelper.isServerWorld(this.field_145850_b)) {
            for (final DuctUnit unit : this.getDuctUnits()) {
                unit.invalidate();
            }
        }
        super.func_145843_s();
    }
    
    protected void onAttachmentsChanged() {
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            final MultiBlockGrid grid = ductUnit.getGrid();
            if (grid != null) {
                grid.destroyAndRecreate();
            }
        }
    }
    
    public void blockPlaced() {
    }
    
    public void onNeighborBlockChange() {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            return;
        }
        if (this.func_145837_r()) {
            return;
        }
        final TileEntity[] tiles = new TileEntity[6];
        final IDuctHolder[] holders = new IDuctHolder[6];
        for (int i = 0; i < 6; ++i) {
            final TileEntity adjacentTileEntity = BlockHelper.getAdjacentTileEntity((TileEntity)this, i);
            tiles[i] = adjacentTileEntity;
            if (adjacentTileEntity instanceof IDuctHolder) {
                holders[i] = (IDuctHolder)adjacentTileEntity;
            }
            else if (adjacentTileEntity == null && this.connectionTypes != null && this.getConnectionType(i) == ConnectionType.BLOCKED) {
                this.setConnectionType(i, ConnectionType.NORMAL);
            }
        }
        final int renderHash = this.getRenderHash();
        final int tileHash = this.getTileHash();
        if (this.attachmentData != null) {
            for (final Attachment attachment : this.attachmentData.attachments) {
                if (attachment != null) {
                    attachment.onNeighborChange();
                }
            }
        }
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            ductUnit.updateAllSides(tiles, holders);
        }
        if (renderHash != this.getRenderHash()) {
            this.callBlockUpdate();
        }
        if (tileHash != this.getTileHash()) {
            this.callNeighborStateChange();
            this.rebuildChunkCache();
        }
    }
    
    public void onNeighborTileChange(final BlockPos pos) {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            return;
        }
        final int renderHash = this.getRenderHash();
        final int tileHash = this.getTileHash();
        final byte side = (byte)this.getNeighborDirection(this.func_174877_v(), pos).ordinal();
        if (this.attachmentData != null) {
            final Attachment attachment = this.attachmentData.attachments[side];
            if (attachment != null) {
                attachment.onNeighborChange();
            }
        }
        final TileEntity adjacentTileEntity = BlockHelper.getAdjacentTileEntity((TileEntity)this, (int)side);
        final IDuctHolder holder = (adjacentTileEntity instanceof IDuctHolder) ? adjacentTileEntity : null;
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            ductUnit.updateSide(adjacentTileEntity, holder, side);
        }
        if (renderHash != this.getRenderHash()) {
            this.callBlockUpdate();
        }
        if (tileHash != this.getTileHash()) {
            this.rebuildChunkCache();
        }
    }
    
    public EnumFacing getNeighborDirection(final BlockPos pos, final BlockPos neighbor) {
        final int dx = pos.func_177958_n() - neighbor.func_177958_n();
        if (dx == 0) {
            final int dz = pos.func_177952_p() - neighbor.func_177952_p();
            if (dz == 0) {
                final int dy = pos.func_177956_o() - neighbor.func_177956_o();
                if (dy >= 1) {
                    return EnumFacing.DOWN;
                }
                return EnumFacing.UP;
            }
            else {
                if (dz >= 1) {
                    return EnumFacing.NORTH;
                }
                return EnumFacing.SOUTH;
            }
        }
        else {
            if (dx >= 1) {
                return EnumFacing.WEST;
            }
            return EnumFacing.EAST;
        }
    }
    
    private int getTileHash() {
        int hash = 0;
        for (int i = 0; i < 6; ++i) {
            for (final DuctUnit unit : this.getDuctUnits()) {
                hash = hash * 31 + ((unit.isInput(i) || unit.isOutput(i)) ? 1 : 0);
            }
        }
        return hash;
    }
    
    private int getRenderHash() {
        int prev = 0;
        for (int i = 0; i < 6; ++i) {
            final BlockDuct.ConnectionType type = this.getVisualConnectionType(i);
            prev = prev * 31 + type.ordinal();
        }
        return prev;
    }
    
    public void setConnectionType(final int i, final ConnectionType type) {
        if (this.connectionTypes == null) {
            if (type == ConnectionType.NORMAL) {
                return;
            }
            (this.connectionTypes = new ConnectionType[] { ConnectionType.NORMAL, ConnectionType.NORMAL, ConnectionType.NORMAL, ConnectionType.NORMAL, ConnectionType.NORMAL, ConnectionType.NORMAL })[i] = type;
        }
        else if ((this.connectionTypes[i] = type) == ConnectionType.NORMAL) {
            for (final ConnectionType connectionType : this.connectionTypes) {
                if (connectionType != ConnectionType.NORMAL) {
                    return;
                }
            }
            this.connectionTypes = null;
        }
    }
    
    public ConnectionType getConnectionType(final int i) {
        if (this.attachmentData != null) {
            final Attachment attachment = this.attachmentData.attachments[i];
            if (attachment != null) {
                return attachment.allowDuctConnection() ? ConnectionType.NORMAL : (attachment.allowEnergyConnection() ? ConnectionType.ENERGY : ConnectionType.BLOCKED);
            }
        }
        final ConnectionType[] connectionTypes = this.connectionTypes;
        if (connectionTypes == null) {
            return ConnectionType.NORMAL;
        }
        return connectionTypes[i];
    }
    
    public boolean checkForChunkUnload() {
        final LinkedList<WeakReference<Chunk>> neighborChunks = this.neighborChunks;
        if (neighborChunks == null || neighborChunks.isEmpty()) {
            return false;
        }
        for (final WeakReference<Chunk> neighborChunk : neighborChunks) {
            final Object chunk = neighborChunk.get();
            if (chunk != null && !((Chunk)chunk).field_76636_d) {
                neighborChunks.clear();
                this.onNeighborBlockChange();
                return true;
            }
        }
        return false;
    }
    
    public void rebuildChunkCache() {
        final BlockPos pos = this.func_174877_v();
        if (this.neighborChunks != null && !this.neighborChunks.isEmpty()) {
            this.neighborChunks.clear();
        }
        final Chunk base = this.field_145850_b.func_175726_f(pos);
        for (byte i = 0; i < 6; ++i) {
            boolean important = false;
            for (final DuctUnit ductUnit : this.getDuctUnits()) {
                if (ductUnit.shouldTrackChunk(i)) {
                    important = true;
                    break;
                }
            }
            if (important) {
                final EnumFacing facing = EnumFacing.field_82609_l[i];
                final Chunk chunk = this.field_145850_b.func_175726_f(pos.func_177972_a(facing));
                if (chunk != base) {
                    if (this.neighborChunks == null) {
                        this.neighborChunks = new LinkedList<WeakReference<Chunk>>();
                    }
                    this.neighborChunks.add(new WeakReference<Chunk>(chunk));
                }
            }
        }
        for (final DuctUnit ductUnit2 : this.getDuctUnits()) {
            final Collection<BlockPos> additionalImportantPositions = ductUnit2.getAdditionalImportantPositions();
            if (additionalImportantPositions.isEmpty()) {
                continue;
            }
            for (final BlockPos p2 : additionalImportantPositions) {
                final Chunk otherChunk = this.field_145850_b.func_175726_f(p2);
                if (otherChunk != base) {
                    if (this.neighborChunks == null) {
                        this.neighborChunks = new LinkedList<WeakReference<Chunk>>();
                    }
                    else if (this.neighborChunks.stream().anyMatch(chunkWeakReference -> chunkWeakReference.get() == otherChunk)) {
                        continue;
                    }
                    this.neighborChunks.add(new WeakReference<Chunk>(otherChunk));
                }
            }
        }
        if (this.neighborChunks != null && this.neighborChunks.isEmpty()) {
            this.neighborChunks = null;
        }
    }
    
    public boolean addAttachment(final Attachment attachment) {
        if (this.attachmentData != null && this.attachmentData.attachments[attachment.side] != null) {
            return false;
        }
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            return true;
        }
        if (this.attachmentData == null) {
            this.attachmentData = new AttachmentData();
        }
        this.attachmentData.attachments[attachment.side] = attachment;
        this.callNeighborStateChange();
        this.onNeighborBlockChange();
        this.onAttachmentsChanged();
        this.callBlockUpdate();
        return true;
    }
    
    public boolean removeAttachment(final Attachment attachment) {
        if (attachment == null || this.attachmentData == null) {
            return false;
        }
        this.attachmentData.attachments[attachment.side] = null;
        this.callNeighborStateChange();
        this.onNeighborBlockChange();
        this.onAttachmentsChanged();
        this.callBlockUpdate();
        return true;
    }
    
    public boolean addCover(final Cover cover) {
        if (this.attachmentData != null && this.attachmentData.covers[cover.side] != null) {
            return false;
        }
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            return true;
        }
        if (this.attachmentData == null) {
            this.attachmentData = new AttachmentData();
        }
        this.attachmentData.covers[cover.side] = cover;
        this.callBlockUpdate();
        return true;
    }
    
    public boolean removeCover(final byte side) {
        if (this.attachmentData == null || this.attachmentData.covers[side] == null) {
            return false;
        }
        this.attachmentData.covers[side] = null;
        this.callBlockUpdate();
        return true;
    }
    
    Attachment getAttachmentSelected(final EntityPlayer player) {
        if (this.attachmentData == null) {
            return null;
        }
        final RayTraceResult rayTrace = RayTracer.retraceBlock(this.field_145850_b, player, this.func_174877_v());
        if (rayTrace == null) {
            return null;
        }
        final int subHit = rayTrace.subHit;
        if (subHit >= 14 && subHit < 20) {
            return this.attachmentData.attachments[subHit - 14];
        }
        if (subHit >= 20 && subHit < 26) {
            return this.attachmentData.covers[subHit - 20];
        }
        return null;
    }
    
    public int getLightValue() {
        int light = 0;
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            light = Math.max(light, ductUnit.getLightValue());
        }
        return light;
    }
    
    public void updateLighting() {
        super.updateLighting();
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.readAttachmentsFromNBT(nbt);
        this.readCoversFromNBT(nbt);
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            final String key = ductUnit.getToken().key;
            if (nbt.func_150297_b(key, 10)) {
                ductUnit.readFromNBT(nbt.func_74775_l(key));
            }
        }
        if (nbt.func_150297_b("Connections", 7)) {
            this.connectionTypes = new ConnectionType[6];
            final byte[] connections = nbt.func_74770_j("Connections");
            boolean flag = false;
            for (int i = 0; i < 6; ++i) {
                final ConnectionType connectionType = ConnectionType.VALUES[connections[i]];
                if (connectionType != ConnectionType.NORMAL) {
                    flag = true;
                }
                this.connectionTypes[i] = connectionType;
            }
            if (!flag) {
                this.connectionTypes = null;
            }
        }
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            TickHandler.addMultiBlockToCalculate(ductUnit);
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        this.writeAttachmentsToNBT(nbt);
        this.writeCoversToNBT(nbt);
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            final NBTTagCompound tag = ductUnit.saveToNBT();
            if (tag != null) {
                nbt.func_74782_a(ductUnit.getToken().key, (NBTBase)tag);
            }
        }
        if (this.connectionTypes != null) {
            final byte[] connections = new byte[6];
            for (int i = 0; i < 6; ++i) {
                connections[i] = (byte)this.connectionTypes[i].ordinal();
            }
            nbt.func_74773_a("Connections", connections);
        }
        return nbt;
    }
    
    public void readAttachmentsFromNBT(final NBTTagCompound nbt) {
        final NBTTagList list = nbt.func_150295_c("Attachments", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound tag = list.func_150305_b(i);
            final byte side = tag.func_74771_c("side");
            if (this.attachmentData == null) {
                this.attachmentData = new AttachmentData();
            }
            Attachment attachment = null;
            if (tag.func_150297_b("id", 3)) {
                attachment = AttachmentRegistry.convertLegacyAttachment(this, side, tag.func_74762_e("id"));
            }
            else {
                final ResourceLocation id = new ResourceLocation(tag.func_74779_i("id"));
                attachment = AttachmentRegistry.createAttachment(this, side, id);
            }
            if (attachment != null) {
                (this.attachmentData.attachments[side] = attachment).readFromNBT(tag);
            }
        }
    }
    
    public void writeAttachmentsToNBT(final NBTTagCompound nbt) {
        final NBTTagList list = new NBTTagList();
        if (this.attachmentData != null) {
            for (byte i = 0; i < 6; ++i) {
                final Attachment attachment = this.attachmentData.attachments[i];
                if (attachment != null) {
                    final NBTTagCompound tag = new NBTTagCompound();
                    tag.func_74768_a("side", (int)i);
                    tag.func_74778_a("id", attachment.getId().toString());
                    attachment.writeToNBT(tag);
                    list.func_74742_a((NBTBase)tag);
                }
            }
        }
        nbt.func_74782_a("Attachments", (NBTBase)list);
    }
    
    public void readCoversFromNBT(final NBTTagCompound nbt) {
        final NBTTagList list = nbt.func_150295_c("Covers", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound tag = list.func_150305_b(i);
            final byte side = tag.func_74771_c("side");
            if (this.attachmentData == null) {
                this.attachmentData = new AttachmentData();
            }
            (this.attachmentData.covers[side] = new Cover(this, side)).readFromNBT(tag);
        }
    }
    
    public void writeCoversToNBT(final NBTTagCompound nbt) {
        if (this.attachmentData == null) {
            return;
        }
        final NBTTagList list = new NBTTagList();
        for (byte i = 0; i < 6; ++i) {
            if (this.attachmentData.covers[i] != null) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74768_a("side", (int)i);
                this.attachmentData.covers[i].writeToNBT(tag);
                list.func_74742_a((NBTBase)tag);
            }
        }
        nbt.func_74782_a("Covers", (NBTBase)list);
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        for (int i = 0; i < 6; ++i) {
            payload.addByte(this.getVisualConnectionType(i).ordinal());
        }
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            ductUnit.writeToTilePacket(payload);
        }
        if (this.attachmentData == null) {
            payload.addByte(0);
            payload.addByte(0);
            return payload;
        }
        int attachmentMask = 0;
        for (byte j = 0; j < 6; ++j) {
            if (this.attachmentData.attachments[j] != null) {
                attachmentMask |= 1 << j;
            }
        }
        payload.addByte(attachmentMask);
        for (byte j = 0; j < 6; ++j) {
            if (this.attachmentData.attachments[j] != null) {
                payload.addString(this.attachmentData.attachments[j].getId().toString());
                this.attachmentData.attachments[j].addDescriptionToPacket(payload);
            }
        }
        int coverMask = 0;
        for (byte k = 0; k < 6; ++k) {
            if (this.attachmentData.covers[k] != null) {
                coverMask |= 1 << k;
            }
        }
        payload.addByte(coverMask);
        for (byte k = 0; k < 6; ++k) {
            if (this.attachmentData.covers[k] != null) {
                this.attachmentData.covers[k].addDescriptionToPacket(payload);
            }
        }
        return payload;
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        if (this.clientConnections == null) {
            this.clientConnections = new BlockDuct.ConnectionType[6];
        }
        for (int i = 0; i < 6; ++i) {
            final BlockDuct.ConnectionType connectionType = BlockDuct.ConnectionType.VALUES[payload.getByte()];
            this.clientConnections[i] = connectionType;
        }
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            ductUnit.handleTilePacket(payload);
        }
        final int attachmentMask = payload.getByte();
        for (byte j = 0; j < 6; ++j) {
            if ((attachmentMask & 1 << j) != 0x0) {
                if (this.attachmentData == null) {
                    this.attachmentData = new AttachmentData();
                }
                final ResourceLocation id = new ResourceLocation(payload.getString());
                (this.attachmentData.attachments[j] = AttachmentRegistry.createAttachment(this, j, id)).getDescriptionFromPacket(payload);
            }
            else if (this.attachmentData != null) {
                this.attachmentData.attachments[j] = null;
            }
        }
        final int coverMask = payload.getByte();
        for (byte k = 0; k < 6; ++k) {
            if ((coverMask & 1 << k) != 0x0) {
                if (this.attachmentData == null) {
                    this.attachmentData = new AttachmentData();
                }
                (this.attachmentData.covers[k] = new Cover(this, k)).getDescriptionFromPacket(payload);
            }
            else if (this.attachmentData != null) {
                this.attachmentData.covers[k] = null;
            }
        }
        if (coverMask == 0 && attachmentMask == 0) {
            this.attachmentData = null;
        }
        this.callBlockUpdate();
    }
    
    public void readPortableData(final EntityPlayer player, final NBTTagCompound tag) {
        final Attachment attachment = this.getAttachmentSelected(player);
        if (attachment instanceof IPortableData) {
            ((IPortableData)attachment).readPortableData(player, tag);
        }
    }
    
    public void writePortableData(final EntityPlayer player, final NBTTagCompound tag) {
        final Attachment attachment = this.getAttachmentSelected(player);
        if (attachment instanceof IPortableData) {
            ((IPortableData)attachment).writePortableData(player, tag);
        }
    }
    
    @Nullable
    public Attachment getAttachment(final int side) {
        final AttachmentData attachmentData = this.attachmentData;
        if (attachmentData == null) {
            return null;
        }
        return attachmentData.attachments[side];
    }
    
    @SideOnly(Side.CLIENT)
    public CoverHoleRender.CoverTransformer getHollowMask(final byte side) {
        final BlockDuct.ConnectionType connectionType = this.getVisualConnectionType(side);
        if (connectionType == BlockDuct.ConnectionType.TILE_CONNECTION) {
            return CoverHoleRender.hollowDuctTile;
        }
        if (connectionType == BlockDuct.ConnectionType.NONE) {
            return null;
        }
        return CoverHoleRender.hollowDuct;
    }
    
    @Nonnull
    public BlockDuct.ConnectionType getVisualConnectionType(final int side) {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            if (this.clientConnections == null) {
                return BlockDuct.ConnectionType.NONE;
            }
            return this.clientConnections[side];
        }
        else {
            final Attachment attachment = this.getAttachment(side);
            if (attachment != null) {
                return attachment.getNeighborType();
            }
            BlockDuct.ConnectionType connectionType = BlockDuct.ConnectionType.NONE;
            for (final DuctUnit ductUnit : this.getDuctUnits()) {
                final BlockDuct.ConnectionType ductType = ductUnit.getRenderConnectionType(side);
                connectionType = BlockDuct.ConnectionType.getPriority(connectionType, ductType);
            }
            return connectionType;
        }
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.boundingBox == null) {
            this.boundingBox = new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 1));
        }
        return this.boundingBox;
    }
    
    public abstract Duct getDuctType();
    
    @Nullable
    public Cover getCover(final int side) {
        if (this.attachmentData == null) {
            return null;
        }
        return this.attachmentData.covers[side];
    }
    
    public int x() {
        return this.func_174877_v().func_177958_n();
    }
    
    public int y() {
        return this.func_174877_v().func_177956_o();
    }
    
    public int z() {
        return this.func_174877_v().func_177952_p();
    }
    
    public World world() {
        return this.func_145831_w();
    }
    
    public boolean isPowered() {
        return this.field_145850_b.func_175640_z(this.field_174879_c);
    }
    
    public int getRedstonePower(final BlockPos pos, final EnumFacing facing) {
        if (!this.field_145850_b.func_175667_e(pos)) {
            return 0;
        }
        final IBlockState state = this.field_145850_b.func_180495_p(pos);
        return state.func_177230_c().shouldCheckWeakPower(state, (IBlockAccess)this.field_145850_b, pos, facing) ? this.field_145850_b.func_175676_y(pos) : state.func_185911_a((IBlockAccess)this.field_145850_b, pos, facing);
    }
    
    public boolean isBlockPowered(final BlockPos pos) {
        return this.getRedstonePower(pos.func_177977_b(), EnumFacing.DOWN) > 0 || this.getRedstonePower(pos.func_177984_a(), EnumFacing.UP) > 0 || this.getRedstonePower(pos.func_177978_c(), EnumFacing.NORTH) > 0 || this.getRedstonePower(pos.func_177968_d(), EnumFacing.SOUTH) > 0 || this.getRedstonePower(pos.func_177976_e(), EnumFacing.WEST) > 0 || this.getRedstonePower(pos.func_177974_f(), EnumFacing.EAST) > 0;
    }
    
    public boolean openGui(final EntityPlayer player) {
        final RayTraceResult movingObjectPosition = RayTracer.retrace(player);
        if (movingObjectPosition == null) {
            return false;
        }
        final int subHit = movingObjectPosition.subHit;
        if (subHit > 13 && subHit < 20) {
            final Attachment attachment = this.getAttachment(subHit - 14);
            if (attachment != null) {
                return attachment.openGui(player);
            }
        }
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            if (ductUnit.openGui(player)) {
                return true;
            }
        }
        return false;
    }
    
    public void addTraceableCuboids(final List<IndexedCuboid6> cuboids) {
        if (!this.getDuctType().isLargeTube()) {
            this.addTraceableCuboids(cuboids, TileGrid.selection, TileGrid.subSelection);
        }
        else {
            this.addTraceableCuboids(cuboids, TileGrid.selectionlarge, TileGrid.subSelection_large);
        }
    }
    
    public void addTraceableCuboids(final List<IndexedCuboid6> cuboids, final Cuboid6 centerSelection, final Cuboid6[] subSelection) {
        for (int i = 0; i < 6; ++i) {
            final BlockDuct.ConnectionType renderConnectionType = this.getVisualConnectionType(i);
            final Attachment attachment = this.getAttachment(i);
            if (attachment != null) {
                cuboids.add(new IndexedCuboid6((Object)(i + 14), attachment.getCuboid()));
                if (renderConnectionType != BlockDuct.ConnectionType.NONE) {
                    cuboids.add(new IndexedCuboid6((Object)(i + 14), subSelection[i + 6].copy()));
                }
            }
            final Cover cover = this.getCover(i);
            if (cover != null) {
                cuboids.add(new IndexedCuboid6((Object)(i + 20), cover.getCuboid()));
            }
            switch (renderConnectionType) {
                case TILE_CONNECTION: {
                    cuboids.add(new IndexedCuboid6((Object)i, subSelection[i].copy()));
                    break;
                }
                case DUCT:
                case CLEAN_DUCT: {
                    cuboids.add(new IndexedCuboid6((Object)(i + 6), subSelection[i + 6].copy()));
                    break;
                }
                case STRUCTURE_CONNECTION:
                case STRUCTURE_CLEAN: {
                    cuboids.add(new IndexedCuboid6((Object)i, subSelection[i + 6].copy()));
                    break;
                }
            }
        }
        cuboids.add(new IndexedCuboid6((Object)13, centerSelection.copy()));
    }
    
    public boolean onWrench(final EntityPlayer player, final EnumFacing side) {
        final RayTraceResult rayTrace = RayTracer.retraceBlock(this.field_145850_b, player, this.func_174877_v());
        if (WrenchHelper.isHoldingUsableWrench(player, rayTrace)) {
            if (rayTrace == null) {
                return false;
            }
            final int subHit = rayTrace.subHit;
            if (subHit >= 0 && subHit <= 13) {
                final int i = (subHit == 13) ? side.ordinal() : ((subHit < 6) ? subHit : (subHit - 6));
                this.onNeighborBlockChange();
                for (final DuctUnit ductUnit : this.getDuctUnits()) {
                    if (ductUnit.onWrench(player, i, rayTrace)) {
                        this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
                        for (final DuctUnit ductUnit2 : this.getDuctUnits()) {
                            if (ductUnit2.grid != null) {
                                ductUnit2.grid.destroyAndRecreate();
                            }
                        }
                        this.callBlockUpdate();
                        return true;
                    }
                }
                this.setConnectionType((byte)i, this.getConnectionType(i).next());
                final TileEntity tile = BlockHelper.getAdjacentTileEntity((TileEntity)this, i);
                if (tile instanceof TileGrid) {
                    ((TileGrid)tile).setConnectionType((byte)(i ^ 0x1), this.getConnectionType(i));
                }
                for (final DuctUnit ductUnit3 : this.getDuctUnits()) {
                    if (ductUnit3.grid != null) {
                        ductUnit3.grid.destroyAndRecreate();
                    }
                }
                this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
                this.callBlockUpdate();
                return true;
            }
            if (subHit > 13 && subHit < 20) {
                return this.getAttachment(subHit - 14).onWrenched();
            }
            if (subHit >= 20 && subHit < 26) {
                return this.getCover(subHit - 20).onWrenched();
            }
        }
        return false;
    }
    
    public void handleTileInfoPacket(final PacketBase payload, final boolean isServer, final EntityPlayer thePlayer) {
        final byte b = payload.getByte();
        if (b == 0) {
            final byte t = payload.getByte();
            final DuctToken token = DuctToken.TOKENS[t];
            final DuctUnit duct = (DuctUnit)Validate.notNull(this.getDuct((DuctToken<Object, MultiBlockGrid, Object>)token));
            duct.handleInfoPacket(payload, isServer, thePlayer);
        }
        else if (b >= 1 && b <= 6) {
            ((Attachment)Validate.notNull((Object)this.getAttachment(b - 1))).handleInfoPacket(payload, isServer, thePlayer);
        }
    }
    
    public boolean shouldRenderCustomHitBox(final int subHit, final EntityPlayer thePlayer) {
        return subHit == 13 || (subHit > 5 && subHit < 13 && !WrenchHelper.isHoldingUsableWrench(thePlayer, RayTracer.retrace(thePlayer)));
    }
    
    public CustomHitBox getCustomHitBox(final int subHit, final EntityPlayer thePlayer) {
        final double v1 = this.getDuctType().isLargeTube() ? 0.075 : 0.3;
        final double v2 = 1.0 - v1 * 2.0;
        final CustomHitBox hb = new CustomHitBox(v2, v2, v2, this.field_174879_c.func_177958_n() + v1, this.field_174879_c.func_177956_o() + v1, this.field_174879_c.func_177952_p() + v1);
        for (int i = 0; i < 6; ++i) {
            final BlockDuct.ConnectionType renderConnectionType = this.getVisualConnectionType(i);
            if (renderConnectionType == BlockDuct.ConnectionType.DUCT) {
                hb.drawSide(i, true);
                hb.setSideLength(i, v1);
            }
            else if (renderConnectionType != BlockDuct.ConnectionType.NONE) {
                hb.drawSide(i, true);
                hb.setSideLength(i, 0.04);
            }
        }
        return hb;
    }
    
    public void onPlacedBy(final EntityLivingBase living, final ItemStack stack) {
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            ductUnit.onPlaced(living, stack);
        }
        if (ServerHelper.isServerWorld(this.field_145850_b)) {
            for (final DuctUnit ductUnit : this.getDuctUnits()) {
                TickHandler.addMultiBlockToCalculate(ductUnit);
            }
        }
    }
    
    public void randomDisplayTick() {
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            ductUnit.randomDisplayTick();
        }
    }
    
    public ItemStack getDrop() {
        ItemStack stack = new ItemStack(this.func_145838_q(), 1, this.func_145832_p());
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            stack = ductUnit.addNBTToItemStackDrop(stack);
        }
        return stack;
    }
    
    public void dropAdditional(final ArrayList<ItemStack> ret) {
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            ductUnit.dropAdditional(ret);
        }
    }
    
    public TextureAtlasSprite getBaseIcon() {
        return this.getDuctType().iconBaseTexture;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            final Object object = ductUnit.getGuiClient(inventory);
            if (object != null) {
                return object;
            }
        }
        return null;
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            final Object object = ductUnit.getGuiServer(inventory);
            if (object != null) {
                return object;
            }
        }
        return null;
    }
    
    public Object getConfigGuiClient(final InventoryPlayer inventory) {
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            final Object object = ductUnit.getConfigGuiClient(inventory);
            if (object != null) {
                return object;
            }
        }
        return null;
    }
    
    public Object getConfigGuiServer(final InventoryPlayer inventory) {
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            final Object object = ductUnit.getConfigGuiServer(inventory);
            if (object != null) {
                return object;
            }
        }
        return null;
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return ((DuctUnitEnergy)Validate.notNull((Object)this.getDuct(DuctToken.ENERGY))).getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return ((DuctUnitEnergy)Validate.notNull((Object)this.getDuct(DuctToken.ENERGY))).getMaxEnergyStored();
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return from != null && this.getVisualConnectionType(from.ordinal()).renderDuct();
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return ((DuctUnitEnergy)Validate.notNull((Object)this.getDuct(DuctToken.ENERGY))).receiveEnergy(maxReceive, simulate);
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        return ((DuctUnitEnergy)Validate.notNull((Object)this.getDuct(DuctToken.ENERGY))).extractEnergy(maxExtract, simulate);
    }
    
    public void getTileInfo(final List<ITextComponent> info, final EnumFacing side, final EntityPlayer player, final boolean debug) {
        for (final DuctUnit ductUnit : this.getDuctUnits()) {
            if (TDProps.showDebugInfo) {
                info.add((ITextComponent)new TextComponentString(ductUnit.toString()));
            }
            final MultiBlockGrid grid = ductUnit.getGrid();
            if (grid != null) {
                info.add((ITextComponent)new TextComponentTranslation("info.thermaldynamics.info.duct", new Object[0]));
                grid.addInfo(info, player, debug || TDProps.showDebugInfo);
            }
            else if (TDProps.showDebugInfo) {
                info.add((ITextComponent)new TextComponentString("No Grid"));
            }
            if (TDProps.showDebugInfo) {
                if (this.connectionTypes != null) {
                    final StringBuilder builder = new StringBuilder("  Con={");
                    for (int i = 0; i < 6; ++i) {
                        builder.append(this.getConnectionType(i).name().substring(0, 1));
                    }
                    info.add((ITextComponent)new TextComponentString(builder.toString()));
                }
                StringBuilder builder = new StringBuilder("  Vis={");
                for (int i = 0; i < 6; ++i) {
                    builder.append(this.getVisualConnectionType(i).name().substring(0, 1));
                }
                info.add((ITextComponent)new TextComponentString(builder.append("}").toString()));
                builder = new StringBuilder("  Tiles={");
                for (int i = 0; i < 6; ++i) {
                    if (ductUnit.tileCache[i] != null) {
                        builder.append(i).append("=").append(ductUnit.tileCache[i]).append(",");
                    }
                }
                info.add((ITextComponent)new TextComponentString(builder.append("}").toString()));
                builder = new StringBuilder("  Ducts={");
                for (int i = 0; i < 6; ++i) {
                    if (ductUnit.ductCache[i] != null) {
                        builder.append(i).append("=").append(ductUnit.ductCache[i]).append(",");
                    }
                }
                info.add((ITextComponent)new TextComponentString(builder.append("}").toString()));
                builder = new StringBuilder("  Attach={");
                if (this.attachmentData != null) {
                    for (int i = 0; i < 6; ++i) {
                        final Attachment attachment = this.attachmentData.attachments[i];
                        if (attachment != null) {
                            builder.append(i).append("=").append(attachment.getId()).append(",");
                        }
                    }
                }
                info.add((ITextComponent)new TextComponentString(builder.append("}").toString()));
            }
        }
        final Attachment attachment2 = this.getAttachmentSelected(player);
        if (attachment2 != null) {
            info.add((ITextComponent)new TextComponentTranslation("info.thermaldynamics.info.attachment", new Object[0]));
            final int v = info.size();
            attachment2.addInfo(info, player, debug);
            if (info.size() == v) {
                info.remove(v - 1);
            }
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (facing != null && this.getVisualConnectionType(facing.ordinal()).renderDuct()) {
            for (final DuctUnit<?, ?, ?> ductUnit : this.getDuctUnits()) {
                if (ductUnit.hasCapability(capability, facing)) {
                    return true;
                }
            }
        }
        return super.hasCapability((Capability)capability, facing);
    }
    
    @Nonnull
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (facing != null && this.getVisualConnectionType(facing.ordinal()).renderDuct()) {
            for (final DuctUnit<?, ?, ?> ductUnit : this.getDuctUnits()) {
                if (ductUnit.hasCapability(capability, facing)) {
                    final T cap = ductUnit.getCapability(capability, facing);
                    if (cap != null) {
                        return (T)capability.cast((Object)cap);
                    }
                    continue;
                }
            }
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    static {
        TileGrid.subSelection = new Cuboid6[12];
        TileGrid.subSelection_large = new Cuboid6[12];
        genSelectionBoxes(TileGrid.subSelection, 0, 0.25, 0.2, 0.8);
        genSelectionBoxes(TileGrid.subSelection, 6, 0.3, 0.3, 0.7);
        TileGrid.selection = new Cuboid6(0.3, 0.3, 0.3, 0.7, 0.7, 0.7);
        genSelectionBoxes(TileGrid.subSelection_large, 0, 0.1, 0.1, 0.9);
        genSelectionBoxes(TileGrid.subSelection_large, 6, 0.1, 0.1, 0.9);
        TileGrid.selectionlarge = new Cuboid6(0.1, 0.1, 0.1, 0.9, 0.9, 0.9);
        GameRegistry.registerTileEntity((Class)TileGrid.class, "thermaldynamics:duct");
    }
    
    public static class AttachmentData
    {
        public final Attachment[] attachments;
        public final Cover[] covers;
        
        public AttachmentData() {
            this.attachments = new Attachment[6];
            this.covers = new Cover[6];
        }
    }
}
