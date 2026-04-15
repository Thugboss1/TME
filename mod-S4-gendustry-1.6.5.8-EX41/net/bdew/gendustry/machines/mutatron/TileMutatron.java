// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.mutatron;

import net.minecraftforge.fluids.Fluid;
import net.bdew.lib.capabilities.Capabilities$;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Enumeration;
import net.bdew.lib.data.base.DataSlotContainer;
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
import net.bdew.lib.items.BaseItem;
import net.minecraft.item.Item;
import net.bdew.gendustry.config.Items$;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import scala.Option;
import scala.Some;
import forestry.api.apiculture.IBeeHousing;
import net.bdew.gendustry.forestry.GeneticsHelper$;
import com.mojang.authlib.GameProfile;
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
import net.minecraft.tileentity.TileEntity;
import scala.runtime.BoxedUnit;
import net.minecraft.item.ItemStack;
import net.bdew.lib.data.DataSlotOption;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.bdew.gendustry.compat.FakeMutatronBeeHousing;
import net.bdew.lib.data.DataSlotGameProfile;
import net.bdew.lib.data.DataSlotTankRestricted;
import scala.collection.Seq;
import scala.reflect.ScalaSignature;
import net.bdew.lib.block.TileKeepData;
import net.bdew.gendustry.api.blocks.IMutatron;
import net.bdew.lib.covers.TileCoverable;
import net.bdew.gendustry.power.TilePowered;
import net.bdew.gendustry.apiimpl.TileWorker;
import net.bdew.lib.power.TileItemProcessor;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rg\u0001B\u0001\u0003\u00015\u0011A\u0002V5mK6+H/\u0019;s_:T!a\u0001\u0003\u0002\u00115,H/\u0019;s_:T!!\u0002\u0004\u0002\u00115\f7\r[5oKNT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019\u0002\u0002\u0001\b\u00179\u0005:s&\u000e\t\u0003\u001fQi\u0011\u0001\u0005\u0006\u0003#I\tQ\u0001]8xKJT!a\u0005\u0005\u0002\u00071L'-\u0003\u0002\u0016!\t\tB+\u001b7f\u0013R,W\u000e\u0015:pG\u0016\u001c8o\u001c:\u0011\u0005]QR\"\u0001\r\u000b\u0005e1\u0011aB1qS&l\u0007\u000f\\\u0005\u00037a\u0011!\u0002V5mK^{'o[3s!\tir$D\u0001\u001f\u0015\t\tb!\u0003\u0002!=\tYA+\u001b7f!><XM]3e!\t\u0011S%D\u0001$\u0015\t!##\u0001\u0004d_Z,'o]\u0005\u0003M\r\u0012Q\u0002V5mK\u000e{g/\u001a:bE2,\u0007C\u0001\u0015.\u001b\u0005I#B\u0001\u0016,\u0003\u0019\u0011Gn\\2lg*\u0011AFB\u0001\u0004CBL\u0017B\u0001\u0018*\u0005%IU*\u001e;biJ|g\u000e\u0005\u00021g5\t\u0011G\u0003\u00023%\u0005)!\r\\8dW&\u0011A'\r\u0002\r)&dWmS3fa\u0012\u000bG/\u0019\t\u0003mej\u0011a\u000e\u0006\u0003qI\tAbY1qC\nLG.\u001b;jKNL!AO\u001c\u0003%\r\u000b\u0007/\u00192jY&$\u0018\u0010\u0015:pm&$WM\u001d\u0005\u0006y\u0001!\t!P\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003y\u0002\"a\u0010\u0001\u000e\u0003\tA\u0001\"\u0011\u0001\t\u0006\u0004%\tAQ\u0001\u0004G\u001a<W#A\"\u000f\u0005}\"\u0015BA#\u0003\u0003=i\u0015m\u00195j]\u0016lU\u000f^1ue>t\u0007\u0002C$\u0001\u0011\u0003\u0005\u000b\u0015B\"\u0002\t\r4w\r\t\u0005\b\u0013\u0002\u0011\r\u0011\"\u0001K\u0003-yW\u000f\u001e9viNcw\u000e^:\u0016\u0003-\u00032\u0001T)T\u001b\u0005i%B\u0001(P\u0003)\u0019w\u000e\u001c7fGRLwN\u001c\u0006\u0002!\u0006)1oY1mC&\u0011!+\u0014\u0002\u0004'\u0016\f\bC\u0001+V\u001b\u0005y\u0015B\u0001,P\u0005\rIe\u000e\u001e\u0005\u00071\u0002\u0001\u000b\u0011B&\u0002\u0019=,H\u000f];u'2|Go\u001d\u0011\b\u000bi\u0003\u0001\u0012A.\u0002\u000bMdw\u000e^:\u0011\u0005qkV\"\u0001\u0001\u0007\u000by\u0003\u0001\u0012A0\u0003\u000bMdw\u000e^:\u0014\u0005u\u0003\u0007C\u0001+b\u0013\t\u0011wJ\u0001\u0004B]f\u0014VM\u001a\u0005\u0006yu#\t\u0001\u001a\u000b\u00027\"9a-\u0018b\u0001\n\u00039\u0017!D5o\u0013:$\u0017N^5ek\u0006d\u0017'F\u0001T\u0011\u0019IW\f)A\u0005'\u0006q\u0011N\\%oI&4\u0018\u000eZ;bYF\u0002\u0003bB6^\u0005\u0004%\taZ\u0001\u000eS:Le\u000eZ5wS\u0012,\u0018\r\u001c\u001a\t\r5l\u0006\u0015!\u0003T\u00039Ig.\u00138eSZLG-^1me\u0001Bqa\\/C\u0002\u0013\u0005q-A\u0005j]2\u000b'm^1sK\"1\u0011/\u0018Q\u0001\nM\u000b!\"\u001b8MC\n<\u0018M]3!\u0011\u001d\u0019XL1A\u0005\u0002\u001d\fQb\\;u\u0013:$\u0017N^5ek\u0006d\u0007BB;^A\u0003%1+\u0001\bpkRLe\u000eZ5wS\u0012,\u0018\r\u001c\u0011\t\u000f]\u0004!\u0019!C\u0001q\u0006!A/\u00198l+\u0005I\bC\u0001>~\u001b\u0005Y(B\u0001?\u0013\u0003\u0011!\u0017\r^1\n\u0005y\\(A\u0006#bi\u0006\u001cFn\u001c;UC:\\'+Z:ue&\u001cG/\u001a3\t\u000f\u0005\u0005\u0001\u0001)A\u0005s\u0006)A/\u00198lA!I\u0011Q\u0001\u0001C\u0002\u0013\u0005\u0011qA\u0001\u000bY\u0006\u001cH\u000f\u00157bs\u0016\u0014XCAA\u0005!\rQ\u00181B\u0005\u0004\u0003\u001bY(a\u0005#bi\u0006\u001cFn\u001c;HC6,\u0007K]8gS2,\u0007\u0002CA\t\u0001\u0001\u0006I!!\u0003\u0002\u00171\f7\u000f\u001e)mCf,'\u000f\t\u0005\b\u0003+\u0001A\u0011AA\f\u0003A9W\r^*ju\u0016LeN^3oi>\u0014\u0018\u0010F\u0001T\u0011\u001d\tY\u0002\u0001C\u0001\u0003;\tAcZ3u)\u0006t7N\u0012:p[\u0012K'/Z2uS>tG\u0003BA\u0010\u0003_\u0001B!!\t\u0002,5\u0011\u00111\u0005\u0006\u0005\u0003K\t9#\u0001\u0004gYVLGm\u001d\u0006\u0004\u0003SQ\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0005\u0003[\t\u0019C\u0001\u0006J\r2,\u0018\u000e\u001a+b].D\u0001\"!\r\u0002\u001a\u0001\u0007\u00111G\u0001\u0004I&\u0014\b\u0003BA\u001b\u0003\u007fi!!a\u000e\u000b\t\u0005e\u00121H\u0001\u0005kRLGNC\u0002\u0002>)\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\t\u0005\u0005\u0013q\u0007\u0002\u000b\u000b:,XNR1dS:<\u0007bBA#\u0001\u0011\u0005\u0013qI\u0001\u000bO\u0016$\b+\u0019:f]R\fDCAA%!\u0011\tY%!\u0015\u000e\u0005\u00055#\u0002BA(\u0003w\tA!\u001b;f[&!\u00111KA'\u0005%IE/Z7Ti\u0006\u001c7\u000eC\u0004\u0002X\u0001!\t%a\u0012\u0002\u0015\u001d,G\u000fU1sK:$(\u0007C\u0004\u0002\\\u0001!\t%!\u0018\u0002\u0011\u001d,GoT<oKJ$\"!a\u0018\u0011\t\u0005\u0005\u0014qN\u0007\u0003\u0003GRA!!\u001a\u0002h\u00059\u0011-\u001e;iY&\u0014'\u0002BA5\u0003W\na!\\8kC:<'BAA7\u0003\r\u0019w.\\\u0005\u0005\u0003c\n\u0019GA\u0006HC6,\u0007K]8gS2,\u0007BCA;\u0001!\u0015\r\u0011\"\u0001\u0002x\u0005qa-Y6f\u0005\u0016,\u0007j\\;tS:<WCAA=!\u0011\tY(!!\u000e\u0005\u0005u$bAA@\r\u000511m\\7qCRLA!a!\u0002~\t1b)Y6f\u001bV$\u0018\r\u001e:p]\n+W\rS8vg&tw\r\u0003\u0006\u0002\b\u0002A\t\u0011)Q\u0005\u0003s\nqBZ1lK\n+W\rS8vg&tw\r\t\u0005\b\u0003\u0017\u0003A\u0011AAG\u0003!\u0019\u0017M\\*uCJ$XCAAH!\r!\u0016\u0011S\u0005\u0004\u0003'{%a\u0002\"p_2,\u0017M\u001c\u0005\b\u0003/\u0003A\u0011AAM\u0003!!(/_*uCJ$HCAAH\u0011\u001d\ti\n\u0001C!\u0003?\u000b!#[:Ji\u0016lg+\u00197jI\u001a{'o\u00157piR1\u0011qRAQ\u0003KCq!a)\u0002\u001c\u0002\u00071+\u0001\u0003tY>$\b\u0002CAT\u00037\u0003\r!!\u0013\u0002\u000bM$\u0018mY6\t\u000f\u0005-\u0006\u0001\"\u0011\u0002.\u0006q1-\u00198FqR\u0014\u0018m\u0019;Ji\u0016lG\u0003CAH\u0003_\u000b\t,a-\t\u000f\u0005\r\u0016\u0011\u0016a\u0001'\"A\u0011qJAU\u0001\u0004\tI\u0005\u0003\u0005\u00026\u0006%\u0006\u0019AA\u001a\u0003\u0011\u0019\u0018\u000eZ3\t\u000f\u0005e\u0006\u0001\"\u0011\u0002<\u0006a\u0011n\u001d,bY&$7i\u001c<feR1\u0011qRA_\u0003\u007fC\u0001\"!.\u00028\u0002\u0007\u00111\u0007\u0005\t\u0003\u0003\f9\f1\u0001\u0002J\u0005)1m\u001c<fe\u0002")
public class TileMutatron extends TileItemProcessor implements TileWorker, TilePowered, TileCoverable, IMutatron, TileKeepData
{
    private MachineMutatron$ cfg;
    private final Seq<Object> outputSlots;
    private final DataSlotTankRestricted tank;
    private final DataSlotGameProfile lastPlayer;
    private FakeMutatronBeeHousing fakeBeeHousing;
    private volatile TileMutatron$slots$ slots$module;
    private final Map<EnumFacing, DataSlotOption<ItemStack>> covers;
    private boolean sentLoaded;
    private final float net$bdew$gendustry$power$TilePoweredEU$$ratio;
    private final int sinkTier;
    private final float net$bdew$gendustry$power$TilePoweredRF$$ratio;
    private volatile byte bitmap$0;
    
    private MachineMutatron$ cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = MachineMutatron$.MODULE$;
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
        }
    }
    
    private TileMutatron$slots$ slots$lzycompute() {
        synchronized (this) {
            if (this.slots$module == null) {
                this.slots$module = new Object(this) {
                    private final int inIndividual1 = 0;
                    private final int inIndividual2 = 1;
                    private final int inLabware = 3;
                    private final int outIndividual = 2;
                    
                    public int inIndividual1() {
                        return this.inIndividual1;
                    }
                    
                    public int inIndividual2() {
                        return this.inIndividual2;
                    }
                    
                    public int inLabware() {
                        return this.inLabware;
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
    
    private FakeMutatronBeeHousing fakeBeeHousing$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.fakeBeeHousing = new FakeMutatronBeeHousing((TileEntity)this);
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.fakeBeeHousing;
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
            if ((byte)(this.bitmap$0 & 0x4) == 0) {
                this.net$bdew$gendustry$power$TilePoweredEU$$ratio = TilePoweredEU$class.net$bdew$gendustry$power$TilePoweredEU$$ratio(this);
                this.bitmap$0 |= 0x4;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$gendustry$power$TilePoweredEU$$ratio;
        }
    }
    
    public float net$bdew$gendustry$power$TilePoweredEU$$ratio() {
        return ((byte)(this.bitmap$0 & 0x4) == 0) ? this.net$bdew$gendustry$power$TilePoweredEU$$ratio$lzycompute() : this.net$bdew$gendustry$power$TilePoweredEU$$ratio;
    }
    
    private int sinkTier$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x8) == 0) {
                this.sinkTier = TilePoweredEU$class.sinkTier(this);
                this.bitmap$0 |= 0x8;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.sinkTier;
        }
    }
    
    public int sinkTier() {
        return ((byte)(this.bitmap$0 & 0x8) == 0) ? this.sinkTier$lzycompute() : this.sinkTier;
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
            if ((byte)(this.bitmap$0 & 0x10) == 0) {
                this.net$bdew$gendustry$power$TilePoweredRF$$ratio = TilePoweredRF$class.net$bdew$gendustry$power$TilePoweredRF$$ratio(this);
                this.bitmap$0 |= 0x10;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$gendustry$power$TilePoweredRF$$ratio;
        }
    }
    
    public float net$bdew$gendustry$power$TilePoweredRF$$ratio() {
        return ((byte)(this.bitmap$0 & 0x10) == 0) ? this.net$bdew$gendustry$power$TilePoweredRF$$ratio$lzycompute() : this.net$bdew$gendustry$power$TilePoweredRF$$ratio;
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
    
    public MachineMutatron$ cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public Seq<Object> outputSlots() {
        return this.outputSlots;
    }
    
    public TileMutatron$slots$ slots() {
        return (this.slots$module == null) ? this.slots$lzycompute() : this.slots$module;
    }
    
    public DataSlotTankRestricted tank() {
        return this.tank;
    }
    
    public DataSlotGameProfile lastPlayer() {
        return this.lastPlayer;
    }
    
    public int func_70302_i_() {
        return 4;
    }
    
    public IFluidTank getTankFromDirection(final EnumFacing dir) {
        return (IFluidTank)this.tank();
    }
    
    public ItemStack getParent1() {
        return this.func_70301_a(this.slots().inIndividual1());
    }
    
    public ItemStack getParent2() {
        return this.func_70301_a(this.slots().inIndividual2());
    }
    
    public GameProfile getOwner() {
        return (GameProfile)this.lastPlayer().value();
    }
    
    public FakeMutatronBeeHousing fakeBeeHousing() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.fakeBeeHousing$lzycompute() : this.fakeBeeHousing;
    }
    
    public boolean canStart() {
        return !this.func_70301_a(this.slots().inIndividual1()).func_190926_b() && !this.func_70301_a(this.slots().inIndividual2()).func_190926_b() && !this.func_70301_a(this.slots().inLabware()).func_190926_b() && this.tank().getFluidAmount() >= this.cfg().mutagenPerItem();
    }
    
    public boolean tryStart() {
        if (this.canStart()) {
            final ItemStack out = GeneticsHelper$.MODULE$.getMutationResult(this.func_70301_a(this.slots().inIndividual1()), this.func_70301_a(this.slots().inIndividual2()), (IBeeHousing)this.fakeBeeHousing());
            this.output().$colon$eq((Option)new Some((Object)out));
            this.tank().drainInternal(this.cfg().mutagenPerItem(), true);
            if (this.lastPlayer().value() != null) {
                GeneticsHelper$.MODULE$.addMutationToTracker(this.inv()[this.slots().inIndividual1()], this.inv()[this.slots().inIndividual2()], out, (GameProfile)DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.lastPlayer()), this.field_145850_b);
            }
            this.func_70298_a(this.slots().inIndividual1(), 1);
            this.func_70298_a(this.slots().inIndividual2(), 1);
            if (this.field_145850_b.field_73012_v.nextInt(100) < this.cfg().labwareConsumeChance()) {
                this.func_70298_a(this.slots().inLabware(), 1);
            }
            else {
                final BoxedUnit unit = BoxedUnit.UNIT;
            }
            return true;
        }
        return false;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        if (this.slots().inIndividual1() == slot) {
            return GeneticsHelper$.MODULE$.isPotentialMutationPair(stack, this.func_70301_a(this.slots().inIndividual2()), (IBeeHousing)this.fakeBeeHousing());
        }
        if (this.slots().inIndividual2() == slot) {
            return GeneticsHelper$.MODULE$.isPotentialMutationPair(this.func_70301_a(this.slots().inIndividual1()), stack, (IBeeHousing)this.fakeBeeHousing());
        }
        if (this.slots().inLabware() == slot) {
            final Item func_77973_b = stack.func_77973_b();
            final BaseItem labware = Items$.MODULE$.labware();
            if (func_77973_b == null) {
                if (labware != null) {
                    return false;
                }
            }
            else if (!func_77973_b.equals(labware)) {
                return false;
            }
            return true;
            b = false;
            return b;
        }
        return false;
    }
    
    public boolean func_180461_b(final int slot, final ItemStack item, final EnumFacing side) {
        return slot == this.slots().outIndividual();
    }
    
    public boolean isValidCover(final EnumFacing side, final ItemStack cover) {
        return true;
    }
    
    public TileMutatron() {
        TileWorker$class.$init$(this);
        TilePoweredRF$class.$init$(this);
        TilePoweredEU$class.$init$(this);
        TilePoweredTesla$class.$init$(this);
        TilePoweredForge$class.$init$(this);
        TileCoverable$class.$init$((TileCoverable)this);
        TileKeepData$class.$init$((TileKeepData)this);
        this.outputSlots = (Seq<Object>)Seq$.MODULE$.apply((Seq)Predef$.MODULE$.wrapIntArray(new int[] { this.slots().outIndividual() }));
        final String x$1 = "tank";
        final TileMutatron x$2 = this;
        final int x$3 = this.cfg().tankSize();
        final Fluid x$4 = Fluids$.MODULE$.mutagen();
        final boolean x$5 = false;
        final boolean x$6 = DataSlotTankRestricted$.MODULE$.apply$default$5();
        this.tank = new DataSlotTankRestricted(x$1, (DataSlotContainerTicking)x$2, x$3, x$4, x$6, x$5);
        this.lastPlayer = (DataSlotGameProfile)new DataSlotGameProfile("player", (DataSlotContainer)this).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE() }));
        this.addCapability(Capabilities$.MODULE$.CAP_FLUID_HANDLER(), (Object)this.tank());
        this.allowSided_$eq(true);
    }
}
