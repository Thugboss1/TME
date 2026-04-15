// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.mutatron;

import scala.Function0;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.gui.GuiProvider$class;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.bdew.lib.machine.PoweredMachine;
import net.bdew.lib.machine.PoweredMachine$class;
import net.bdew.lib.machine.ProcessorMachine$class;
import scala.collection.GenTraversableOnce;
import scala.Predef$;
import scala.collection.Iterable$;
import scala.Function1;
import net.bdew.lib.recipes.gencfg.EntryStr;
import net.bdew.gendustry.config.Tuning$;
import scala.collection.generic.GenericTraversableTemplate;
import scala.collection.TraversableOnce;
import net.bdew.gendustry.apiimpl.MutatronOverridesImpl$;
import scala.runtime.BoxedUnit;
import net.bdew.gendustry.api.EnumMutationSetting;
import scala.collection.immutable.Map;
import net.bdew.lib.machine.ProcessorMachine;
import net.bdew.lib.gui.GuiProvider;
import net.bdew.lib.machine.Machine;

public final class MachineMutatron$ extends Machine<BlockMutatron$> implements GuiProvider, ProcessorMachine
{
    public static final MachineMutatron$ MODULE$;
    private int tankSize;
    private int mutagenPerItem;
    private float labwareConsumeChance;
    private float degradeChanceNatural;
    private float deathChanceArtificial;
    private float secretChance;
    private Map<String, EnumMutationSetting> mutatronOverrides;
    private final float mjPerItem;
    private final float powerUseRate;
    private final float maxReceivedEnergy;
    private final float activationEnergy;
    private final float maxStoredEnergy;
    private volatile int bitmap$0;
    
    static {
        new MachineMutatron$();
    }
    
