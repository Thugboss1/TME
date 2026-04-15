// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.mproducer;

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

public final class MachineMutagenProducer$ extends Machine<BlockMutagenProducer$> implements GuiProvider, ProcessorMachine
{
    public static final MachineMutagenProducer$ MODULE$;
    private int tankSize;
    private final float mjPerItem;
    private final float powerUseRate;
    private final float maxReceivedEnergy;
    private final float activationEnergy;
    private final float maxStoredEnergy;
    private volatile byte bitmap$0;
    
    static {
        new MachineMutagenProducer$();
    }
    
    private int tankSize$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.tankSize = this.tuning().getInt("TankSize");
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.tankSize;
        }
    }
    
    private float mjPerItem$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.mjPerItem = ProcessorMachine$class.mjPerItem((ProcessorMachine)this);
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.mjPerItem;
        }
    }
    
    public float mjPerItem() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.mjPerItem$lzycompute() : this.mjPerItem;
    }
    
    private float powerUseRate$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x4) == 0) {
                this.powerUseRate = ProcessorMachine$class.powerUseRate((ProcessorMachine)this);
                this.bitmap$0 |= 0x4;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.powerUseRate;
        }
    }
    
    public float powerUseRate() {
        return ((byte)(this.bitmap$0 & 0x4) == 0) ? this.powerUseRate$lzycompute() : this.powerUseRate;
    }
    
    private float maxReceivedEnergy$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x8) == 0) {
                this.maxReceivedEnergy = PoweredMachine$class.maxReceivedEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x8;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.maxReceivedEnergy;
        }
    }
    
    public float maxReceivedEnergy() {
        return ((byte)(this.bitmap$0 & 0x8) == 0) ? this.maxReceivedEnergy$lzycompute() : this.maxReceivedEnergy;
    }
    
    private float activationEnergy$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x10) == 0) {
                this.activationEnergy = PoweredMachine$class.activationEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x10;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.activationEnergy;
        }
    }
    
    public float activationEnergy() {
        return ((byte)(this.bitmap$0 & 0x10) == 0) ? this.activationEnergy$lzycompute() : this.activationEnergy;
    }
    
    private float maxStoredEnergy$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x20) == 0) {
                this.maxStoredEnergy = PoweredMachine$class.maxStoredEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x20;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.maxStoredEnergy;
        }
    }
    
    public float maxStoredEnergy() {
        return ((byte)(this.bitmap$0 & 0x20) == 0) ? this.maxStoredEnergy$lzycompute() : this.maxStoredEnergy;
    }
    
    @SideOnly(Side.CLIENT)
    public Object getGui(final TileEntity te, final EntityPlayer player) {
        return GuiProvider$class.getGui((GuiProvider)this, te, player);
    }
    
    public Object getContainer(final TileEntity te, final EntityPlayer player) {
        return GuiProvider$class.getContainer((GuiProvider)this, te, player);
    }
    
    public int guiId() {
        return 1;
    }
    
    public int tankSize() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.tankSize$lzycompute() : this.tankSize;
    }
    
    @SideOnly(Side.CLIENT)
    public GuiMutagenProducer getGui(final TileMutagenProducer te, final EntityPlayer player) {
        return new GuiMutagenProducer(te, player);
    }
    
    public ContainerMutagenProducer getContainer(final TileMutagenProducer te, final EntityPlayer player) {
        return new ContainerMutagenProducer(te, player);
    }
    
    private MachineMutagenProducer$() {
        super("MutagenProducer", (Function0)new MachineMutagenProducer$$anonfun$$lessinit$greater.MachineMutagenProducer$$anonfun$$lessinit$greater$1());
        GuiProvider$class.$init$((GuiProvider)(MODULE$ = this));
        PoweredMachine$class.$init$((PoweredMachine)this);
        ProcessorMachine$class.$init$((ProcessorMachine)this);
    }
}
