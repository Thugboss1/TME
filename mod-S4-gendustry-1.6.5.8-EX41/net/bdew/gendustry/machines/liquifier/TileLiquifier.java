// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.liquifier;

import net.bdew.lib.capabilities.Capabilities$;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.data.DataSlotInt$;
import scala.collection.Seq;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Enumeration;
import scala.Predef$;
import net.bdew.lib.data.base.DataSlotContainerTicking;
import net.bdew.lib.data.DataSlotTankRestricted$;
import net.bdew.gendustry.config.Fluids$;
import net.bdew.gendustry.machines.FluidPusher$class;
import net.bdew.gendustry.power.TilePoweredForge;
import net.bdew.gendustry.power.TilePoweredForge$class;
import net.bdew.gendustry.power.TilePoweredTesla;
import net.bdew.gendustry.power.TilePoweredTesla$class;
import net.bdew.lib.machine.ProcessorMachine;
import net.bdew.lib.data.DataSlotTankBase;
import net.bdew.gendustry.fluids.ProteinSources$;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import net.minecraftforge.fluids.IFluidTank;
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
import net.bdew.lib.data.DataSlotInt;
import net.bdew.lib.data.DataSlotTankRestricted;
import scala.reflect.ScalaSignature;
import net.bdew.gendustry.machines.FluidPusher;
import net.bdew.lib.block.TileKeepData;
import net.bdew.lib.covers.TileCoverable;
import net.bdew.gendustry.power.TilePowered;
import net.bdew.gendustry.apiimpl.TileWorker;
import net.bdew.lib.power.TileBaseProcessor;

