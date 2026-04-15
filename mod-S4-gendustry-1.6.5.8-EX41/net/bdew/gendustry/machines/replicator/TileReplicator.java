// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.replicator;

import net.minecraftforge.fluids.Fluid;
import net.bdew.lib.capabilities.helpers.FluidMultiHandler;
import scala.collection.immutable.List$;
import net.bdew.lib.capabilities.Capabilities$;
import net.bdew.lib.data.base.DataSlotContainerTicking;
import net.bdew.lib.data.DataSlotTankRestricted$;
import net.bdew.gendustry.config.Fluids$;
import scala.Predef$;
import scala.collection.Seq$;
import net.bdew.gendustry.power.TilePoweredForge;
import net.bdew.gendustry.power.TilePoweredForge$class;
import net.bdew.gendustry.power.TilePoweredTesla;
import net.bdew.gendustry.power.TilePoweredTesla$class;
import net.bdew.lib.machine.ProcessorMachine;
import net.minecraft.item.Item;
import net.bdew.gendustry.items.GeneTemplate$;
import scala.Option;
import scala.Some;
import net.bdew.gendustry.forestry.GeneticsHelper$;
import net.bdew.gendustry.apiimpl.TileWorker$class;
import net.bdew.gendustry.power.TilePoweredRF;
import net.bdew.gendustry.power.TilePoweredRF$class;
import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraftforge.fml.common.Optional;
import net.bdew.gendustry.power.TilePoweredEU;
import net.bdew.gendustry.power.TilePoweredEU$class;
import net.bdew.lib.covers.TileCoverable$class;
import net.bdew.lib.block.TileKeepData$class;
import net.minecraft.nbt.NBTTagCompound;
import scala.runtime.BoxedUnit;
import net.minecraft.item.ItemStack;
import net.bdew.lib.data.DataSlotOption;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.bdew.lib.data.DataSlotTankRestricted;
import scala.collection.Seq;
import scala.reflect.ScalaSignature;
import net.bdew.lib.block.TileKeepData;
import net.bdew.lib.covers.TileCoverable;
import net.bdew.gendustry.power.TilePowered;
import net.bdew.gendustry.apiimpl.TileWorker;
import net.bdew.lib.power.TileItemProcessor;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u001dc\u0001B\u0001\u0003\u00015\u0011a\u0002V5mKJ+\u0007\u000f\\5dCR|'O\u0003\u0002\u0004\t\u0005Q!/\u001a9mS\u000e\fGo\u001c:\u000b\u0005\u00151\u0011\u0001C7bG\"Lg.Z:\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u000f\u0001qa\u0003H\u0011([A\u0011q\u0002F\u0007\u0002!)\u0011\u0011CE\u0001\u0006a><XM\u001d\u0006\u0003'!\t1\u0001\\5c\u0013\t)\u0002CA\tUS2,\u0017\n^3n!J|7-Z:t_J\u0004\"a\u0006\u000e\u000e\u0003aQ!!\u0007\u0004\u0002\u000f\u0005\u0004\u0018.[7qY&\u00111\u0004\u0007\u0002\u000b)&dWmV8sW\u0016\u0014\bCA\u000f \u001b\u0005q\"BA\t\u0007\u0013\t\u0001cDA\u0006US2,\u0007k\\<fe\u0016$\u0007C\u0001\u0012&\u001b\u0005\u0019#B\u0001\u0013\u0013\u0003\u0019\u0019wN^3sg&\u0011ae\t\u0002\u000e)&dWmQ8wKJ\f'\r\\3\u0011\u0005!ZS\"A\u0015\u000b\u0005)\u0012\u0012!\u00022m_\u000e\\\u0017B\u0001\u0017*\u00051!\u0016\u000e\\3LK\u0016\u0004H)\u0019;b!\tq\u0013'D\u00010\u0015\t\u0001$#\u0001\u0007dCB\f'-\u001b7ji&,7/\u0003\u00023_\t\u00112)\u00199bE&d\u0017\u000e^=Qe>4\u0018\u000eZ3s\u0011\u0015!\u0004\u0001\"\u00016\u0003\u0019a\u0014N\\5u}Q\ta\u0007\u0005\u00028\u00015\t!\u0001\u0003\u0005:\u0001!\u0015\r\u0011\"\u0001;\u0003\r\u0019gmZ\u000b\u0002w9\u0011q\u0007P\u0005\u0003{\t\t\u0011#T1dQ&tWMU3qY&\u001c\u0017\r^8s\u0011!y\u0004\u0001#A!B\u0013Y\u0014\u0001B2gO\u0002Bq!\u0011\u0001C\u0002\u0013\u0005!)A\u0006pkR\u0004X\u000f^*m_R\u001cX#A\"\u0011\u0007\u0011K5*D\u0001F\u0015\t1u)\u0001\u0006d_2dWm\u0019;j_:T\u0011\u0001S\u0001\u0006g\u000e\fG.Y\u0005\u0003\u0015\u0016\u00131aU3r!\taU*D\u0001H\u0013\tquIA\u0002J]RDa\u0001\u0015\u0001!\u0002\u0013\u0019\u0015\u0001D8viB,Ho\u00157piN\u0004s!\u0002*\u0001\u0011\u0003\u0019\u0016!B:m_R\u001c\bC\u0001+V\u001b\u0005\u0001a!\u0002,\u0001\u0011\u00039&!B:m_R\u001c8CA+Y!\ta\u0015,\u0003\u0002[\u000f\n1\u0011I\\=SK\u001aDQ\u0001N+\u0005\u0002q#\u0012a\u0015\u0005\b=V\u0013\r\u0011\"\u0001`\u0003)Ig\u000eV3na2\fG/Z\u000b\u0002\u0017\"1\u0011-\u0016Q\u0001\n-\u000b1\"\u001b8UK6\u0004H.\u0019;fA!91-\u0016b\u0001\n\u0003y\u0016!D8vi&sG-\u001b<jIV\fG\u000e\u0003\u0004f+\u0002\u0006IaS\u0001\u000f_V$\u0018J\u001c3jm&$W/\u00197!\u0011\u001d9\u0007A1A\u0005\u0002!\fq\u0001\u001a8b)\u0006t7.F\u0001j!\tQW.D\u0001l\u0015\ta'#\u0001\u0003eCR\f\u0017B\u00018l\u0005Y!\u0015\r^1TY>$H+\u00198l%\u0016\u001cHO]5di\u0016$\u0007B\u00029\u0001A\u0003%\u0011.\u0001\u0005e]\u0006$\u0016M\\6!\u0011\u001d\u0011\bA1A\u0005\u0002!\f1\u0002\u001d:pi\u0016Lg\u000eV1oW\"1A\u000f\u0001Q\u0001\n%\fA\u0002\u001d:pi\u0016Lg\u000eV1oW\u0002BQA\u001e\u0001\u0005\u0002]\f\u0001cZ3u'&TX-\u00138wK:$xN]=\u0015\u0003-CQ!\u001f\u0001\u0005\u0002i\f\u0001bY1o'R\f'\u000f^\u000b\u0002wB\u0011A\n`\u0005\u0003{\u001e\u0013qAQ8pY\u0016\fg\u000e\u0003\u0004\u0000\u0001\u0011\u0005\u0011\u0011A\u0001\tiJL8\u000b^1siR\t1\u0010C\u0004\u0002\u0006\u0001!\t%a\u0002\u0002%%\u001c\u0018\n^3n-\u0006d\u0017\u000e\u001a$peNcw\u000e\u001e\u000b\u0006w\u0006%\u0011Q\u0002\u0005\b\u0003\u0017\t\u0019\u00011\u0001L\u0003\u0011\u0019Hn\u001c;\t\u0011\u0005=\u00111\u0001a\u0001\u0003#\tQa\u001d;bG.\u0004B!a\u0005\u0002\u001e5\u0011\u0011Q\u0003\u0006\u0005\u0003/\tI\"\u0001\u0003ji\u0016l'bAA\u000e\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0005\u0003?\t)BA\u0005Ji\u0016l7\u000b^1dW\"9\u00111\u0005\u0001\u0005B\u0005\u0015\u0012AD2b]\u0016CHO]1di&#X-\u001c\u000b\bw\u0006\u001d\u0012\u0011FA\u0016\u0011\u001d\tY!!\tA\u0002-C\u0001\"a\u0006\u0002\"\u0001\u0007\u0011\u0011\u0003\u0005\t\u0003[\t\t\u00031\u0001\u00020\u0005!1/\u001b3f!\u0011\t\t$a\u000e\u000e\u0005\u0005M\"\u0002BA\u001b\u00033\tA!\u001e;jY&!\u0011\u0011HA\u001a\u0005))e.^7GC\u000eLgn\u001a\u0005\b\u0003{\u0001A\u0011IA \u00031I7OV1mS\u0012\u001cuN^3s)\u0015Y\u0018\u0011IA\"\u0011!\ti#a\u000fA\u0002\u0005=\u0002\u0002CA#\u0003w\u0001\r!!\u0005\u0002\u000b\r|g/\u001a:")
public class TileReplicator extends TileItemProcessor implements TileWorker, TilePowered, TileCoverable, TileKeepData
{
    private MachineReplicator$ cfg;
    private final Seq<Object> outputSlots;
    private final DataSlotTankRestricted dnaTank;
    private final DataSlotTankRestricted proteinTank;
    private volatile TileReplicator$slots$ slots$module;
    private final Map<EnumFacing, DataSlotOption<ItemStack>> covers;
    private boolean sentLoaded;
    private final float net$bdew$gendustry$power$TilePoweredEU$$ratio;
    private final int sinkTier;
    private final float net$bdew$gendustry$power$TilePoweredRF$$ratio;
    private volatile byte bitmap$0;
    
