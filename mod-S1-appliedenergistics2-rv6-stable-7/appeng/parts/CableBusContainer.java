// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts;

import net.minecraft.block.state.IBlockState;
import appeng.client.render.cablebus.FacadeRenderState;
import appeng.client.render.cablebus.CableCoreType;
import appeng.parts.networking.PartCable;
import appeng.client.render.cablebus.CableBusRenderState;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import net.minecraft.item.Item;
import appeng.api.parts.PartItemStack;
import io.netty.buffer.ByteBuf;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import appeng.api.networking.IGridHost;
import appeng.api.util.AECableType;
import java.util.Set;
import appeng.util.Platform;
import appeng.api.parts.IFacadePart;
import java.util.Iterator;
import appeng.api.parts.IPartCollisionHelper;
import java.util.List;
import appeng.api.AEApi;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.ArrayList;
import appeng.api.parts.SelectedPart;
import net.minecraft.util.math.Vec3d;
import appeng.api.util.AEColor;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import net.minecraft.util.EnumFacing;
import appeng.api.networking.IGridNode;
import appeng.api.exceptions.FailedConnectionException;
import appeng.core.AELog;
import appeng.me.GridConnection;
import net.minecraft.util.EnumHand;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.implementations.parts.IPartCable;
import appeng.api.parts.IPartItem;
import net.minecraft.item.ItemStack;
import appeng.facade.FacadeContainer;
import appeng.api.parts.IFacadeContainer;
import appeng.api.util.AEPartLocation;
import appeng.api.parts.IPart;
import appeng.api.parts.IPartHost;
import appeng.api.config.YesNo;
import appeng.api.parts.LayerFlags;
import java.util.EnumSet;
import appeng.helpers.AEMultiTile;

public class CableBusContainer extends CableBusStorage implements AEMultiTile, ICableBusContainer
{
    private static final ThreadLocal<Boolean> IS_LOADING;
    private final EnumSet<LayerFlags> myLayerFlags;
    private YesNo hasRedstone;
    private IPartHost tcb;
    private boolean requiresDynamicRender;
    private boolean inWorld;
    
    public CableBusContainer(final IPartHost host) {
        this.myLayerFlags = EnumSet.noneOf(LayerFlags.class);
        this.hasRedstone = YesNo.UNDECIDED;
        this.requiresDynamicRender = false;
        this.inWorld = false;
        this.tcb = host;
    }
    
    public static boolean isLoading() {
        final Boolean is = CableBusContainer.IS_LOADING.get();
        return is != null && is;
    }
    
    public void setHost(final IPartHost host) {
        this.tcb.clearContainer();
        this.tcb = host;
    }
    
    public void rotateLeft() {
        final IPart[] newSides = new IPart[6];
        newSides[AEPartLocation.UP.ordinal()] = this.getSide(AEPartLocation.UP);
        newSides[AEPartLocation.DOWN.ordinal()] = this.getSide(AEPartLocation.DOWN);
        newSides[AEPartLocation.EAST.ordinal()] = this.getSide(AEPartLocation.NORTH);
        newSides[AEPartLocation.SOUTH.ordinal()] = this.getSide(AEPartLocation.EAST);
        newSides[AEPartLocation.WEST.ordinal()] = this.getSide(AEPartLocation.SOUTH);
        newSides[AEPartLocation.NORTH.ordinal()] = this.getSide(AEPartLocation.WEST);
        for (final AEPartLocation dir : AEPartLocation.SIDE_LOCATIONS) {
            this.setSide(dir, newSides[dir.ordinal()]);
        }
        this.getFacadeContainer().rotateLeft();
    }
    
    @Override
    public IFacadeContainer getFacadeContainer() {
        return new FacadeContainer(this);
    }
    
    @Override
    public boolean canAddPart(ItemStack is, final AEPartLocation side) {
        if (PartPlacement.isFacade(is, side) != null) {
            return true;
        }
        if (is.func_77973_b() instanceof IPartItem) {
            final IPartItem bi = (IPartItem)is.func_77973_b();
            is = is.func_77946_l();
            is.func_190920_e(1);
            final IPart bp = bi.createPartFromItemStack(is);
            if (bp != null) {
                if (bp instanceof IPartCable) {
                    boolean canPlace = true;
                    for (final AEPartLocation d : AEPartLocation.SIDE_LOCATIONS) {
                        if (this.getPart(d) != null && !this.getPart(d).canBePlacedOn(((IPartCable)bp).supportsBuses())) {
                            canPlace = false;
                        }
                    }
                    return canPlace && this.getPart(AEPartLocation.INTERNAL) == null;
                }
                if (!(bp instanceof IPartCable) && side != AEPartLocation.INTERNAL) {
                    final IPart cable = this.getPart(AEPartLocation.INTERNAL);
                    return (cable == null || bp.canBePlacedOn(((IPartCable)cable).supportsBuses())) && this.getPart(side) == null;
                }
            }
        }
        return false;
    }
    