@ScalaSignature(bytes = "\u0006\u0001\u0005Uc\u0001B\u0001\u0003\u00015\u0011Q\u0002V5mK2K\u0017/^5gS\u0016\u0014(BA\u0002\u0005\u0003%a\u0017.];jM&,'O\u0003\u0002\u0006\r\u0005AQ.Y2iS:,7O\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0005\u0001\u001dYa\u0012eJ\u00172!\tyA#D\u0001\u0011\u0015\t\t\"#A\u0003q_^,'O\u0003\u0002\u0014\u0011\u0005\u0019A.\u001b2\n\u0005U\u0001\"!\u0005+jY\u0016\u0014\u0015m]3Qe>\u001cWm]:peB\u0011qCG\u0007\u00021)\u0011\u0011DB\u0001\bCBL\u0017.\u001c9m\u0013\tY\u0002D\u0001\u0006US2,wk\u001c:lKJ\u0004\"!H\u0010\u000e\u0003yQ!!\u0005\u0004\n\u0005\u0001r\"a\u0003+jY\u0016\u0004vn^3sK\u0012\u0004\"AI\u0013\u000e\u0003\rR!\u0001\n\n\u0002\r\r|g/\u001a:t\u0013\t13EA\u0007US2,7i\u001c<fe\u0006\u0014G.\u001a\t\u0003Q-j\u0011!\u000b\u0006\u0003UI\tQA\u00197pG.L!\u0001L\u0015\u0003\u0019QKG.Z&fKB$\u0015\r^1\u0011\u00059zS\"\u0001\u0003\n\u0005A\"!a\u0003$mk&$\u0007+^:iKJ\u0004\"AM\u001b\u000e\u0003MR!\u0001\u000e\n\u0002\u0019\r\f\u0007/\u00192jY&$\u0018.Z:\n\u0005Y\u001a$AE\"ba\u0006\u0014\u0017\u000e\\5usB\u0013xN^5eKJDQ\u0001\u000f\u0001\u0005\u0002e\na\u0001P5oSRtD#\u0001\u001e\u0011\u0005m\u0002Q\"\u0001\u0002\t\u0011u\u0002\u0001R1A\u0005\u0002y\n1a\u00194h+\u0005ydBA\u001eA\u0013\t\t%!\u0001\tNC\u000eD\u0017N\\3MSF,\u0018NZ5fe\"A1\t\u0001E\u0001B\u0003&q(\u0001\u0003dM\u001e\u0004\u0003bB#\u0001\u0005\u0004%\tAR\u0001\u0005i\u0006t7.F\u0001H!\tA5*D\u0001J\u0015\tQ%#\u0001\u0003eCR\f\u0017B\u0001'J\u0005Y!\u0015\r^1TY>$H+\u00198l%\u0016\u001cHO]5di\u0016$\u0007B\u0002(\u0001A\u0003%q)A\u0003uC:\\\u0007\u0005C\u0004Q\u0001\t\u0007I\u0011A)\u0002\r=,H\u000f];u+\u0005\u0011\u0006C\u0001%T\u0013\t!\u0016JA\u0006ECR\f7\u000b\\8u\u0013:$\bB\u0002,\u0001A\u0003%!+A\u0004pkR\u0004X\u000f\u001e\u0011\b\u000ba\u0003\u0001\u0012A-\u0002\u000bMdw\u000e^:\u0011\u0005i[V\"\u0001\u0001\u0007\u000bq\u0003\u0001\u0012A/\u0003\u000bMdw\u000e^:\u0014\u0005ms\u0006CA0c\u001b\u0005\u0001'\"A1\u0002\u000bM\u001c\u0017\r\\1\n\u0005\r\u0004'AB!osJ+g\rC\u000397\u0012\u0005Q\rF\u0001Z\u0011\u001d97L1A\u0005\u0002!\fa!\u001b8NK\u0006$X#A5\u0011\u0005}S\u0017BA6a\u0005\rIe\u000e\u001e\u0005\u0007[n\u0003\u000b\u0011B5\u0002\u000f%tW*Z1uA!)q\u000e\u0001C\u0001a\u0006\u0001r-\u001a;TSj,\u0017J\u001c<f]R|'/\u001f\u000b\u0002S\")!\u000f\u0001C\u0001g\u0006!r-\u001a;UC:\\gI]8n\t&\u0014Xm\u0019;j_:$\"\u0001\u001e?\u0011\u0005UTX\"\u0001<\u000b\u0005]D\u0018A\u00024mk&$7O\u0003\u0002z\u0015\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017BA>w\u0005)Ie\t\\;jIR\u000bgn\u001b\u0005\u0006{F\u0004\rA`\u0001\u0004I&\u0014\bcA@\u0002\n5\u0011\u0011\u0011\u0001\u0006\u0005\u0003\u0007\t)!\u0001\u0003vi&d'bAA\u0004\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0005\u0003\u0017\t\tA\u0001\u0006F]Vlg)Y2j]\u001eDq!a\u0004\u0001\t\u0003\t\t\"A\u0005jg^{'o[5oOR\u0011\u00111\u0003\t\u0004?\u0006U\u0011bAA\fA\n9!i\\8mK\u0006t\u0007bBA\u000e\u0001\u0011\u0005\u0011\u0011C\u0001\tiJL8\u000b^1si\"9\u0011q\u0004\u0001\u0005\u0002\u0005E\u0011!\u0003;ss\u001aKg.[:i\u0011\u001d\t\u0019\u0003\u0001C!\u0003K\t!#[:Ji\u0016lg+\u00197jI\u001a{'o\u00157piR1\u00111CA\u0014\u0003WAq!!\u000b\u0002\"\u0001\u0007\u0011.\u0001\u0003tY>$\b\u0002CA\u0017\u0003C\u0001\r!a\f\u0002\u000bM$\u0018mY6\u0011\t\u0005E\u0012qG\u0007\u0003\u0003gQA!!\u000e\u0002\u0006\u0005!\u0011\u000e^3n\u0013\u0011\tI$a\r\u0003\u0013%#X-\\*uC\u000e\\\u0007bBA\u001f\u0001\u0011\u0005\u0013qH\u0001\u000fG\u0006tW\t\u001f;sC\u000e$\u0018\n^3n)!\t\u0019\"!\u0011\u0002D\u0005\u0015\u0003bBA\u0015\u0003w\u0001\r!\u001b\u0005\t\u0003k\tY\u00041\u0001\u00020!9\u0011qIA\u001e\u0001\u0004q\u0018\u0001B:jI\u0016Dq!a\u0013\u0001\t\u0003\ni%\u0001\u0007jgZ\u000bG.\u001b3D_Z,'\u000f\u0006\u0004\u0002\u0014\u0005=\u0013\u0011\u000b\u0005\b\u0003\u000f\nI\u00051\u0001\u007f\u0011!\t\u0019&!\u0013A\u0002\u0005=\u0012!B2pm\u0016\u0014\b")
public class TileLiquifier extends TileBaseProcessor implements TileWorker, TilePowered, TileCoverable, TileKeepData, FluidPusher
{
    private MachineLiquifier$ cfg;
    private final DataSlotTankRestricted tank;
    private final DataSlotInt output;
    private volatile TileLiquifier$slots$ slots$module;
    private final Map<EnumFacing, DataSlotOption<ItemStack>> covers;
    private boolean sentLoaded;
    private final float net$bdew$gendustry$power$TilePoweredEU$$ratio;
    private final int sinkTier;
    private final float net$bdew$gendustry$power$TilePoweredRF$$ratio;
    private volatile byte bitmap$0;
    
