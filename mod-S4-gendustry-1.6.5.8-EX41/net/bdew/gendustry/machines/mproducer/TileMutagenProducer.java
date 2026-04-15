// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.mproducer;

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
import net.bdew.gendustry.items.covers.ImportCover$;
import net.minecraft.item.Item;
import net.bdew.gendustry.config.Items$;
import net.bdew.gendustry.fluids.MutagenSources$;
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

@ScalaSignature(bytes = "\u0006\u0001\u0005Mb\u0001B\u0001\u0003\u00015\u00111\u0003V5mK6+H/Y4f]B\u0013x\u000eZ;dKJT!a\u0001\u0003\u0002\u00135\u0004(o\u001c3vG\u0016\u0014(BA\u0003\u0007\u0003!i\u0017m\u00195j]\u0016\u001c(BA\u0004\t\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011\u0003\u0003\u0001\u000f-q\ts%L\u0019\u0011\u0005=!R\"\u0001\t\u000b\u0005E\u0011\u0012!\u00029po\u0016\u0014(BA\n\t\u0003\ra\u0017NY\u0005\u0003+A\u0011\u0011\u0003V5mK\n\u000b7/\u001a)s_\u000e,7o]8s!\t9\"$D\u0001\u0019\u0015\tIb!A\u0004ba&LW\u000e\u001d7\n\u0005mA\"A\u0003+jY\u0016<vN]6feB\u0011QdH\u0007\u0002=)\u0011\u0011CB\u0005\u0003Ay\u00111\u0002V5mKB{w/\u001a:fIB\u0011!%J\u0007\u0002G)\u0011AEE\u0001\u0007G>4XM]:\n\u0005\u0019\u001a#!\u0004+jY\u0016\u001cuN^3sC\ndW\r\u0005\u0002)W5\t\u0011F\u0003\u0002+%\u0005)!\r\\8dW&\u0011A&\u000b\u0002\r)&dWmS3fa\u0012\u000bG/\u0019\t\u0003]=j\u0011\u0001B\u0005\u0003a\u0011\u00111B\u00127vS\u0012\u0004Vo\u001d5feB\u0011!'N\u0007\u0002g)\u0011AGE\u0001\rG\u0006\u0004\u0018MY5mSRLWm]\u0005\u0003mM\u0012!cQ1qC\nLG.\u001b;z!J|g/\u001b3fe\")\u0001\b\u0001C\u0001s\u00051A(\u001b8jiz\"\u0012A\u000f\t\u0003w\u0001i\u0011A\u0001\u0005\t{\u0001A)\u0019!C\u0001}\u0005\u00191MZ4\u0016\u0003}r!a\u000f!\n\u0005\u0005\u0013\u0011AF'bG\"Lg.Z'vi\u0006<WM\u001c)s_\u0012,8-\u001a:\t\u0011\r\u0003\u0001\u0012!Q!\n}\nAa\u00194hA!9Q\t\u0001b\u0001\n\u00031\u0015\u0001\u0002;b].,\u0012a\u0012\t\u0003\u0011.k\u0011!\u0013\u0006\u0003\u0015J\tA\u0001Z1uC&\u0011A*\u0013\u0002\u0017\t\u0006$\u0018m\u00157piR\u000bgn\u001b*fgR\u0014\u0018n\u0019;fI\"1a\n\u0001Q\u0001\n\u001d\u000bQ\u0001^1oW\u0002Bq\u0001\u0015\u0001C\u0002\u0013\u0005\u0011+\u0001\u0004pkR\u0004X\u000f^\u000b\u0002%B\u0011\u0001jU\u0005\u0003)&\u00131\u0002R1uCNcw\u000e^%oi\"1a\u000b\u0001Q\u0001\nI\u000bqa\\;uaV$\b\u0005C\u0003Y\u0001\u0011\u0005\u0011,\u0001\thKR\u001c\u0016N_3J]Z,g\u000e^8ssR\t!\f\u0005\u0002\\=6\tALC\u0001^\u0003\u0015\u00198-\u00197b\u0013\tyFLA\u0002J]RDQ!\u0019\u0001\u0005\u0002\t\fAcZ3u)\u0006t7N\u0012:p[\u0012K'/Z2uS>tGCA2l!\t!\u0017.D\u0001f\u0015\t1w-\u0001\u0004gYVLGm\u001d\u0006\u0003Q*\ta\"\\5oK\u000e\u0014\u0018M\u001a;g_J<W-\u0003\u0002kK\nQ\u0011J\u00127vS\u0012$\u0016M\\6\t\u000b1\u0004\u0007\u0019A7\u0002\u0007\u0011L'\u000f\u0005\u0002og6\tqN\u0003\u0002qc\u0006!Q\u000f^5m\u0015\t\u0011(\"A\u0005nS:,7M]1gi&\u0011Ao\u001c\u0002\u000b\u000b:,XNR1dS:<\u0007\"\u0002<\u0001\t\u00039\u0018!C5t/>\u00148.\u001b8h)\u0005A\bCA.z\u0013\tQHLA\u0004C_>dW-\u00198\t\u000bq\u0004A\u0011A<\u0002\u0011Q\u0014\u0018p\u0015;beRDQA \u0001\u0005\u0002]\f\u0011\u0002\u001e:z\r&t\u0017n\u001d5\t\u000f\u0005\u0005\u0001\u0001\"\u0011\u0002\u0004\u0005\u0011\u0012n]%uK64\u0016\r\\5e\r>\u00148\u000b\\8u)\u0015A\u0018QAA\u0005\u0011\u0019\t9a a\u00015\u0006!1\u000f\\8u\u0011\u001d\tYa a\u0001\u0003\u001b\tQa\u001d;bG.\u0004B!a\u0004\u0002\u00165\u0011\u0011\u0011\u0003\u0006\u0004\u0003'\t\u0018\u0001B5uK6LA!a\u0006\u0002\u0012\tI\u0011\n^3n'R\f7m\u001b\u0005\b\u00037\u0001A\u0011IA\u000f\u00039\u0019\u0017M\\#yiJ\f7\r^%uK6$r\u0001_A\u0010\u0003C\t\u0019\u0003C\u0004\u0002\b\u0005e\u0001\u0019\u0001.\t\u0011\u0005-\u0011\u0011\u0004a\u0001\u0003\u001bAq!!\n\u0002\u001a\u0001\u0007Q.\u0001\u0003tS\u0012,\u0007bBA\u0015\u0001\u0011\u0005\u00131F\u0001\rSN4\u0016\r\\5e\u0007>4XM\u001d\u000b\u0006q\u00065\u0012q\u0006\u0005\b\u0003K\t9\u00031\u0001n\u0011!\t\t$a\nA\u0002\u00055\u0011!B2pm\u0016\u0014\b")
public class TileMutagenProducer extends TileBaseProcessor implements TileWorker, TilePowered, TileCoverable, TileKeepData, FluidPusher
{
    private MachineMutagenProducer$ cfg;
    private final DataSlotTankRestricted tank;
    private final DataSlotInt output;
    private final Map<EnumFacing, DataSlotOption<ItemStack>> covers;
    private boolean sentLoaded;
    private final float net$bdew$gendustry$power$TilePoweredEU$$ratio;
    private final int sinkTier;
    private final float net$bdew$gendustry$power$TilePoweredRF$$ratio;
    private volatile byte bitmap$0;
    
