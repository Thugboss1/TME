// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct;

import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import cofh.thermaldynamics.duct.attachments.relay.Relay;
import cofh.thermaldynamics.block.BlockDuct;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.tiles.TileStructuralDuct;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import javax.annotation.Nullable;
import cofh.thermaldynamics.duct.tiles.DuctUnit;

public class DuctUnitStructural extends DuctUnit<DuctUnitStructural, GridStructural, Void>
{
    private static final Void[] VOIDS;
    @Nullable
    private final DuctUnit mainDuct;
    
    public DuctUnitStructural(final TileGrid parent, @Nonnull final DuctUnit mainDuct) {
        super(parent, mainDuct.getDuctType());
        this.mainDuct = mainDuct;
    }
    
    public DuctUnitStructural(final TileStructuralDuct parent, final Duct duct) {
        super(parent, duct);
        this.mainDuct = null;
    }
    
    @Override
    protected Void[] createTileCache() {
        return DuctUnitStructural.VOIDS;
    }
    
    @Override
    protected DuctUnitStructural[] createDuctCache() {
        return new DuctUnitStructural[6];
    }
    
    @Nonnull
    @Override
    public DuctToken<DuctUnitStructural, GridStructural, Void> getToken() {
        return DuctToken.STRUCTURAL;
    }
    
    @Override
    public GridStructural createGrid() {
        return new GridStructural(this.world());
    }
    
    @Override
    public Void cacheTile(@Nonnull final TileEntity tile, final byte side) {
        return null;
    }
    
    @Override
    public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitStructural, GridStructural, Void> adjDuct, final byte side, final byte oppositeSide) {
        if (this.mainDuct == null) {
            return true;
        }
        final DuctUnit otherMainDuct = adjDuct.cast().mainDuct;
        return otherMainDuct == null || (this.mainDuct.getToken() == otherMainDuct.getToken() && this.mainDuct.canConnectToOtherDuct(otherMainDuct, side, oppositeSide));
    }
    
    @Nonnull
    @Override
    protected BlockDuct.ConnectionType getConnectionTypeDuct(final DuctUnitStructural duct, final int side) {
        return BlockDuct.ConnectionType.STRUCTURE_CLEAN;
    }
    
    public void addRelays() {
        if (this.parent.attachmentData != null && this.grid != null) {
            for (final Attachment attachment : this.parent.attachmentData.attachments) {
                if (attachment != null) {
                    if (attachment.getId().equals((Object)AttachmentRegistry.RELAY)) {
                        final Relay signaller = (Relay)attachment;
                        if (signaller.isInput()) {
                            ((GridStructural)this.grid).addSignalInput(signaller);
                        }
                        else {
                            ((GridStructural)this.grid).addSignalOutput(attachment);
                        }
                    }
                    else if (attachment.respondsToSignalum()) {
                        ((GridStructural)this.grid).addSignalOutput(attachment);
                    }
                }
            }
        }
    }
    
    static {
        VOIDS = new Void[6];
    }
}
