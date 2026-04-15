// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.replicator;

import scala.Function0;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.gui.GuiProvider$class;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.bdew.lib.machine.PoweredMachine;
import net.bdew.lib.machine.PoweredMachine$class;
import net.bdew.lib.machine.ProcessorMachine$class;
import scala.runtime.BoxedUnit;
import net.bdew.lib.machine.ProcessorMachine;
import net.bdew.lib.gui.GuiProvider;
import net.bdew.lib.machine.Machine;

public final class MachineReplicator$ extends Machine<BlockReplicator$> implements GuiProvider, ProcessorMachine
{
    public static final MachineReplicator$ MODULE$;
    private int dnaTankSize;
    private int proteinTankSize;
    private int dnaPerItem;
    private int proteinPerItem;
    private boolean makePristineBees;
    private final float mjPerItem;
    private final float powerUseRate;
    private final float maxReceivedEnergy;
    private final float activationEnergy;
    private final float maxStoredEnergy;
    private volatile int bitmap$0;
    
    static {
        new MachineReplicator$();
    }
    
    private int dnaTankSize$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x1) == 0x0) {
                this.dnaTankSize = this.tuning().getInt("DNATankSize");
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.dnaTankSize;
        }
    }
    
    private int proteinTankSize$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x2) == 0x0) {
                this.proteinTankSize = this.tuning().getInt("ProteinTankSize");
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.proteinTankSize;
        }
    }
    
    private int dnaPerItem$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x4) == 0x0) {
                this.dnaPerItem = this.tuning().getInt("DNAPerItem");
                this.bitmap$0 |= 0x4;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.dnaPerItem;
        }
    }
    
    private int proteinPerItem$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x8) == 0x0) {
                this.proteinPerItem = this.tuning().getInt("ProteinPerItem");
                this.bitmap$0 |= 0x8;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.proteinPerItem;
        }
    }
    
    private boolean makePristineBees$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x10) == 0x0) {
                this.makePristineBees = this.tuning().getBoolean("MakePristineBees");
                this.bitmap$0 |= 0x10;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.makePristineBees;
        }
    }
    
    private float mjPerItem$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x20) == 0x0) {
                this.mjPerItem = ProcessorMachine$class.mjPerItem((ProcessorMachine)this);
                this.bitmap$0 |= 0x20;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.mjPerItem;
        }
    }
    
    public float mjPerItem() {
        return ((this.bitmap$0 & 0x20) == 0x0) ? this.mjPerItem$lzycompute() : this.mjPerItem;
    }
    
    private float powerUseRate$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x40) == 0x0) {
                this.powerUseRate = ProcessorMachine$class.powerUseRate((ProcessorMachine)this);
                this.bitmap$0 |= 0x40;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.powerUseRate;
        }
    }
    
    public float powerUseRate() {
        return ((this.bitmap$0 & 0x40) == 0x0) ? this.powerUseRate$lzycompute() : this.powerUseRate;
    }
    
    private float maxReceivedEnergy$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x80) == 0x0) {
                this.maxReceivedEnergy = PoweredMachine$class.maxReceivedEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x80;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.maxReceivedEnergy;
        }
    }
    
    public float maxReceivedEnergy() {
        return ((this.bitmap$0 & 0x80) == 0x0) ? this.maxReceivedEnergy$lzycompute() : this.maxReceivedEnergy;
    }
    
    private float activationEnergy$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x100) == 0x0) {
                this.activationEnergy = PoweredMachine$class.activationEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x100;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.activationEnergy;
        }
    }
    
    public float activationEnergy() {
        return ((this.bitmap$0 & 0x100) == 0x0) ? this.activationEnergy$lzycompute() : this.activationEnergy;
    }
    
    private float maxStoredEnergy$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x200) == 0x0) {
                this.maxStoredEnergy = PoweredMachine$class.maxStoredEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x200;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.maxStoredEnergy;
        }
    }
    
    public float maxStoredEnergy() {
        return ((this.bitmap$0 & 0x200) == 0x0) ? this.maxStoredEnergy$lzycompute() : this.maxStoredEnergy;
    }
    
    @SideOnly(Side.CLIENT)
    public Object getGui(final TileEntity te, final EntityPlayer player) {
        return GuiProvider$class.getGui((GuiProvider)this, te, player);
    }
    
    public Object getContainer(final TileEntity te, final EntityPlayer player) {
        return GuiProvider$class.getContainer((GuiProvider)this, te, player);
    }
    
    public int guiId() {
        return 10;
    }
    
    public int dnaTankSize() {
        return ((this.bitmap$0 & 0x1) == 0x0) ? this.dnaTankSize$lzycompute() : this.dnaTankSize;
    }
    
    public int proteinTankSize() {
        return ((this.bitmap$0 & 0x2) == 0x0) ? this.proteinTankSize$lzycompute() : this.proteinTankSize;
    }
    
    public int dnaPerItem() {
        return ((this.bitmap$0 & 0x4) == 0x0) ? this.dnaPerItem$lzycompute() : this.dnaPerItem;
    }
    
    public int proteinPerItem() {
        return ((this.bitmap$0 & 0x8) == 0x0) ? this.proteinPerItem$lzycompute() : this.proteinPerItem;
    }
    
    public boolean makePristineBees() {
        return ((this.bitmap$0 & 0x10) == 0x0) ? this.makePristineBees$lzycompute() : this.makePristineBees;
    }
    
    @SideOnly(Side.CLIENT)
    public GuiReplicator getGui(final TileReplicator te, final EntityPlayer player) {
        return new GuiReplicator(te, player);
    }
    
    public ContainerReplicator getContainer(final TileReplicator te, final EntityPlayer player) {
        return new ContainerReplicator(te, player);
    }
    
    private MachineReplicator$() {
        super("Replicator", (Function0)new MachineReplicator$$anonfun$$lessinit$greater.MachineReplicator$$anonfun$$lessinit$greater$1());
        GuiProvider$class.$init$((GuiProvider)(MODULE$ = this));
        PoweredMachine$class.$init$((PoweredMachine)this);
        ProcessorMachine$class.$init$((ProcessorMachine)this);
    }
}
