// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.extractor;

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
import net.bdew.lib.items.BaseItem;
import net.minecraft.item.Item;
import net.bdew.gendustry.config.Items$;
import net.bdew.gendustry.fluids.LiquidDNASources$;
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

@ScalaSignature(bytes = "\u0006\u0001\u0005uc\u0001B\u0001\u0003\u00015\u0011Q\u0002V5mK\u0016CHO]1di>\u0014(BA\u0002\u0005\u0003%)\u0007\u0010\u001e:bGR|'O\u0003\u0002\u0006\r\u0005AQ.Y2iS:,7O\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0005\u0001\u001dYa\u0012eJ\u00172!\tyA#D\u0001\u0011\u0015\t\t\"#A\u0003q_^,'O\u0003\u0002\u0014\u0011\u0005\u0019A.\u001b2\n\u0005U\u0001\"!\u0005+jY\u0016\u0014\u0015m]3Qe>\u001cWm]:peB\u0011qCG\u0007\u00021)\u0011\u0011DB\u0001\bCBL\u0017.\u001c9m\u0013\tY\u0002D\u0001\u0006US2,wk\u001c:lKJ\u0004\"!H\u0010\u000e\u0003yQ!!\u0005\u0004\n\u0005\u0001r\"a\u0003+jY\u0016\u0004vn^3sK\u0012\u0004\"AI\u0013\u000e\u0003\rR!\u0001\n\n\u0002\r\r|g/\u001a:t\u0013\t13EA\u0007US2,7i\u001c<fe\u0006\u0014G.\u001a\t\u0003Q-j\u0011!\u000b\u0006\u0003UI\tQA\u00197pG.L!\u0001L\u0015\u0003\u0019QKG.Z&fKB$\u0015\r^1\u0011\u00059zS\"\u0001\u0003\n\u0005A\"!a\u0003$mk&$\u0007+^:iKJ\u0004\"AM\u001b\u000e\u0003MR!\u0001\u000e\n\u0002\u0019\r\f\u0007/\u00192jY&$\u0018.Z:\n\u0005Y\u001a$AE\"ba\u0006\u0014\u0017\u000e\\5usB\u0013xN^5eKJDQ\u0001\u000f\u0001\u0005\u0002e\na\u0001P5oSRtD#\u0001\u001e\u0011\u0005m\u0002Q\"\u0001\u0002\t\u0011u\u0002\u0001R1A\u0005\u0002y\n1a\u00194h+\u0005ydBA\u001eA\u0013\t\t%!\u0001\tNC\u000eD\u0017N\\3FqR\u0014\u0018m\u0019;pe\"A1\t\u0001E\u0001B\u0003&q(\u0001\u0003dM\u001e\u0004s!B#\u0001\u0011\u00031\u0015!B:m_R\u001c\bCA$I\u001b\u0005\u0001a!B%\u0001\u0011\u0003Q%!B:m_R\u001c8C\u0001%L!\tau*D\u0001N\u0015\u0005q\u0015!B:dC2\f\u0017B\u0001)N\u0005\u0019\te.\u001f*fM\")\u0001\b\u0013C\u0001%R\ta\tC\u0004U\u0011\n\u0007I\u0011A+\u0002\u0019%t\u0017J\u001c3jm&$W/\u00197\u0016\u0003Y\u0003\"\u0001T,\n\u0005ak%aA%oi\"1!\f\u0013Q\u0001\nY\u000bQ\"\u001b8J]\u0012Lg/\u001b3vC2\u0004\u0003b\u0002/I\u0005\u0004%\t!V\u0001\nS:d\u0015MY<be\u0016DaA\u0018%!\u0002\u00131\u0016AC5o\u0019\u0006\u0014w/\u0019:fA!9\u0001\r\u0001b\u0001\n\u0003\t\u0017\u0001\u0002;b].,\u0012A\u0019\t\u0003G\u001al\u0011\u0001\u001a\u0006\u0003KJ\tA\u0001Z1uC&\u0011q\r\u001a\u0002\u0017\t\u0006$\u0018m\u00157piR\u000bgn\u001b*fgR\u0014\u0018n\u0019;fI\"1\u0011\u000e\u0001Q\u0001\n\t\fQ\u0001^1oW\u0002Bqa\u001b\u0001C\u0002\u0013\u0005A.\u0001\u0004pkR\u0004X\u000f^\u000b\u0002[B\u00111M\\\u0005\u0003_\u0012\u00141\u0002R1uCNcw\u000e^%oi\"1\u0011\u000f\u0001Q\u0001\n5\fqa\\;uaV$\b\u0005C\u0003t\u0001\u0011\u0005A/\u0001\thKR\u001c\u0016N_3J]Z,g\u000e^8ssR\ta\u000bC\u0003w\u0001\u0011\u0005q/\u0001\u000bhKR$\u0016M\\6Ge>lG)\u001b:fGRLwN\u001c\u000b\u0004q\u0006\u0005\u0001CA=\u007f\u001b\u0005Q(BA>}\u0003\u00191G.^5eg*\u0011QPC\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\ty(P\u0001\u0006J\r2,\u0018\u000e\u001a+b].Dq!a\u0001v\u0001\u0004\t)!A\u0002eSJ\u0004B!a\u0002\u0002\u00125\u0011\u0011\u0011\u0002\u0006\u0005\u0003\u0017\ti!\u0001\u0003vi&d'bAA\b\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0005\u0003'\tIA\u0001\u0006F]Vlg)Y2j]\u001eDq!a\u0006\u0001\t\u0003\tI\"A\u0005jg^{'o[5oOR\u0011\u00111\u0004\t\u0004\u0019\u0006u\u0011bAA\u0010\u001b\n9!i\\8mK\u0006t\u0007bBA\u0012\u0001\u0011\u0005\u0011\u0011D\u0001\tiJL8\u000b^1si\"9\u0011q\u0005\u0001\u0005\u0002\u0005e\u0011!\u0003;ss\u001aKg.[:i\u0011\u001d\tY\u0003\u0001C!\u0003[\t!#[:Ji\u0016lg+\u00197jI\u001a{'o\u00157piR1\u00111DA\u0018\u0003gAq!!\r\u0002*\u0001\u0007a+\u0001\u0003tY>$\b\u0002CA\u001b\u0003S\u0001\r!a\u000e\u0002\u000bM$\u0018mY6\u0011\t\u0005e\u0012qH\u0007\u0003\u0003wQA!!\u0010\u0002\u000e\u0005!\u0011\u000e^3n\u0013\u0011\t\t%a\u000f\u0003\u0013%#X-\\*uC\u000e\\\u0007bBA#\u0001\u0011\u0005\u0013qI\u0001\u000fG\u0006tW\t\u001f;sC\u000e$\u0018\n^3n)!\tY\"!\u0013\u0002L\u00055\u0003bBA\u0019\u0003\u0007\u0002\rA\u0016\u0005\t\u0003{\t\u0019\u00051\u0001\u00028!A\u0011qJA\"\u0001\u0004\t)!\u0001\u0003tS\u0012,\u0007bBA*\u0001\u0011\u0005\u0013QK\u0001\rSN4\u0016\r\\5e\u0007>4XM\u001d\u000b\u0007\u00037\t9&!\u0017\t\u0011\u0005=\u0013\u0011\u000ba\u0001\u0003\u000bA\u0001\"a\u0017\u0002R\u0001\u0007\u0011qG\u0001\u0006G>4XM\u001d")
public class TileExtractor extends TileBaseProcessor implements TileWorker, TilePowered, TileCoverable, TileKeepData, FluidPusher
{
    private MachineExtractor$ cfg;
    private final DataSlotTankRestricted tank;
    private final DataSlotInt output;
    private volatile TileExtractor$slots$ slots$module;
    private final Map<EnumFacing, DataSlotOption<ItemStack>> covers;
    private boolean sentLoaded;
    private final float net$bdew$gendustry$power$TilePoweredEU$$ratio;
    private final int sinkTier;
    private final float net$bdew$gendustry$power$TilePoweredRF$$ratio;
    private volatile byte bitmap$0;
    