    @Override
    public AEPartLocation addPart(ItemStack is, final AEPartLocation side, @Nullable final EntityPlayer player, @Nullable final EnumHand hand) {
        if (this.canAddPart(is, side) && is.func_77973_b() instanceof IPartItem) {
            final IPartItem bi = (IPartItem)is.func_77973_b();
            is = is.func_77946_l();
            is.func_190920_e(1);
            final IPart bp = bi.createPartFromItemStack(is);
            if (bp instanceof IPartCable) {
                boolean canPlace = true;
                for (final AEPartLocation d : AEPartLocation.SIDE_LOCATIONS) {
                    if (this.getPart(d) != null && !this.getPart(d).canBePlacedOn(((IPartCable)bp).supportsBuses())) {
                        canPlace = false;
                    }
                }
                if (!canPlace) {
                    return null;
                }
                if (this.getPart(AEPartLocation.INTERNAL) != null) {
                    return null;
                }
                this.setCenter((IPartCable)bp);
                bp.setPartHostInfo(AEPartLocation.INTERNAL, this, this.tcb.getTile());
                if (player != null) {
                    bp.onPlacement(player, hand, is, side);
                }
                if (this.inWorld) {
                    bp.addToWorld();
                }
                final IGridNode cn = this.getCenter().getGridNode();
                if (cn != null) {
                    for (final AEPartLocation ins : AEPartLocation.SIDE_LOCATIONS) {
                        final IPart sbp = this.getPart(ins);
                        if (sbp != null) {
                            final IGridNode sn = sbp.getGridNode();
                            if (sn != null) {
                                try {
                                    GridConnection.create(cn, sn, AEPartLocation.INTERNAL);
                                }
                                catch (final FailedConnectionException e) {
                                    AELog.debug(e);
                                    bp.removeFromWorld();
                                    this.setCenter(null);
                                    return null;
                                }
                            }
                        }
                    }
                }
                this.updateConnections();
                this.markForUpdate();
                this.markForSave();
                this.partChanged();
                return AEPartLocation.INTERNAL;
            }
            else if (bp != null && !(bp instanceof IPartCable) && side != AEPartLocation.INTERNAL) {
                final IPart cable = this.getPart(AEPartLocation.INTERNAL);
                if (cable != null && !bp.canBePlacedOn(((IPartCable)cable).supportsBuses())) {
                    return null;
                }
                this.setSide(side, bp);
                bp.setPartHostInfo(side, this, this.getTile());
                if (player != null) {
                    bp.onPlacement(player, hand, is, side);
                }
                if (this.inWorld) {
                    bp.addToWorld();
                }
                if (this.getCenter() != null) {
                    final IGridNode cn = this.getCenter().getGridNode();
                    final IGridNode sn2 = bp.getGridNode();
                    if (cn != null && sn2 != null) {
                        try {
                            GridConnection.create(cn, sn2, AEPartLocation.INTERNAL);
                        }
                        catch (final FailedConnectionException e2) {
                            AELog.debug(e2);
                            bp.removeFromWorld();
                            this.setSide(side, null);
                            return null;
                        }
                    }
                }
                this.updateDynamicRender();
                this.updateConnections();
                this.markForUpdate();
                this.markForSave();
                this.partChanged();
                return side;
            }
        }
        return null;
    }
    
    @Override
    public IPart getPart(final AEPartLocation partLocation) {
        if (partLocation == AEPartLocation.INTERNAL) {
            return this.getCenter();
        }
        return this.getSide(partLocation);
    }
    
    @Override
    public IPart getPart(final EnumFacing side) {
        return this.getSide(AEPartLocation.fromFacing(side));
    }
    
