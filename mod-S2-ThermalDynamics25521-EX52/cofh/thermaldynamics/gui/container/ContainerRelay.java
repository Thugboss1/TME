// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.container;

import cofh.thermaldynamics.duct.tiles.DuctUnit;
import java.util.Iterator;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import cofh.thermaldynamics.duct.GridStructural;
import cofh.thermaldynamics.duct.Attachment;
import cofh.thermaldynamics.duct.attachments.relay.Relay;

public class ContainerRelay extends ContainerAttachmentBase
{
    private final Relay relay;
    public int relayPower;
    public int gridPower;
    
    public ContainerRelay(final Relay relay) {
        super(relay);
        this.relayPower = 0;
        this.gridPower = 0;
        this.relay = relay;
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final int prevRelay = this.relayPower;
        final int prevGrid = this.gridPower;
        this.relayPower = this.relay.getPowerLevel();
        final GridStructural grid = ((DuctUnit<T, GridStructural, C>)this.relay.structureUnit).getGrid();
        if (grid != null && grid.rs != null) {
            if (grid.rs.nextRedstoneLevel[this.relay.color] == -128) {
                this.gridPower = grid.rs.redstoneLevels[this.relay.color];
            }
            else {
                this.gridPower = grid.rs.nextRedstoneLevel[this.relay.color];
            }
        }
        else {
            this.gridPower = 0;
        }
        if (this.relayPower == prevRelay && this.gridPower == prevGrid) {
            return;
        }
        for (final IContainerListener listener : this.field_75149_d) {
            if (this.gridPower != prevGrid) {
                listener.func_71112_a((Container)this, 0, this.gridPower);
            }
            if (this.relayPower != prevRelay) {
                listener.func_71112_a((Container)this, 1, this.relayPower);
            }
        }
    }
    
    @Override
    public void func_75137_b(final int i, final int j) {
        if (i == 0) {
            this.gridPower = j;
        }
        if (i == 1) {
            this.relayPower = j;
        }
    }
}