    private MachineLiquifier$ cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = MachineLiquifier$.MODULE$;
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
        }
    }
    
    private TileLiquifier$slots$ slots$lzycompute() {
        synchronized (this) {
            if (this.slots$module == null) {
                this.slots$module = new Object(this) {
                    private final int inMeat = 0;
                    
                    public int inMeat() {
                        return this.inMeat;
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
    
    public MachineLiquifier$ cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public DataSlotTankRestricted tank() {
        return this.tank;
    }
    
    public DataSlotInt output() {
        return this.output;
    }
    
    public TileLiquifier$slots$ slots() {
        return (this.slots$module == null) ? this.slots$lzycompute() : this.slots$module;
    }
    
    public int func_70302_i_() {
        return 1;
    }
    
    public IFluidTank getTankFromDirection(final EnumFacing dir) {
        return (IFluidTank)this.tank();
    }
    
    public boolean isWorking() {
        return BoxesRunTime.unboxToInt(DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.output())) > 0;
    }
    
    public boolean tryStart() {
        if (this.func_70301_a(this.slots().inMeat()).func_190926_b()) {
            return false;
        }
        this.output().$colon$eq((Object)BoxesRunTime.boxToInteger(ProteinSources$.MODULE$.getValue(this.func_70301_a(0))));
        this.func_70298_a(this.slots().inMeat(), 1);
        return true;
    }
    
    public boolean tryFinish() {
        if (this.tank().fillInternal(BoxesRunTime.unboxToInt(DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.output())), false) == BoxesRunTime.unboxToInt(this.output().value())) {
            this.tank().fillInternal(BoxesRunTime.unboxToInt(DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.output())), true);
            this.output().$colon$eq((Object)BoxesRunTime.boxToInteger(-1));
            return true;
        }
        return false;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return ProteinSources$.MODULE$.getValue(stack) > 0;
    }
    
    public boolean func_180461_b(final int slot, final ItemStack item, final EnumFacing side) {
        return false;
    }
    
    public boolean isValidCover(final EnumFacing side, final ItemStack cover) {
        return true;
    }
    
    public TileLiquifier() {
        TileWorker$class.$init$(this);
        TilePoweredRF$class.$init$(this);
        TilePoweredEU$class.$init$(this);
        TilePoweredTesla$class.$init$(this);
        TilePoweredForge$class.$init$(this);
        TileCoverable$class.$init$((TileCoverable)this);
        TileKeepData$class.$init$((TileKeepData)this);
        FluidPusher$class.$init$(this);
        this.tank = (DataSlotTankRestricted)new DataSlotTankRestricted("tank", (DataSlotContainerTicking)this, this.cfg().tankSize(), Fluids$.MODULE$.protein(), false, DataSlotTankRestricted$.MODULE$.apply$default$6()).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.GUI(), UpdateKind$.MODULE$.SAVE() }));
        this.output = (DataSlotInt)new DataSlotInt("output", (DataSlotContainer)this, DataSlotInt$.MODULE$.apply$default$3()).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE() }));
        this.addCapability(Capabilities$.MODULE$.CAP_FLUID_HANDLER(), (Object)this.tank());
        this.allowSided_$eq(true);
    }
}