    @Override
    public void removePart(final AEPartLocation side, final boolean suppressUpdate) {
        if (side == AEPartLocation.INTERNAL) {
            if (this.getCenter() != null) {
                this.getCenter().removeFromWorld();
            }
            this.setCenter(null);
        }
        else {
            if (this.getSide(side) != null) {
                this.getSide(side).removeFromWorld();
            }
            this.setSide(side, null);
        }
        if (!suppressUpdate) {
            this.updateDynamicRender();
            this.updateConnections();
            this.markForUpdate();
            this.markForSave();
            this.partChanged();
        }
    }
    
    @Override
    public void markForUpdate() {
        this.tcb.markForUpdate();
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return this.tcb.getLocation();
    }
    
    @Override
    public TileEntity getTile() {
        return this.tcb.getTile();
    }
    
    @Override
    public AEColor getColor() {
        if (this.getCenter() != null) {
            final IPartCable c = this.getCenter();
            return c.getCableColor();
        }
        return AEColor.TRANSPARENT;
    }
    
    @Override
    public void clearContainer() {
        throw new UnsupportedOperationException("Now that is silly!");
    }
    
    @Override
    public boolean isBlocked(final EnumFacing side) {
        return this.tcb.isBlocked(side);
    }
    
    @Override
    public SelectedPart selectPart(final Vec3d pos) {
        for (final AEPartLocation side : AEPartLocation.values()) {
            final IPart p = this.getPart(side);
            if (p != null) {
                final List<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>();
                final IPartCollisionHelper bch = new BusCollisionHelper(boxes, side, null, true);
                p.getBoxes(bch);
                for (AxisAlignedBB bb : boxes) {
                    bb = bb.func_72314_b(0.002, 0.002, 0.002);
                    if (bb.func_72318_a(pos)) {
                        return new SelectedPart(p, side);
                    }
                }
            }
        }
        if (AEApi.instance().partHelper().getCableRenderMode().opaqueFacades) {
            final IFacadeContainer fc = this.getFacadeContainer();
            for (final AEPartLocation side2 : AEPartLocation.SIDE_LOCATIONS) {
                final IFacadePart p2 = fc.getFacade(side2);
                if (p2 != null) {
                    final List<AxisAlignedBB> boxes2 = new ArrayList<AxisAlignedBB>();
                    final IPartCollisionHelper bch2 = new BusCollisionHelper(boxes2, side2, null, true);
                    p2.getBoxes(bch2, null);
                    for (AxisAlignedBB bb2 : boxes2) {
                        bb2 = bb2.func_72314_b(0.01, 0.01, 0.01);
                        if (bb2.func_72318_a(pos)) {
                            return new SelectedPart(p2, side2);
                        }
                    }
                }
            }
        }
        return new SelectedPart();
    }
    
    @Override
    public void markForSave() {
        this.tcb.markForSave();
    }
    
    @Override
    public void partChanged() {
        if (this.getCenter() == null) {
            final List<ItemStack> facades = new ArrayList<ItemStack>();
            final IFacadeContainer fc = this.getFacadeContainer();
            for (final AEPartLocation d : AEPartLocation.SIDE_LOCATIONS) {
                final IFacadePart fp = fc.getFacade(d);
                if (fp != null) {
                    facades.add(fp.getItemStack());
                    fc.removeFacade(this.tcb, d);
                }
            }
            if (!facades.isEmpty()) {
                final TileEntity te = this.tcb.getTile();
                Platform.spawnDrops(te.func_145831_w(), te.func_174877_v(), facades);
            }
        }
        this.tcb.partChanged();
    }
    
    @Override
    public boolean hasRedstone(final AEPartLocation side) {
        if (this.hasRedstone == YesNo.UNDECIDED) {
            this.updateRedstone();
        }
        return this.hasRedstone == YesNo.YES;
    }
    
