// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.networking;

import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import appeng.util.Platform;
import java.util.Iterator;
import appeng.api.parts.LayerFlags;
import java.util.Set;
import appeng.api.parts.SelectedPart;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import appeng.api.util.AEColor;
import appeng.api.util.DimensionalCoord;
import net.minecraft.util.EnumFacing;
import appeng.api.parts.IPart;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.parts.IFacadeContainer;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import appeng.api.util.AECableType;
import appeng.api.networking.IGridNode;
import appeng.api.util.AEPartLocation;
import appeng.hooks.TickHandler;
import net.minecraft.tileentity.TileEntity;
import appeng.block.networking.BlockCableBus;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.parts.IPartHost;
import appeng.parts.CableBusContainer;
import appeng.helpers.ICustomCollision;
import appeng.helpers.AEMultiTile;
import appeng.tile.AEBaseTile;

public class TileCableBus extends AEBaseTile implements AEMultiTile, ICustomCollision
{
    private CableBusContainer cb;
    private int oldLV;
    
    public TileCableBus() {
        this.cb = new CableBusContainer(this);
        this.oldLV = -1;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.getCableBus().readFromNBT(data);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        this.getCableBus().writeToNBT(data);
        return data;
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        boolean ret = this.getCableBus().readFromStream(data);
        final int newLV = this.getCableBus().getLightValue();
        if (newLV != this.oldLV) {
            this.oldLV = newLV;
            this.field_145850_b.func_175664_x(this.field_174879_c);
            ret = true;
        }
        this.updateTileSetting();
        return ret || c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        this.getCableBus().writeToStream(data);
    }
    
    protected void updateTileSetting() {
        if (this.getCableBus().isRequiresDynamicRender()) {
            try {
                final TileCableBus tcb = (TileCableBus)BlockCableBus.getTesrTile().newInstance();
                tcb.copyFrom(this);
                this.func_145831_w().func_175690_a(this.field_174879_c, (TileEntity)tcb);
            }
            catch (final Throwable t) {}
        }
    }
    
    protected void copyFrom(final TileCableBus oldTile) {
        final CableBusContainer tmpCB = this.getCableBus();
        this.setCableBus(oldTile.getCableBus());
        this.oldLV = oldTile.oldLV;
        oldTile.setCableBus(tmpCB);
    }
    
    public double func_145833_n() {
        return 900.0;
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        this.getCableBus().removeFromWorld();
    }
    
    public void func_145829_t() {
        super.func_145829_t();
        TickHandler.INSTANCE.addInit(this);
    }
    
    public IGridNode getGridNode(final AEPartLocation dir) {
        return this.getCableBus().getGridNode(dir);
    }
    
    public AECableType getCableConnectionType(final AEPartLocation side) {
        return this.getCableBus().getCableConnectionType(side);
    }
    
    public float getCableConnectionLength(final AECableType cable) {
        return this.getCableBus().getCableConnectionLength(cable);
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        this.getCableBus().removeFromWorld();
    }
    
    @Override
    public void markForUpdate() {
        if (this.field_145850_b == null) {
            return;
        }
        final int newLV = this.getCableBus().getLightValue();
        if (newLV != this.oldLV) {
            this.oldLV = newLV;
            this.field_145850_b.func_175664_x(this.field_174879_c);
        }
        super.markForUpdate();
    }
    
    @Override
    public boolean canBeRotated() {
        return false;
    }
    
    @Override
    public void getDrops(final World w, final BlockPos pos, final List drops) {
        this.getCableBus().getDrops(drops);
    }
    
    @Override
    public void getNoDrops(final World w, final BlockPos pos, final List<ItemStack> drops) {
        this.getCableBus().getNoDrops(drops);
    }
    
    @Override
    public void onReady() {
        super.onReady();
        if (this.getCableBus().isEmpty()) {
            if (this.field_145850_b.func_175625_s(this.field_174879_c) == this) {
                this.field_145850_b.func_175655_b(this.field_174879_c, true);
            }
        }
        else {
            this.getCableBus().addToWorld();
        }
    }
    
