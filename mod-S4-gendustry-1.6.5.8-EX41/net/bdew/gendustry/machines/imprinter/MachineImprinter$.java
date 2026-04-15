// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.imprinter;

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

public final class MachineImprinter$ extends Machine<BlockImprinter$> implements GuiProvider, ProcessorMachine
{
    public static final MachineImprinter$ MODULE$;
    private int labwareConsumeChance;
    private int deathChanceNatural;
    private int deathChanceArtificial;
    private final float mjPerItem;
    private final float powerUseRate;
    private final float maxReceivedEnergy;
    private final float activationEnergy;
    private final float maxStoredEnergy;
    private volatile byte bitmap$0;
    
    static {
        new MachineImprinter$();
    }
    
    private int labwareConsumeChance$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.labwareConsumeChance = this.tuning().getInt("LabwareConsumeChance");
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.labwareConsumeChance;
        }
    }
    
    private int deathChanceNatural$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.deathChanceNatural = this.tuning().getInt("DeathChanceNatural");
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.deathChanceNatural;
        }
    }
    
    private int deathChanceArtificial$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x4) == 0) {
                this.deathChanceArtificial = this.tuning().getInt("DeathChanceArtificial");
                this.bitmap$0 |= 0x4;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.deathChanceArtificial;
        }
    }
    
    private float mjPerItem$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x8) == 0) {
                this.mjPerItem = ProcessorMachine$class.mjPerItem((ProcessorMachine)this);
                this.bitmap$0 |= 0x8;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.mjPerItem;
        }
    }
    
    public float mjPerItem() {
        return ((byte)(this.bitmap$0 & 0x8) == 0) ? this.mjPerItem$lzycompute() : this.mjPerItem;
    }
    
    private float powerUseRate$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x10) == 0) {
                this.powerUseRate = ProcessorMachine$class.powerUseRate((ProcessorMachine)this);
                this.bitmap$0 |= 0x10;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.powerUseRate;
        }
    }
    
    public float powerUseRate() {
        return ((byte)(this.bitmap$0 & 0x10) == 0) ? this.powerUseRate$lzycompute() : this.powerUseRate;
    }
    
    private float maxReceivedEnergy$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x20) == 0) {
                this.maxReceivedEnergy = PoweredMachine$class.maxReceivedEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x20;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.maxReceivedEnergy;
        }
    }
    
    public float maxReceivedEnergy() {
        return ((byte)(this.bitmap$0 & 0x20) == 0) ? this.maxReceivedEnergy$lzycompute() : this.maxReceivedEnergy;
    }
    
    private float activationEnergy$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x40) == 0) {
                this.activationEnergy = PoweredMachine$class.activationEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x40;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.activationEnergy;
        }
    }
    
    public float activationEnergy() {
        return ((byte)(this.bitmap$0 & 0x40) == 0) ? this.activationEnergy$lzycompute() : this.activationEnergy;
    }
    
    private float maxStoredEnergy$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x80) == 0) {
                this.maxStoredEnergy = PoweredMachine$class.maxStoredEnergy((PoweredMachine)this);
                this.bitmap$0 |= (byte)128;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.maxStoredEnergy;
        }
    }
    
    public float maxStoredEnergy() {
        return ((byte)(this.bitmap$0 & 0x80) == 0) ? this.maxStoredEnergy$lzycompute() : this.maxStoredEnergy;
    }
    
    @SideOnly(Side.CLIENT)
    public Object getGui(final TileEntity te, final EntityPlayer player) {
        return GuiProvider$class.getGui((GuiProvider)this, te, player);
    }
    
    public Object getContainer(final TileEntity te, final EntityPlayer player) {
        return GuiProvider$class.getContainer((GuiProvider)this, te, player);
    }
    
    public int guiId() {
        return 4;
    }
    
    public int labwareConsumeChance() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.labwareConsumeChance$lzycompute() : this.labwareConsumeChance;
    }
    
    public int deathChanceNatural() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.deathChanceNatural$lzycompute() : this.deathChanceNatural;
    }
    
    public int deathChanceArtificial() {
        return ((byte)(this.bitmap$0 & 0x4) == 0) ? this.deathChanceArtificial$lzycompute() : this.deathChanceArtificial;
    }
    
    @SideOnly(Side.CLIENT)
    public GuiImprinter getGui(final TileImprinter te, final EntityPlayer player) {
        return new GuiImprinter(te, player);
    }
    
    public ContainerImprinter getContainer(final TileImprinter te, final EntityPlayer player) {
        return new ContainerImprinter(te, player);
    }
    
    private MachineImprinter$() {
        super("Imprinter", (Function0)new MachineImprinter$$anonfun$$lessinit$greater.MachineImprinter$$anonfun$$lessinit$greater$1());
        GuiProvider$class.$init$((GuiProvider)(MODULE$ = this));
        PoweredMachine$class.$init$((PoweredMachine)this);
        ProcessorMachine$class.$init$((ProcessorMachine)this);
    }
}