    @Override
    public boolean isEmpty() {
        final IFacadeContainer fc = this.getFacadeContainer();
        for (final AEPartLocation s : AEPartLocation.values()) {
            final IPart part = this.getPart(s);
            if (part != null) {
                return false;
            }
            if (s != AEPartLocation.INTERNAL) {
                final IFacadePart fp = fc.getFacade(s);
                if (fp != null) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public Set<LayerFlags> getLayerFlags() {
        return this.myLayerFlags;
    }
    
    @Override
    public void cleanup() {
        this.tcb.cleanup();
    }
    
    @Override
    public void notifyNeighbors() {
        this.tcb.notifyNeighbors();
    }
    
    @Override
    public boolean isInWorld() {
        return this.inWorld;
    }
    
    private void updateRedstone() {
        final TileEntity te = this.getTile();
        this.hasRedstone = ((te.func_145831_w().func_175687_A(te.func_174877_v()) != 0) ? YesNo.YES : YesNo.NO);
    }
    
    private void updateDynamicRender() {
        this.requiresDynamicRender = false;
        for (final AEPartLocation s : AEPartLocation.SIDE_LOCATIONS) {
            final IPart p = this.getPart(s);
            if (p != null) {
                this.setRequiresDynamicRender(this.isRequiresDynamicRender() || p.requireDynamicRender());
            }
        }
    }
    
    public void updateConnections() {
        if (this.getCenter() != null) {
            final EnumSet<EnumFacing> sides = EnumSet.allOf(EnumFacing.class);
            for (final EnumFacing s : EnumFacing.field_82609_l) {
                if (this.getPart(s) != null || this.isBlocked(s)) {
                    sides.remove(s);
                }
            }
            this.getCenter().setValidSides(sides);
            final IGridNode n = this.getCenter().getGridNode();
            if (n != null) {
                n.updateState();
            }
        }
    }
    
    public void addToWorld() {
        if (this.inWorld) {
            return;
        }
        this.inWorld = true;
        CableBusContainer.IS_LOADING.set(true);
        final TileEntity te = this.getTile();
        for (int x = 6; x >= 0; --x) {
            final AEPartLocation s = AEPartLocation.fromOrdinal(x);
            final IPart part = this.getPart(s);
            if (part != null) {
                part.setPartHostInfo(s, this, te);
                part.addToWorld();
                if (s != AEPartLocation.INTERNAL) {
                    final IGridNode sn = part.getGridNode();
                    if (sn != null) {
                        final IPart center = this.getPart(AEPartLocation.INTERNAL);
                        if (center != null) {
                            final IGridNode cn = center.getGridNode();
                            if (cn != null) {
                                try {
                                    AEApi.instance().grid().createGridConnection(cn, sn);
                                }
                                catch (final FailedConnectionException e) {
                                    AELog.debug(e);
                                }
                            }
                        }
                    }
                }
            }
        }
        this.partChanged();
        CableBusContainer.IS_LOADING.set(false);
    }
    
    public void removeFromWorld() {
        if (!this.inWorld) {
            return;
        }
        this.inWorld = false;
        for (final AEPartLocation s : AEPartLocation.values()) {
            final IPart part = this.getPart(s);
            if (part != null) {
                part.removeFromWorld();
            }
        }
        this.partChanged();
    }
    
    @Override
    public IGridNode getGridNode(final AEPartLocation side) {
        final IPart part = this.getPart(side);
        if (part != null) {
            final IGridNode n = part.getExternalFacingNode();
            if (n != null) {
                return n;
            }
        }
        if (this.getCenter() != null) {
            return this.getCenter().getGridNode();
        }
        return null;
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        final IPart part = this.getPart(dir);
        if (part instanceof IGridHost) {
            final AECableType t = ((IGridHost)part).getCableConnectionType(dir);
            if (t != null && t != AECableType.NONE) {
                return t;
            }
        }
        if (this.getCenter() != null) {
            final IPartCable c = this.getCenter();
            return c.getCableConnectionType();
        }
        return AECableType.NONE;
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return (this.getPart(AEPartLocation.INTERNAL) instanceof IPartCable) ? this.getPart(AEPartLocation.INTERNAL).getCableConnectionLength(cable) : -1.0f;
    }
    
    @Override
    public void securityBreak() {
        for (final AEPartLocation d : AEPartLocation.values()) {
            final IPart p = this.getPart(d);
            if (p instanceof IGridHost) {
                ((IGridHost)p).securityBreak();
            }
        }
    }
    
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final boolean ignoreConnections, final boolean includeFacades, final Entity e, final boolean visual) {
        final List<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>();
        final IFacadeContainer fc = this.getFacadeContainer();
        for (final AEPartLocation s : AEPartLocation.values()) {
            final IPartCollisionHelper bch = new BusCollisionHelper(boxes, s, e, visual);
            final IPart part = this.getPart(s);
            if (part != null) {
                if (ignoreConnections && part instanceof IPartCable) {
                    bch.addBox(6.0, 6.0, 6.0, 10.0, 10.0, 10.0);
                }
                else {
                    part.getBoxes(bch);
                }
            }
            if ((AEApi.instance().partHelper().getCableRenderMode().opaqueFacades || !visual) && includeFacades && s != null && s != AEPartLocation.INTERNAL) {
                final IFacadePart fp = fc.getFacade(s);
                if (fp != null) {
                    fp.getBoxes(bch, e);
                }
            }
        }
        return boxes;
    }
    
    @Override
    public int isProvidingStrongPower(final EnumFacing side) {
        final IPart part = this.getPart(side);
        return (part != null) ? part.isProvidingStrongPower() : 0;
    }
    
    @Override
    public int isProvidingWeakPower(final EnumFacing side) {
        final IPart part = this.getPart(side);
        return (part != null) ? part.isProvidingWeakPower() : 0;
    }
    
    @Override
    public boolean canConnectRedstone(final EnumSet<EnumFacing> enumSet) {
        for (final EnumFacing dir : enumSet) {
            final IPart part = this.getPart(dir);
            if (part != null && part.canConnectRedstone()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onEntityCollision(final Entity entity) {
        for (final AEPartLocation s : AEPartLocation.values()) {
            final IPart part = this.getPart(s);
            if (part != null) {
                part.onEntityCollision(entity);
            }
        }
    }
    
    @Override
    public boolean activate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        final SelectedPart p = this.selectPart(pos);
        return p != null && p.part != null && ((player.func_70093_af() && p.part.onShiftActivate(player, hand, pos)) || p.part.onActivate(player, hand, pos));
    }
    
    @Override
    public boolean clicked(final EntityPlayer player, final EnumHand hand, final Vec3d hitVec) {
        final SelectedPart p = this.selectPart(hitVec);
        if (p == null || p.part == null) {
            return false;
        }
        if (player.func_70093_af()) {
            return p.part.onShiftClicked(player, hand, hitVec);
        }
        return p.part.onClicked(player, hand, hitVec);
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        this.hasRedstone = YesNo.UNDECIDED;
        for (final AEPartLocation s : AEPartLocation.values()) {
            final IPart part = this.getPart(s);
            if (part != null) {
                part.onNeighborChanged(w, pos, neighbor);
            }
        }
    }
    
    @Override
    public boolean isSolidOnSide(final EnumFacing side) {
        if (side == null) {
            return false;
        }
        final IFacadePart fp = this.getFacadeContainer().getFacade(AEPartLocation.fromFacing(side));
        if (fp != null) {
            return true;
        }
        final IPart part = this.getPart(side);
        return part != null && part.isSolid();
    }
    
    @Override
    public boolean isLadder(final EntityLivingBase entity) {
        for (final AEPartLocation side : AEPartLocation.values()) {
            final IPart p = this.getPart(side);
            if (p != null && p.isLadder(entity)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void randomDisplayTick(final World world, final BlockPos pos, final Random r) {
        for (final AEPartLocation side : AEPartLocation.values()) {
            final IPart p = this.getPart(side);
            if (p != null) {
                p.randomDisplayTick(world, pos, r);
            }
        }
    }
    
    @Override
    public int getLightValue() {
        int light = 0;
        for (final AEPartLocation d : AEPartLocation.values()) {
            final IPart p = this.getPart(d);
            if (p != null) {
                light = Math.max(p.getLightLevel(), light);
            }
        }
        return light;
    }
    
    public void writeToStream(final ByteBuf data) throws IOException {
        int sides = 0;
        for (int x = 0; x < 7; ++x) {
            final IPart p = this.getPart(AEPartLocation.fromOrdinal(x));
            if (p != null) {
                sides |= 1 << x;
            }
        }
        data.writeByte((int)(byte)sides);
        for (int x = 0; x < 7; ++x) {
            final IPart p = this.getPart(AEPartLocation.fromOrdinal(x));
            if (p != null) {
                final ItemStack is = p.getItemStack(PartItemStack.NETWORK);
                data.writeShort(Item.func_150891_b(is.func_77973_b()));
                data.writeShort(is.func_77952_i());
                p.writeToStream(data);
            }
        }
        this.getFacadeContainer().writeToStream(data);
    }
    
    public boolean readFromStream(final ByteBuf data) throws IOException {
        final byte sides = data.readByte();
        boolean updateBlock = false;
        for (int x = 0; x < 7; ++x) {
            AEPartLocation side = AEPartLocation.fromOrdinal(x);
            if ((sides & 1 << x) == 1 << x) {
                IPart p = this.getPart(side);
                final short itemID = data.readShort();
                final short dmgValue = data.readShort();
                final Item myItem = Item.func_150899_d((int)itemID);
                final ItemStack current = (p != null) ? p.getItemStack(PartItemStack.NETWORK) : null;
                if (current != null && current.func_77973_b() == myItem && current.func_77952_i() == dmgValue) {
                    if (p.readFromStream(data)) {
                        updateBlock = true;
                    }
                }
                else {
                    this.removePart(side, false);
                    side = this.addPart(new ItemStack(myItem, 1, (int)dmgValue), side, null, null);
                    if (side == null) {
                        throw new IllegalStateException("Invalid Stream For CableBus Container.");
                    }
                    p = this.getPart(side);
                    p.readFromStream(data);
                }
            }
            else if (this.getPart(side) != null) {
                this.removePart(side, false);
            }
        }
        return this.getFacadeContainer().readFromStream(data) || updateBlock;
    }
    
    public void writeToNBT(final NBTTagCompound data) {
        data.func_74768_a("hasRedstone", this.hasRedstone.ordinal());
        final IFacadeContainer fc = this.getFacadeContainer();
        for (final AEPartLocation s : AEPartLocation.values()) {
            fc.writeToNBT(data);
            final IPart part = this.getPart(s);
            if (part != null) {
                final NBTTagCompound def = new NBTTagCompound();
                part.getItemStack(PartItemStack.WORLD).func_77955_b(def);
                final NBTTagCompound extra = new NBTTagCompound();
                part.writeToNBT(extra);
                data.func_74782_a("def:" + this.getSide(part).ordinal(), (NBTBase)def);
                data.func_74782_a("extra:" + this.getSide(part).ordinal(), (NBTBase)extra);
            }
        }
    }
    
    private AEPartLocation getSide(final IPart part) {
        if (this.getCenter() == part) {
            return AEPartLocation.INTERNAL;
        }
        for (final AEPartLocation side : AEPartLocation.SIDE_LOCATIONS) {
            if (this.getSide(side) == part) {
                return side;
            }
        }
        throw new IllegalStateException("Uhh Bad Part (" + part + ") on Side.");
    }
    
    public void readFromNBT(final NBTTagCompound data) {
        if (data.func_74764_b("hasRedstone")) {
            this.hasRedstone = YesNo.values()[data.func_74762_e("hasRedstone")];
        }
        for (int x = 0; x < 7; ++x) {
            AEPartLocation side = AEPartLocation.fromOrdinal(x);
            final NBTTagCompound def = data.func_74775_l("def:" + side.ordinal());
            final NBTTagCompound extra = data.func_74775_l("extra:" + side.ordinal());
            if (def != null && extra != null) {
                IPart p = this.getPart(side);
                final ItemStack iss = new ItemStack(def);
                if (!iss.func_190926_b()) {
                    final ItemStack current = (p == null) ? ItemStack.field_190927_a : p.getItemStack(PartItemStack.WORLD);
                    if (Platform.itemComparisons().isEqualItemType(iss, current)) {
                        p.readFromNBT(extra);
                    }
                    else {
                        this.removePart(side, true);
                        side = this.addPart(iss, side, null, null);
                        if (side != null) {
                            p = this.getPart(side);
                            p.readFromNBT(extra);
                        }
                        else {
                            AELog.warn("Invalid NBT For CableBus Container: " + iss.func_77973_b().getClass().getName() + " is not a valid part; it was ignored.", new Object[0]);
                        }
                    }
                }
            }
            else {
                this.removePart(side, false);
            }
        }
        this.getFacadeContainer().readFromNBT(data);
    }
    
    public List<ItemStack> getDrops(final List<ItemStack> drops) {
        for (final AEPartLocation s : AEPartLocation.values()) {
            final IPart part = this.getPart(s);
            if (part != null) {
                drops.add(part.getItemStack(PartItemStack.BREAK));
                part.getDrops(drops, false);
            }
            if (s != AEPartLocation.INTERNAL) {
                final IFacadePart fp = this.getFacadeContainer().getFacade(s);
                if (fp != null) {
                    drops.add(fp.getItemStack());
                }
            }
        }
        return drops;
    }
    
    public List<ItemStack> getNoDrops(final List<ItemStack> drops) {
        for (final AEPartLocation s : AEPartLocation.values()) {
            final IPart part = this.getPart(s);
            if (part != null) {
                part.getDrops(drops, false);
            }
        }
        return drops;
    }
    
    @Override
    public boolean recolourBlock(final EnumFacing side, final AEColor colour, final EntityPlayer who) {
        final IPart cable = this.getPart(AEPartLocation.INTERNAL);
        if (cable != null) {
            final IPartCable pc = (IPartCable)cable;
            return pc.changeColor(colour, who);
        }
        return false;
    }
    
    public boolean isRequiresDynamicRender() {
        return this.requiresDynamicRender;
    }
    
    private void setRequiresDynamicRender(final boolean requiresDynamicRender) {
        this.requiresDynamicRender = requiresDynamicRender;
    }
    
    @Override
    public CableBusRenderState getRenderState() {
        final PartCable cable = (PartCable)this.getCenter();
        final CableBusRenderState renderState = new CableBusRenderState();
        if (cable != null) {
            renderState.setCableColor(cable.getCableColor());
            renderState.setCableType(cable.getCableConnectionType());
            renderState.setCoreType(CableCoreType.fromCableType(cable.getCableConnectionType()));
            for (final EnumFacing facing : EnumFacing.values()) {
                if (cable.isConnected(facing)) {
                    AECableType connectionType = cable.getCableConnectionType();
                    final BlockPos adjacentPos = this.getTile().func_174877_v().func_177972_a(facing);
                    final TileEntity adjacentTe = this.getTile().func_145831_w().func_175625_s(adjacentPos);
                    if (adjacentTe instanceof IGridHost) {
                        final IGridHost gridHost = (IGridHost)adjacentTe;
                        final AECableType adjacentType = gridHost.getCableConnectionType(AEPartLocation.fromFacing(facing.func_176734_d()));
                        connectionType = AECableType.min(connectionType, adjacentType);
                    }
                    if (adjacentTe instanceof IPartHost) {
                        renderState.getCableBusAdjacent().add(facing);
                    }
                    renderState.getConnectionTypes().put(facing, connectionType);
                }
            }
            for (final EnumFacing facing : EnumFacing.values()) {
                final int channels = cable.getCableConnectionType().isSmart() ? cable.getChannelsOnSide(facing) : 0;
                renderState.getChannelsOnSide().put(facing, channels);
            }
        }
        for (final EnumFacing facing : EnumFacing.values()) {
            final FacadeRenderState facadeState = this.getFacadeRenderState(facing);
            if (facadeState != null) {
                renderState.getFacades().put(facing, facadeState);
            }
            final IPart part = this.getPart(facing);
            if (part != null) {
                renderState.getPartFlags().put(facing, part.getRenderFlag());
                final AEPartLocation loc = AEPartLocation.fromFacing(facing);
                final IPartCollisionHelper bch = new BusCollisionHelper(renderState.getBoundingBoxes(), loc, null, true);
                part.getBoxes(bch);
                if (part instanceof IGridHost) {
                    final IGridHost gridHost2 = (IGridHost)part;
                    final AECableType desiredType = gridHost2.getCableConnectionType(AEPartLocation.INTERNAL);
                    if (renderState.getCoreType() == CableCoreType.GLASS && (desiredType == AECableType.SMART || desiredType == AECableType.COVERED)) {
                        renderState.setCoreType(CableCoreType.COVERED);
                    }
                    final int length = (int)part.getCableConnectionLength(null);
                    if (length > 0 && length <= 8) {
                        renderState.getAttachmentConnections().put(facing, length);
                    }
                }
                renderState.getAttachments().put(facing, part.getStaticModels());
            }
        }
        return renderState;
    }
    
    private FacadeRenderState getFacadeRenderState(final EnumFacing side) {
        final IFacadePart facade = this.getFacade(side.ordinal());
        if (facade != null) {
            final ItemStack textureItem = facade.getTextureItem();
            final IBlockState blockState = facade.getBlockState();
            if (blockState != null && textureItem != null) {
                return new FacadeRenderState(blockState, !facade.getBlockState().func_185914_p());
            }
        }
        return null;
    }
    
    static {
        IS_LOADING = new ThreadLocal<Boolean>();
    }
}