    @Override
    public boolean requiresTESR() {
        return this.getCableBus().isRequiresDynamicRender();
    }
    
    public IFacadeContainer getFacadeContainer() {
        return this.getCableBus().getFacadeContainer();
    }
    
    public boolean canAddPart(final ItemStack is, final AEPartLocation side) {
        return this.getCableBus().canAddPart(is, side);
    }
    
    public AEPartLocation addPart(final ItemStack is, final AEPartLocation side, final EntityPlayer player, final EnumHand hand) {
        return this.getCableBus().addPart(is, side, player, hand);
    }
    
    public IPart getPart(final AEPartLocation side) {
        return this.cb.getPart(side);
    }
    
    public IPart getPart(final EnumFacing side) {
        return this.getCableBus().getPart(side);
    }
    
    public void removePart(final AEPartLocation side, final boolean suppressUpdate) {
        this.getCableBus().removePart(side, suppressUpdate);
    }
    
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this);
    }
    
    public AEColor getColor() {
        return this.getCableBus().getColor();
    }
    
    public void clearContainer() {
        this.setCableBus(new CableBusContainer(this));
    }
    
    public boolean isBlocked(final EnumFacing side) {
        return false;
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity e, final boolean visual) {
        return this.getCableBus().getSelectedBoundingBoxesFromPool(false, true, e, visual);
    }
    
    public SelectedPart selectPart(final Vec3d pos) {
        return this.getCableBus().selectPart(pos);
    }
    
    public void markForSave() {
        this.saveChanges();
    }
    
    public void partChanged() {
        this.notifyNeighbors();
    }
    
    public boolean hasRedstone(final AEPartLocation side) {
        return this.getCableBus().hasRedstone(side);
    }
    
    public boolean isEmpty() {
        return this.getCableBus().isEmpty();
    }
    
    public Set<LayerFlags> getLayerFlags() {
        return this.getCableBus().getLayerFlags();
    }
    
    public void cleanup() {
        this.func_145831_w().func_175698_g(this.field_174879_c);
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
        for (final AxisAlignedBB bx : this.getSelectedBoundingBoxesFromPool(w, pos, e, false)) {
            out.add(new AxisAlignedBB(bx.field_72340_a, bx.field_72338_b, bx.field_72339_c, bx.field_72336_d, bx.field_72337_e, bx.field_72334_f));
        }
    }
    
    public void notifyNeighbors() {
        if (this.field_145850_b != null && this.field_145850_b.func_175667_e(this.field_174879_c) && !CableBusContainer.isLoading()) {
            Platform.notifyBlocksOfNeighbors(this.field_145850_b, this.field_174879_c);
        }
    }
    
    public boolean isInWorld() {
        return this.getCableBus().isInWorld();
    }
    
    public boolean recolourBlock(final EnumFacing side, final AEColor colour, final EntityPlayer who) {
        return this.getCableBus().recolourBlock(side, colour, who);
    }
    
    public CableBusContainer getCableBus() {
        return this.cb;
    }
    
    private void setCableBus(final CableBusContainer cb) {
        this.cb = cb;
    }
    
    public boolean hasCapability(final Capability<?> capabilityClass, @Nullable final EnumFacing fromSide) {
        final AEPartLocation partLocation = AEPartLocation.fromFacing(fromSide);
        final IPart part = this.getPart(partLocation);
        final boolean result = part != null && part.hasCapability(capabilityClass);
        return result || super.hasCapability((Capability)capabilityClass, fromSide);
    }
    
    public <T> T getCapability(final Capability<T> capabilityClass, @Nullable final EnumFacing fromSide) {
        final AEPartLocation partLocation = AEPartLocation.fromFacing(fromSide);
        final IPart part = this.getPart(partLocation);
        final T result = (part == null) ? null : part.getCapability(capabilityClass);
        if (result != null) {
            return result;
        }
        return (T)super.getCapability((Capability)capabilityClass, fromSide);
    }
}