    private MachineReplicator$ cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = MachineReplicator$.MODULE$;
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
        }
    }
    
    private TileReplicator$slots$ slots$lzycompute() {
        synchronized (this) {
            if (this.slots$module == null) {
                this.slots$module = new Object(this) {
                    private final int inTemplate = 0;
                    private final int outIndividual = 1;
                    
                    public int inTemplate() {
                        return this.inTemplate;
                    }
                    
                    public int outIndividual() {
                        return this.outIndividual;
                    }
                };
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.slots$module;
        }
    }
    
    public NBTTagCompound afterTileBreakSave(final NBTTagCompound t) {
        return TileKeepData$class.afterTileBreakSave((TileKeepData)this, t);
    }
    
    public NBTTagCompound beforeTileBreakLoad(final NBTTagCompound t) {
        return TileKeepData$class.beforeTileBreakLoad((TileKeepData)this, t);
    }
    
    public final void saveToItem(final ItemStack is) {
        TileKeepData$class.saveToItem((TileKeepData)this, is);
    }
    
    public final void loadFromItem(final ItemStack is) {
        TileKeepData$class.loadFromItem((TileKeepData)this, is);
    }
    
    public Map<EnumFacing, DataSlotOption<ItemStack>> covers() {
        return this.covers;
    }
    
    public void net$bdew$lib$covers$TileCoverable$_setter_$covers_$eq(final Map x$1) {
        this.covers = (Map<EnumFacing, DataSlotOption<ItemStack>>)x$1;
    }
    
    public void onCoversChanged() {
        TileCoverable$class.onCoversChanged((TileCoverable)this);
    }
    
    public void tickCovers() {
        TileCoverable$class.tickCovers((TileCoverable)this);
    }
    
    public boolean sentLoaded() {
        return this.sentLoaded;
    }
    
    public void sentLoaded_$eq(final boolean x$1) {
        this.sentLoaded = x$1;
    }
    
    private float net$bdew$gendustry$power$TilePoweredEU$$ratio$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.net$bdew$gendustry$power$TilePoweredEU$$ratio = TilePoweredEU$class.net$bdew$gendustry$power$TilePoweredEU$$ratio(this);
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$gendustry$power$TilePoweredEU$$ratio;
        }
    }
    
    public float net$bdew$gendustry$power$TilePoweredEU$$ratio() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.net$bdew$gendustry$power$TilePoweredEU$$ratio$lzycompute() : this.net$bdew$gendustry$power$TilePoweredEU$$ratio;
    }
    
    private int sinkTier$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x4) == 0) {
                this.sinkTier = TilePoweredEU$class.sinkTier(this);
                this.bitmap$0 |= 0x4;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.sinkTier;
        }
    }
    
    public int sinkTier() {
        return ((byte)(this.bitmap$0 & 0x4) == 0) ? this.sinkTier$lzycompute() : this.sinkTier;
    }
    
    public void func_145843_s() {
        TilePoweredEU$class.invalidate(this);
    }
    
    public void onChunkUnload() {
        TilePoweredEU$class.onChunkUnload(this);
    }
    
    @Optional.Method(modid = "ic2")
    public void sendUnload() {
        TilePoweredEU$class.sendUnload(this);
    }
    
    @Optional.Method(modid = "ic2")
    public void sendLoad() {
        TilePoweredEU$class.sendLoad(this);
    }
    
    public double getDemandedEnergy() {
        return TilePoweredEU$class.getDemandedEnergy(this);
    }
    
    public int getSinkTier() {
        return TilePoweredEU$class.getSinkTier(this);
    }
    
    public double injectEnergy(final EnumFacing directionFrom, final double amount, final double p3) {
        return TilePoweredEU$class.injectEnergy(this, directionFrom, amount, p3);
    }
    
    public boolean acceptsEnergyFrom(final IEnergyEmitter iEnergyEmitter, final EnumFacing enumFacing) {
        return TilePoweredEU$class.acceptsEnergyFrom(this, iEnergyEmitter, enumFacing);
    }
    
    private float net$bdew$gendustry$power$TilePoweredRF$$ratio$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x8) == 0) {
                this.net$bdew$gendustry$power$TilePoweredRF$$ratio = TilePoweredRF$class.net$bdew$gendustry$power$TilePoweredRF$$ratio(this);
                this.bitmap$0 |= 0x8;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$gendustry$power$TilePoweredRF$$ratio;
        }
    }
    
    public float net$bdew$gendustry$power$TilePoweredRF$$ratio() {
        return ((byte)(this.bitmap$0 & 0x8) == 0) ? this.net$bdew$gendustry$power$TilePoweredRF$$ratio$lzycompute() : this.net$bdew$gendustry$power$TilePoweredRF$$ratio;
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return TilePoweredRF$class.receiveEnergy(this, from, maxReceive, simulate);
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return TilePoweredRF$class.canConnectEnergy(this, from);
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return TilePoweredRF$class.getEnergyStored(this, from);
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return TilePoweredRF$class.getMaxEnergyStored(this, from);
    }
    
    public float getProgress() {
        return TileWorker$class.getProgress(this);
    }
    
    public MachineReplicator$ cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public Seq<Object> outputSlots() {
        return this.outputSlots;
    }
    
    public TileReplicator$slots$ slots() {
        return (this.slots$module == null) ? this.slots$lzycompute() : this.slots$module;
    }
    
    public DataSlotTankRestricted dnaTank() {
        return this.dnaTank;
    }
    
    public DataSlotTankRestricted proteinTank() {
        return this.proteinTank;
    }
    
    public int func_70302_i_() {
        return 2;
    }
    
    public boolean canStart() {
        return !this.func_70301_a(this.slots().inTemplate()).func_190926_b() && this.proteinTank().getFluidAmount() >= this.cfg().proteinPerItem() && this.dnaTank().getFluidAmount() >= this.cfg().dnaPerItem() && this.func_70301_a(this.slots().outIndividual()).func_190926_b();
    }
    
    public boolean tryStart() {
        if (this.canStart()) {
            this.output().$colon$eq((Option)new Some((Object)GeneticsHelper$.MODULE$.individualFromTemplate(this.func_70301_a(this.slots().inTemplate()), this.cfg().makePristineBees())));
            this.dnaTank().drainInternal(this.cfg().dnaPerItem(), true);
            this.proteinTank().drainInternal(this.cfg().proteinPerItem(), true);
            return true;
        }
        return false;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        if (slot == this.slots().inTemplate()) {
            final Item func_77973_b = stack.func_77973_b();
            final GeneTemplate$ module$ = GeneTemplate$.MODULE$;
            if (func_77973_b == null) {
                if (module$ != null) {
                    return false;
                }
            }
            else if (!func_77973_b.equals(module$)) {
                return false;
            }
            if (GeneTemplate$.MODULE$.isComplete(stack)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean func_180461_b(final int slot, final ItemStack item, final EnumFacing side) {
        return slot == this.slots().outIndividual();
    }
    
    public boolean isValidCover(final EnumFacing side, final ItemStack cover) {
        return true;
    }
    
    public TileReplicator() {
        TileWorker$class.$init$(this);
        TilePoweredRF$class.$init$(this);
        TilePoweredEU$class.$init$(this);
        TilePoweredTesla$class.$init$(this);
        TilePoweredForge$class.$init$(this);
        TileCoverable$class.$init$((TileCoverable)this);
        TileKeepData$class.$init$((TileKeepData)this);
        this.outputSlots = (Seq<Object>)Seq$.MODULE$.apply((Seq)Predef$.MODULE$.wrapIntArray(new int[] { this.slots().outIndividual() }));
        final String x$1 = "dnaTank";
        final TileReplicator x$2 = this;
        final int x$3 = this.cfg().dnaTankSize();
        final Fluid x$4 = Fluids$.MODULE$.dna();
        final boolean x$5 = false;
        final boolean x$6 = DataSlotTankRestricted$.MODULE$.apply$default$5();
        this.dnaTank = new DataSlotTankRestricted(x$1, (DataSlotContainerTicking)x$2, x$3, x$4, x$6, x$5);
        final String x$7 = "proteinTank";
        final TileReplicator x$8 = this;
        final int x$9 = this.cfg().proteinTankSize();
        final Fluid x$10 = Fluids$.MODULE$.protein();
        final boolean x$11 = false;
        final boolean x$12 = DataSlotTankRestricted$.MODULE$.apply$default$5();
        this.proteinTank = new DataSlotTankRestricted(x$7, (DataSlotContainerTicking)x$8, x$9, x$10, x$12, x$11);
        this.addCapability(Capabilities$.MODULE$.CAP_FLUID_HANDLER(), (Object)new FluidMultiHandler(List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new DataSlotTankRestricted[] { this.dnaTank(), this.proteinTank() }))));
        this.allowSided_$eq(true);
    }
}