    private MachineMutagenProducer$ cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = MachineMutagenProducer$.MODULE$;
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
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
    
    public MachineMutagenProducer$ cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public DataSlotTankRestricted tank() {
        return this.tank;
    }
    
    public DataSlotInt output() {
        return this.output;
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
        if (this.func_70301_a(0).func_190926_b()) {
            return false;
        }
        this.output().$colon$eq((Object)BoxesRunTime.boxToInteger(MutagenSources$.MODULE$.getValue(this.func_70301_a(0))));
        this.func_70298_a(0, 1);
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
        return MutagenSources$.MODULE$.getValue(stack) > 0;
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return false;
    }
    
    public boolean isValidCover(final EnumFacing side, final ItemStack cover) {
        final Item func_77973_b = cover.func_77973_b();
        final ImportCover$ coverImport = Items$.MODULE$.coverImport();
        if (func_77973_b == null) {
            if (coverImport != null) {
                return false;
            }
        }
        else if (!func_77973_b.equals(coverImport)) {
            return false;
        }
        return true;
        b = false;
        return b;
    }
    
    public TileMutagenProducer() {
        TileWorker$class.$init$(this);
        TilePoweredRF$class.$init$(this);
        TilePoweredEU$class.$init$(this);
        TilePoweredTesla$class.$init$(this);
        TilePoweredForge$class.$init$(this);
        TileCoverable$class.$init$((TileCoverable)this);
        TileKeepData$class.$init$((TileKeepData)this);
        FluidPusher$class.$init$(this);
        this.tank = (DataSlotTankRestricted)new DataSlotTankRestricted("tank", (DataSlotContainerTicking)this, this.cfg().tankSize(), Fluids$.MODULE$.mutagen(), false, DataSlotTankRestricted$.MODULE$.apply$default$6()).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.GUI(), UpdateKind$.MODULE$.SAVE() }));
        this.output = (DataSlotInt)new DataSlotInt("output", (DataSlotContainer)this, DataSlotInt$.MODULE$.apply$default$3()).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE() }));
        this.addCapability(Capabilities$.MODULE$.CAP_FLUID_HANDLER(), (Object)this.tank());
        this.allowSided_$eq(true);
    }
}