    private MachineExtractor$ cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = MachineExtractor$.MODULE$;
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
        }
    }
    
    private TileExtractor$slots$ slots$lzycompute() {
        synchronized (this) {
            if (this.slots$module == null) {
                this.slots$module = new Object(this) {
                    private final int inIndividual = 0;
                    private final int inLabware = 1;
                    
                    public int inIndividual() {
                        return this.inIndividual;
                    }
                    
                    public int inLabware() {
                        return this.inLabware;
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
    
    public MachineExtractor$ cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public TileExtractor$slots$ slots() {
        return (this.slots$module == null) ? this.slots$lzycompute() : this.slots$module;
    }
    
    public DataSlotTankRestricted tank() {
        return this.tank;
    }
    
    public DataSlotInt output() {
        return this.output;
    }
    
    public int func_70302_i_() {
        return 2;
    }
    
    public IFluidTank getTankFromDirection(final EnumFacing dir) {
        return (IFluidTank)this.tank();
    }
    
    public boolean isWorking() {
        return BoxesRunTime.unboxToInt(DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.output())) > 0;
    }
    
    public boolean tryStart() {
        if (this.func_70301_a(this.slots().inIndividual()).func_190926_b() || this.func_70301_a(this.slots().inLabware()).func_190926_b()) {
            return false;
        }
        this.output().$colon$eq((Object)BoxesRunTime.boxToInteger(LiquidDNASources$.MODULE$.getValue(this.func_70301_a(0))));
        if (this.field_145850_b.field_73012_v.nextInt(100) < this.cfg().labwareConsumeChance()) {
            this.func_70298_a(this.slots().inLabware(), 1);
        }
        else {
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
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
        boolean b;
        if (this.slots().inIndividual() == slot) {
            b = (LiquidDNASources$.MODULE$.getValue(stack) > 0);
        }
        else if (this.slots().inLabware() == slot) {
            final Item func_77973_b = stack.func_77973_b();
            final BaseItem labware = Items$.MODULE$.labware();
            boolean b2 = false;
            Label_0083: {
                Label_0082: {
                    if (func_77973_b == null) {
                        if (labware != null) {
                            break Label_0082;
                        }
                    }
                    else if (!func_77973_b.equals(labware)) {
                        break Label_0082;
                    }
                    b2 = true;
                    break Label_0083;
                }
                b2 = false;
            }
            b = b2;
        }
        else {
            b = false;
        }
        return b;
    }
    
    public boolean func_180461_b(final int slot, final ItemStack item, final EnumFacing side) {
        return false;
    }
    
    public boolean isValidCover(final EnumFacing side, final ItemStack cover) {
        return true;
    }
    
    public TileExtractor() {
        TileWorker$class.$init$(this);
        TilePoweredRF$class.$init$(this);
        TilePoweredEU$class.$init$(this);
        TilePoweredTesla$class.$init$(this);
        TilePoweredForge$class.$init$(this);
        TileCoverable$class.$init$((TileCoverable)this);
        TileKeepData$class.$init$((TileKeepData)this);
        FluidPusher$class.$init$(this);
        this.tank = (DataSlotTankRestricted)new DataSlotTankRestricted("tank", (DataSlotContainerTicking)this, this.cfg().tankSize(), Fluids$.MODULE$.dna(), false, DataSlotTankRestricted$.MODULE$.apply$default$6()).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.GUI(), UpdateKind$.MODULE$.SAVE() }));
        this.output = (DataSlotInt)new DataSlotInt("output", (DataSlotContainer)this, DataSlotInt$.MODULE$.apply$default$3()).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE() }));
        this.addCapability(Capabilities$.MODULE$.CAP_FLUID_HANDLER(), (Object)this.tank());
        this.allowSided_$eq(true);
    }
}