    private int tankSize$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x1) == 0x0) {
                this.tankSize = this.tuning().getInt("TankSize");
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.tankSize;
        }
    }
    
    private int mutagenPerItem$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x2) == 0x0) {
                this.mutagenPerItem = this.tuning().getInt("MutagenPerItem");
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.mutagenPerItem;
        }
    }
    
    private float labwareConsumeChance$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x4) == 0x0) {
                this.labwareConsumeChance = this.tuning().getFloat("LabwareConsumeChance");
                this.bitmap$0 |= 0x4;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.labwareConsumeChance;
        }
    }
    
    private float degradeChanceNatural$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x8) == 0x0) {
                this.degradeChanceNatural = this.tuning().getFloat("DegradeChanceNatural");
                this.bitmap$0 |= 0x8;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.degradeChanceNatural;
        }
    }
    
    private float deathChanceArtificial$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x10) == 0x0) {
                this.deathChanceArtificial = this.tuning().getFloat("DeathChanceArtificial");
                this.bitmap$0 |= 0x10;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.deathChanceArtificial;
        }
    }
    
    private float secretChance$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x20) == 0x0) {
                this.secretChance = this.tuning().getFloat("SecretMutationChance");
                this.bitmap$0 |= 0x20;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.secretChance;
        }
    }
    
    private Map mutatronOverrides$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x40) == 0x0) {
                this.mutatronOverrides = (Map<String, EnumMutationSetting>)MutatronOverridesImpl$.MODULE$.overrides().$plus$plus((GenTraversableOnce)((TraversableOnce)((GenericTraversableTemplate)Tuning$.MODULE$.getSection("Genetics").getSection("MutatronOverrides").filterType((Class)EntryStr.class).withFilter((Function1)new MachineMutatron$$anonfun$mutatronOverrides.MachineMutatron$$anonfun$mutatronOverrides$1()).map((Function1)new MachineMutatron$$anonfun$mutatronOverrides.MachineMutatron$$anonfun$mutatronOverrides$2(), Iterable$.MODULE$.canBuildFrom())).flatten((Function1)new MachineMutatron$$anonfun$mutatronOverrides.MachineMutatron$$anonfun$mutatronOverrides$3())).toMap(Predef$.MODULE$.$conforms())).withDefaultValue((Object)EnumMutationSetting.ENABLED);
                this.bitmap$0 |= 0x40;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.mutatronOverrides;
        }
    }
    
    private float mjPerItem$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x80) == 0x0) {
                this.mjPerItem = ProcessorMachine$class.mjPerItem((ProcessorMachine)this);
                this.bitmap$0 |= 0x80;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.mjPerItem;
        }
    }
    
    public float mjPerItem() {
        return ((this.bitmap$0 & 0x80) == 0x0) ? this.mjPerItem$lzycompute() : this.mjPerItem;
    }
    
    private float powerUseRate$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x100) == 0x0) {
                this.powerUseRate = ProcessorMachine$class.powerUseRate((ProcessorMachine)this);
                this.bitmap$0 |= 0x100;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.powerUseRate;
        }
    }
    
    public float powerUseRate() {
        return ((this.bitmap$0 & 0x100) == 0x0) ? this.powerUseRate$lzycompute() : this.powerUseRate;
    }
    
    private float maxReceivedEnergy$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x200) == 0x0) {
                this.maxReceivedEnergy = PoweredMachine$class.maxReceivedEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x200;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.maxReceivedEnergy;
        }
    }
    
    public float maxReceivedEnergy() {
        return ((this.bitmap$0 & 0x200) == 0x0) ? this.maxReceivedEnergy$lzycompute() : this.maxReceivedEnergy;
    }
    
    private float activationEnergy$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x400) == 0x0) {
                this.activationEnergy = PoweredMachine$class.activationEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x400;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.activationEnergy;
        }
    }
    
    public float activationEnergy() {
        return ((this.bitmap$0 & 0x400) == 0x0) ? this.activationEnergy$lzycompute() : this.activationEnergy;
    }
    
    private float maxStoredEnergy$lzycompute() {
        synchronized (this) {
            if ((this.bitmap$0 & 0x800) == 0x0) {
                this.maxStoredEnergy = PoweredMachine$class.maxStoredEnergy((PoweredMachine)this);
                this.bitmap$0 |= 0x800;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.maxStoredEnergy;
        }
    }
    
    public float maxStoredEnergy() {
        return ((this.bitmap$0 & 0x800) == 0x0) ? this.maxStoredEnergy$lzycompute() : this.maxStoredEnergy;
    }
    
    @SideOnly(Side.CLIENT)
    public Object getGui(final TileEntity te, final EntityPlayer player) {
        return GuiProvider$class.getGui((GuiProvider)this, te, player);
    }
    
    public Object getContainer(final TileEntity te, final EntityPlayer player) {
        return GuiProvider$class.getContainer((GuiProvider)this, te, player);
    }
    
    public int guiId() {
        return 2;
    }
    
    public int tankSize() {
        return ((this.bitmap$0 & 0x1) == 0x0) ? this.tankSize$lzycompute() : this.tankSize;
    }
    
    public int mutagenPerItem() {
        return ((this.bitmap$0 & 0x2) == 0x0) ? this.mutagenPerItem$lzycompute() : this.mutagenPerItem;
    }
    
    public float labwareConsumeChance() {
        return ((this.bitmap$0 & 0x4) == 0x0) ? this.labwareConsumeChance$lzycompute() : this.labwareConsumeChance;
    }
    
    public float degradeChanceNatural() {
        return ((this.bitmap$0 & 0x8) == 0x0) ? this.degradeChanceNatural$lzycompute() : this.degradeChanceNatural;
    }
    
    public float deathChanceArtificial() {
        return ((this.bitmap$0 & 0x10) == 0x0) ? this.deathChanceArtificial$lzycompute() : this.deathChanceArtificial;
    }
    
    public float secretChance() {
        return ((this.bitmap$0 & 0x20) == 0x0) ? this.secretChance$lzycompute() : this.secretChance;
    }
    
    public Map<String, EnumMutationSetting> mutatronOverrides() {
        return (Map<String, EnumMutationSetting>)(((this.bitmap$0 & 0x40) == 0x0) ? this.mutatronOverrides$lzycompute() : this.mutatronOverrides);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiMutatron getGui(final TileMutatron te, final EntityPlayer player) {
        return new GuiMutatron(te, player);
    }
    
    public ContainerMutatron getContainer(final TileMutatron te, final EntityPlayer player) {
        return new ContainerMutatron(te, player);
    }
    
    private MachineMutatron$() {
        super("Mutatron", (Function0)new MachineMutatron$$anonfun$$lessinit$greater.MachineMutatron$$anonfun$$lessinit$greater$1());
        GuiProvider$class.$init$((GuiProvider)(MODULE$ = this));
        PoweredMachine$class.$init$((PoweredMachine)this);
        ProcessorMachine$class.$init$((ProcessorMachine)this);
    }
}
