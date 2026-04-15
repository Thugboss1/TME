// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct;

import cofh.core.util.helpers.StringHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;
import cofh.thermaldynamics.duct.attachments.relay.Relay;
import cofh.thermaldynamics.multiblock.IGridTile;
import net.minecraft.world.World;
import cofh.thermaldynamics.util.WorldGridList;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;

public class GridStructural extends MultiBlockGrid<DuctUnitStructural>
{
    public boolean signalsUpToDate;
    public RedstoneControl rs;
    
    public GridStructural(final WorldGridList worldGrid) {
        super(worldGrid);
    }
    
    public GridStructural(final World worldObj) {
        super(worldObj);
    }
    
    @Override
    public boolean canAddBlock(final IGridTile aBlock) {
        return true;
    }
    
    @Override
    public void tickGrid() {
        if (this.rs != null) {
            this.rs.updateLevels();
            final ArrayList<Attachment> signallersOut = this.rs.relaysOut;
            if (signallersOut != null) {
                for (final Attachment output : signallersOut) {
                    output.checkSignal();
                }
            }
        }
        if (this.signalsUpToDate) {
            return;
        }
        this.signalsUpToDate = true;
        if (this.rs == null || this.rs.relaysIn == null) {
            if (this.rs != null) {
                this.rs.relaysOut = null;
            }
            for (final DuctUnitStructural multiBlock : this.nodeSet) {
                multiBlock.addRelays();
            }
            for (final DuctUnitStructural multiBlock : this.idleSet) {
                multiBlock.addRelays();
            }
        }
        if (this.rs == null) {
            return;
        }
        if (this.rs.relaysIn != null) {
            final int[] powered = new int[16];
            for (final Relay signaller : this.rs.relaysIn) {
                final int power = Math.max(powered[signaller.color], signaller.getPowerLevel());
                if (power > 0) {
                    powered[signaller.color] = power;
                }
            }
            for (int i = 0; i < 16; ++i) {
                this.rs.nextRedstoneLevel[i] = powered[i];
            }
            return;
        }
        if (this.rs.relaysOut == null) {
            this.rs = null;
            return;
        }
        this.rs.setNextLevels(0);
    }
    
    public void addSignalInput(final Relay signaller) {
        if (signaller.isInput()) {
            if (this.rs == null) {
                this.rs = new RedstoneControl();
            }
            if (this.rs.relaysIn == null) {
                this.rs.relaysIn = new ArrayList<Relay>();
            }
            this.rs.relaysIn.add(signaller);
        }
    }
    
    public void addSignalOutput(final Attachment attachment) {
        if (this.rs == null) {
            this.rs = new RedstoneControl();
        }
        if (this.rs.relaysOut == null) {
            this.rs.relaysOut = new ArrayList<Attachment>();
        }
        this.rs.relaysOut.add(attachment);
    }
    
    public void resetRelays() {
        if (this.rs != null) {
            this.rs.relaysIn = null;
            this.rs.relaysOut = null;
        }
        this.signalsUpToDate = false;
    }
    
    @Override
    public void onMinorGridChange() {
        this.resetRelays();
    }
    
    @Override
    public void onMajorGridChange() {
        this.resetRelays();
    }
    
    @Override
    public void addInfo(final List<ITextComponent> info, final EntityPlayer player, final boolean debug) {
        if (this.rs != null) {
            for (int i = 0; i < 16; ++i) {
                int r = this.rs.redstoneLevels[i];
                if (this.rs.nextRedstoneLevel[i] != -128) {
                    r = this.rs.nextRedstoneLevel[i];
                }
                if (r > 0) {
                    this.addInfo(info, "redstone", StringHelper.localize("info.thermaldynamics.relay.color." + i) + " - " + r);
                }
            }
        }
        super.addInfo(info, player, debug);
    }
}
