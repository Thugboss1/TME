// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import java.util.Objects;
import java.util.ArrayList;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.lang.ref.WeakReference;
import appeng.api.parts.IPartModel;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import java.util.EnumMap;
import appeng.api.util.AEColor;
import appeng.api.util.AECableType;

public class CableBusRenderState
{
    private AECableType cableType;
    private CableCoreType coreType;
    private AEColor cableColor;
    private EnumMap<EnumFacing, AECableType> connectionTypes;
    private EnumSet<EnumFacing> cableBusAdjacent;
    private EnumMap<EnumFacing, Integer> channelsOnSide;
    private EnumMap<EnumFacing, IPartModel> attachments;
    private EnumMap<EnumFacing, Integer> attachmentConnections;
    private EnumMap<EnumFacing, FacadeRenderState> facades;
    private WeakReference<IBlockAccess> world;
    private BlockPos pos;
    private List<AxisAlignedBB> boundingBoxes;
    private EnumMap<EnumFacing, Long> partFlags;
    
    public CableBusRenderState() {
        this.cableType = AECableType.NONE;
        this.cableColor = AEColor.TRANSPARENT;
        this.connectionTypes = new EnumMap<EnumFacing, AECableType>(EnumFacing.class);
        this.cableBusAdjacent = EnumSet.noneOf(EnumFacing.class);
        this.channelsOnSide = new EnumMap<EnumFacing, Integer>(EnumFacing.class);
        this.attachments = new EnumMap<EnumFacing, IPartModel>(EnumFacing.class);
        this.attachmentConnections = new EnumMap<EnumFacing, Integer>(EnumFacing.class);
        this.facades = new EnumMap<EnumFacing, FacadeRenderState>(EnumFacing.class);
        this.boundingBoxes = new ArrayList<AxisAlignedBB>();
        this.partFlags = new EnumMap<EnumFacing, Long>(EnumFacing.class);
    }
    
    public CableCoreType getCoreType() {
        return this.coreType;
    }
    
    public void setCoreType(final CableCoreType coreType) {
        this.coreType = coreType;
    }
    
    public AECableType getCableType() {
        return this.cableType;
    }
    
    public void setCableType(final AECableType cableType) {
        this.cableType = cableType;
    }
    
    public AEColor getCableColor() {
        return this.cableColor;
    }
    
    public void setCableColor(final AEColor cableColor) {
        this.cableColor = cableColor;
    }
    
    public EnumMap<EnumFacing, Integer> getChannelsOnSide() {
        return this.channelsOnSide;
    }
    
    public EnumMap<EnumFacing, AECableType> getConnectionTypes() {
        return this.connectionTypes;
    }
    
    public void setConnectionTypes(final EnumMap<EnumFacing, AECableType> connectionTypes) {
        this.connectionTypes = connectionTypes;
    }
    
    public void setChannelsOnSide(final EnumMap<EnumFacing, Integer> channelsOnSide) {
        this.channelsOnSide = channelsOnSide;
    }
    
    public EnumSet<EnumFacing> getCableBusAdjacent() {
        return this.cableBusAdjacent;
    }
    
    public void setCableBusAdjacent(final EnumSet<EnumFacing> cableBusAdjacent) {
        this.cableBusAdjacent = cableBusAdjacent;
    }
    
    public EnumMap<EnumFacing, IPartModel> getAttachments() {
        return this.attachments;
    }
    
    public EnumMap<EnumFacing, Integer> getAttachmentConnections() {
        return this.attachmentConnections;
    }
    
    public EnumMap<EnumFacing, FacadeRenderState> getFacades() {
        return this.facades;
    }
    
    public IBlockAccess getWorld() {
        return this.world.get();
    }
    
    public void setWorld(final IBlockAccess world) {
        this.world = new WeakReference<IBlockAccess>(world);
    }
    
    public BlockPos getPos() {
        return this.pos;
    }
    
    public void setPos(final BlockPos pos) {
        this.pos = pos;
    }
    
    public List<AxisAlignedBB> getBoundingBoxes() {
        return this.boundingBoxes;
    }
    
    public EnumMap<EnumFacing, Long> getPartFlags() {
        return this.partFlags;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + ((this.attachmentConnections == null) ? 0 : this.attachmentConnections.hashCode());
        result = 31 * result + ((this.cableBusAdjacent == null) ? 0 : this.cableBusAdjacent.hashCode());
        result = 31 * result + ((this.cableColor == null) ? 0 : this.cableColor.hashCode());
        result = 31 * result + ((this.cableType == null) ? 0 : this.cableType.hashCode());
        result = 31 * result + ((this.channelsOnSide == null) ? 0 : this.channelsOnSide.hashCode());
        result = 31 * result + ((this.connectionTypes == null) ? 0 : this.connectionTypes.hashCode());
        result = 31 * result + ((this.coreType == null) ? 0 : this.coreType.hashCode());
        result = 31 * result + ((this.partFlags == null) ? 0 : this.partFlags.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final CableBusRenderState other = (CableBusRenderState)obj;
        return this.cableColor == other.cableColor && this.cableType == other.cableType && this.coreType == other.coreType && Objects.equals(this.attachmentConnections, other.attachmentConnections) && Objects.equals(this.cableBusAdjacent, other.cableBusAdjacent) && Objects.equals(this.channelsOnSide, other.channelsOnSide) && Objects.equals(this.connectionTypes, other.connectionTypes) && Objects.equals(this.partFlags, other.partFlags);
    }
}
