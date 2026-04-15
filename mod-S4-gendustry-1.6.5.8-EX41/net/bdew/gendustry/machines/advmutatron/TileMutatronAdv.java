// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.advmutatron;

import net.minecraftforge.fluids.Fluid;
import net.bdew.lib.capabilities.Capabilities$;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Enumeration;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.data.base.DataSlotContainerTicking;
import net.bdew.lib.data.DataSlotTankRestricted$;
import net.bdew.gendustry.config.Fluids$;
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
import scala.collection.TraversableOnce;
import scala.collection.JavaConverters$;
import scala.collection.immutable.IndexedSeq$;
import scala.collection.TraversableLike;
import forestry.api.apiculture.IBeeHousing;
import net.bdew.gendustry.forestry.GeneticsHelper$;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import com.mojang.authlib.GameProfile;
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
import scala.Predef$;
import scala.runtime.RichInt$;
import scala.collection.immutable.Range;
import scala.runtime.BoxedUnit;
import net.minecraft.item.ItemStack;
import net.bdew.lib.data.DataSlotOption;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.bdew.gendustry.compat.FakeMutatronBeeHousing;
import net.bdew.lib.data.DataSlotGameProfile;
import net.bdew.lib.data.DataSlotInt;
import net.bdew.lib.data.DataSlotTankRestricted;
import scala.collection.Seq;
import scala.reflect.ScalaSignature;
import net.bdew.lib.block.TileKeepData;
import net.bdew.lib.covers.TileCoverable;
import net.bdew.gendustry.api.blocks.IAdvancedMutatron;
import net.bdew.gendustry.power.TilePowered;
import net.bdew.gendustry.apiimpl.TileWorker;
import net.bdew.lib.power.TileItemProcessor;

@ScalaSignature(bytes = "\u0006\u0001\tUa\u0001B\u0001\u0003\u00015\u0011q\u0002V5mK6+H/\u0019;s_:\fEM\u001e\u0006\u0003\u0007\u0011\t1\"\u00193w[V$\u0018\r\u001e:p]*\u0011QAB\u0001\t[\u0006\u001c\u0007.\u001b8fg*\u0011q\u0001C\u0001\nO\u0016tG-^:uefT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001MA\u0001A\u0004\f\u001dC%zS\u0007\u0005\u0002\u0010)5\t\u0001C\u0003\u0002\u0012%\u0005)\u0001o\\<fe*\u00111\u0003C\u0001\u0004Y&\u0014\u0017BA\u000b\u0011\u0005E!\u0016\u000e\\3Ji\u0016l\u0007K]8dKN\u001cxN\u001d\t\u0003/ii\u0011\u0001\u0007\u0006\u00033\u0019\tq!\u00199jS6\u0004H.\u0003\u0002\u001c1\tQA+\u001b7f/>\u00148.\u001a:\u0011\u0005uyR\"\u0001\u0010\u000b\u0005E1\u0011B\u0001\u0011\u001f\u0005-!\u0016\u000e\\3Q_^,'/\u001a3\u0011\u0005\t:S\"A\u0012\u000b\u0005\u0011*\u0013A\u00022m_\u000e\\7O\u0003\u0002'\r\u0005\u0019\u0011\r]5\n\u0005!\u001a#!E%BIZ\fgnY3e\u001bV$\u0018\r\u001e:p]B\u0011!&L\u0007\u0002W)\u0011AFE\u0001\u0007G>4XM]:\n\u00059Z#!\u0004+jY\u0016\u001cuN^3sC\ndW\r\u0005\u00021g5\t\u0011G\u0003\u00023%\u0005)!\r\\8dW&\u0011A'\r\u0002\r)&dWmS3fa\u0012\u000bG/\u0019\t\u0003mej\u0011a\u000e\u0006\u0003qI\tAbY1qC\nLG.\u001b;jKNL!AO\u001c\u0003%\r\u000b\u0007/\u00192jY&$\u0018\u0010\u0015:pm&$WM\u001d\u0005\u0006y\u0001!\t!P\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003y\u0002\"a\u0010\u0001\u000e\u0003\tA\u0001\"\u0011\u0001\t\u0006\u0004%\tAQ\u0001\u0004G\u001a<W#A\"\u000f\u0005}\"\u0015BA#\u0003\u0003Ii\u0015m\u00195j]\u0016lU\u000f^1ue>t\u0017\t\u001a<\t\u0011\u001d\u0003\u0001\u0012!Q!\n\r\u000bAa\u00194hA!9\u0011\n\u0001b\u0001\n\u0003Q\u0015aC8viB,Ho\u00157piN,\u0012a\u0013\t\u0004\u0019F\u001bV\"A'\u000b\u00059{\u0015AC2pY2,7\r^5p]*\t\u0001+A\u0003tG\u0006d\u0017-\u0003\u0002S\u001b\n\u00191+Z9\u0011\u0005Q+V\"A(\n\u0005Y{%aA%oi\"1\u0001\f\u0001Q\u0001\n-\u000bAb\\;uaV$8\u000b\\8ug\u0002:QA\u0017\u0001\t\u0002m\u000bQa\u001d7piN\u0004\"\u0001X/\u000e\u0003\u00011QA\u0018\u0001\t\u0002}\u0013Qa\u001d7piN\u001c\"!\u00181\u0011\u0005Q\u000b\u0017B\u00012P\u0005\u0019\te.\u001f*fM\")A(\u0018C\u0001IR\t1\fC\u0004g;\n\u0007I\u0011A4\u0002\u001b%t\u0017J\u001c3jm&$W/\u001972+\u0005\u0019\u0006BB5^A\u0003%1+\u0001\bj]&sG-\u001b<jIV\fG.\r\u0011\t\u000f-l&\u0019!C\u0001O\u0006i\u0011N\\%oI&4\u0018\u000eZ;bYJBa!\\/!\u0002\u0013\u0019\u0016AD5o\u0013:$\u0017N^5ek\u0006d'\u0007\t\u0005\b_v\u0013\r\u0011\"\u0001h\u0003%Ig\u000eT1co\u0006\u0014X\r\u0003\u0004r;\u0002\u0006IaU\u0001\u000bS:d\u0015MY<be\u0016\u0004\u0003bB:^\u0005\u0004%\taZ\u0001\u000e_V$\u0018J\u001c3jm&$W/\u00197\t\rUl\u0006\u0015!\u0003T\u00039yW\u000f^%oI&4\u0018\u000eZ;bY\u0002Bqa^/C\u0002\u0013\u0005\u00010A\u0005tK2,7\r^8sgV\t\u0011\u0010E\u0002{\u0003\u0003q!a\u001f@\u000e\u0003qT!!`'\u0002\u0013%lW.\u001e;bE2,\u0017BA@}\u0003\u0015\u0011\u0016M\\4f\u0013\u0011\t\u0019!!\u0002\u0003\u0013%s7\r\\;tSZ,'BA@}\u0011\u001d\tI!\u0018Q\u0001\ne\f!b]3mK\u000e$xN]:!\u0011%\ti\u0001\u0001b\u0001\n\u0003\ty!\u0001\u0003uC:\\WCAA\t!\u0011\t\u0019\"!\u0007\u000e\u0005\u0005U!bAA\f%\u0005!A-\u0019;b\u0013\u0011\tY\"!\u0006\u0003-\u0011\u000bG/Y*m_R$\u0016M\\6SKN$(/[2uK\u0012D\u0001\"a\b\u0001A\u0003%\u0011\u0011C\u0001\u0006i\u0006t7\u000e\t\u0005\n\u0003G\u0001!\u0019!C\u0001\u0003K\t\u0001c]3mK\u000e$X\rZ'vi\u0006$\u0018n\u001c8\u0016\u0005\u0005\u001d\u0002\u0003BA\n\u0003SIA!a\u000b\u0002\u0016\tYA)\u0019;b'2|G/\u00138u\u0011!\ty\u0003\u0001Q\u0001\n\u0005\u001d\u0012!E:fY\u0016\u001cG/\u001a3NkR\fG/[8oA!I\u00111\u0007\u0001C\u0002\u0013\u0005\u0011QG\u0001\u000bY\u0006\u001cH\u000f\u00157bs\u0016\u0014XCAA\u001c!\u0011\t\u0019\"!\u000f\n\t\u0005m\u0012Q\u0003\u0002\u0014\t\u0006$\u0018m\u00157pi\u001e\u000bW.\u001a)s_\u001aLG.\u001a\u0005\t\u0003\u007f\u0001\u0001\u0015!\u0003\u00028\u0005YA.Y:u!2\f\u00170\u001a:!\u0011\u001d\t\u0019\u0005\u0001C\u0001\u0003\u000b\n\u0001cZ3u'&TX-\u00138wK:$xN]=\u0015\u0003MCq!!\u0013\u0001\t\u0003\nY%\u0001\u0006hKR\u0004\u0016M]3oiF\"\"!!\u0014\u0011\t\u0005=\u0013\u0011L\u0007\u0003\u0003#RA!a\u0015\u0002V\u0005!\u0011\u000e^3n\u0015\r\t9FC\u0001\n[&tWm\u0019:bMRLA!a\u0017\u0002R\tI\u0011\n^3n'R\f7m\u001b\u0005\b\u0003?\u0002A\u0011IA&\u0003)9W\r\u001e)be\u0016tGO\r\u0005\b\u0003G\u0002A\u0011IA3\u0003!9W\r^(x]\u0016\u0014HCAA4!\u0011\tI'a\u001e\u000e\u0005\u0005-$\u0002BA7\u0003_\nq!Y;uQ2L'M\u0003\u0003\u0002r\u0005M\u0014AB7pU\u0006twM\u0003\u0002\u0002v\u0005\u00191m\\7\n\t\u0005e\u00141\u000e\u0002\f\u000f\u0006lW\r\u0015:pM&dW\r\u0003\u0006\u0002~\u0001A)\u0019!C\u0001\u0003\u007f\naBZ1lK\n+W\rS8vg&tw-\u0006\u0002\u0002\u0002B!\u00111QAE\u001b\t\t)IC\u0002\u0002\b\u001a\taaY8na\u0006$\u0018\u0002BAF\u0003\u000b\u0013aCR1lK6+H/\u0019;s_:\u0014U-\u001a%pkNLgn\u001a\u0005\u000b\u0003\u001f\u0003\u0001\u0012!Q!\n\u0005\u0005\u0015a\u00044bW\u0016\u0014U-\u001a%pkNLgn\u001a\u0011\t\u000f\u0005M\u0005\u0001\"\u0011\u0002\u0016\u0006IQ.\u0019:l\t&\u0014H/\u001f\u000b\u0003\u0003/\u00032\u0001VAM\u0013\r\tYj\u0014\u0002\u0005+:LG\u000fC\u0004\u0002 \u0002!\t!!&\u0002\u001fU\u0004H-\u0019;f'\u0016dWm\u0019;peNDq!a)\u0001\t\u0003\n)+A\u0006tKRlU\u000f^1uS>tG\u0003BAL\u0003OCq!!+\u0002\"\u0002\u00071+\u0001\u0005nkR\fG/[8o\u0011\u001d\ti\u000b\u0001C!\u0003_\u000bAcZ3u!>\u001c8/\u001b2mK6+H/\u0019;j_:\u001cHCAAY!!\t\u0019,!0\u0002B\u00065SBAA[\u0015\u0011\t9,!/\u0002\tU$\u0018\u000e\u001c\u0006\u0003\u0003w\u000bAA[1wC&!\u0011qXA[\u0005\ri\u0015\r\u001d\t\u0005\u0003\u0007\fI-\u0004\u0002\u0002F*!\u0011qYA]\u0003\u0011a\u0017M\\4\n\t\u0005-\u0017Q\u0019\u0002\b\u0013:$XmZ3s\u0011\u001d\ty\r\u0001C\u0001\u0003#\f\u0001bY1o'R\f'\u000f^\u000b\u0003\u0003'\u00042\u0001VAk\u0013\r\t9n\u0014\u0002\b\u0005>|G.Z1o\u0011\u001d\tY\u000e\u0001C\u0001\u0003;\f\u0001\u0002\u001e:z'R\f'\u000f\u001e\u000b\u0003\u0003'Dq!!9\u0001\t\u0003\ni.A\u0005uef4\u0015N\\5tQ\"9\u0011Q\u001d\u0001\u0005B\u0005\u001d\u0018AE5t\u0013R,WNV1mS\u00124uN]*m_R$b!a5\u0002j\u00065\bbBAv\u0003G\u0004\raU\u0001\u0005g2|G\u000f\u0003\u0005\u0002p\u0006\r\b\u0019AA'\u0003\u0015\u0019H/Y2l\u0011\u001d\t\u0019\u0010\u0001C!\u0003k\fabY1o\u000bb$(/Y2u\u0013R,W\u000e\u0006\u0005\u0002T\u0006]\u0018\u0011`A~\u0011\u001d\tY/!=A\u0002MC\u0001\"a\u0015\u0002r\u0002\u0007\u0011Q\n\u0005\t\u0003{\f\t\u00101\u0001\u0002\u0000\u0006!1/\u001b3f!\u0011\u0011\tA!\u0002\u000e\u0005\t\r!\u0002BA\\\u0003+JAAa\u0002\u0003\u0004\tQQI\\;n\r\u0006\u001c\u0017N\\4\t\u000f\t-\u0001\u0001\"\u0011\u0003\u000e\u0005a\u0011n\u001d,bY&$7i\u001c<feR1\u00111\u001bB\b\u0005#A\u0001\"!@\u0003\n\u0001\u0007\u0011q \u0005\t\u0005'\u0011I\u00011\u0001\u0002N\u0005)1m\u001c<fe\u0002")
public class TileMutatronAdv extends TileItemProcessor implements TileWorker, TilePowered, IAdvancedMutatron, TileCoverable, TileKeepData
{
    private MachineMutatronAdv$ cfg;
    private final Seq<Object> outputSlots;
    private final DataSlotTankRestricted tank;
    private final DataSlotInt selectedMutation;
    private final DataSlotGameProfile lastPlayer;
    private FakeMutatronBeeHousing fakeBeeHousing;
    private volatile TileMutatronAdv$slots$ slots$module;
    private final Map<EnumFacing, DataSlotOption<ItemStack>> covers;
    private boolean sentLoaded;
    private final float net$bdew$gendustry$power$TilePoweredEU$$ratio;
    private final int sinkTier;
    private final float net$bdew$gendustry$power$TilePoweredRF$$ratio;
    private volatile byte bitmap$0;
    
    private MachineMutatronAdv$ cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = MachineMutatronAdv$.MODULE$;
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
        }
    }
    
    private TileMutatronAdv$slots$ slots$lzycompute() {
        synchronized (this) {
            if (this.slots$module == null) {
                this.slots$module = new Object(this) {
                    private final int inIndividual1 = 0;
                    private final int inIndividual2 = 1;
                    private final int inLabware = 3;
                    private final int outIndividual = 2;
                    private final Range.Inclusive selectors = RichInt$.MODULE$.to$extension0(Predef$.MODULE$.intWrapper(4), 9);
                    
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
                    
                    public Range.Inclusive selectors() {
                        return this.selectors;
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
    
    public MachineMutatronAdv$ cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public Seq<Object> outputSlots() {
        return this.outputSlots;
    }
    
    public TileMutatronAdv$slots$ slots() {
        return (this.slots$module == null) ? this.slots$lzycompute() : this.slots$module;
    }
    
    public DataSlotTankRestricted tank() {
        return this.tank;
    }
    
    public DataSlotInt selectedMutation() {
        return this.selectedMutation;
    }
    
    public DataSlotGameProfile lastPlayer() {
        return this.lastPlayer;
    }
    
    public int func_70302_i_() {
        return 10;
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
    
    public void func_70296_d() {
        this.updateSelectors();
        super.func_70296_d();
    }
    
    public void updateSelectors() {
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K && !this.isWorking()) {
            this.slots().selectors().foreach$mVc$sp((Function1)new TileMutatronAdv$$anonfun$updateSelectors.TileMutatronAdv$$anonfun$updateSelectors$1(this));
            this.selectedMutation().$colon$eq((Object)BoxesRunTime.boxToInteger(-1));
            final Seq valid = GeneticsHelper$.MODULE$.getValidMutations(this.func_70301_a(this.slots().inIndividual1()), this.func_70301_a(this.slots().inIndividual2()), (IBeeHousing)this.fakeBeeHousing());
            if (valid.nonEmpty()) {
                ((TraversableLike)this.slots().selectors().zipWithIndex(IndexedSeq$.MODULE$.canBuildFrom())).withFilter((Function1)new TileMutatronAdv$$anonfun$updateSelectors.TileMutatronAdv$$anonfun$updateSelectors$2(this)).withFilter((Function1)new TileMutatronAdv$$anonfun$updateSelectors.TileMutatronAdv$$anonfun$updateSelectors$3(this, valid)).foreach((Function1)new TileMutatronAdv$$anonfun$updateSelectors.TileMutatronAdv$$anonfun$updateSelectors$4(this, valid));
            }
        }
    }
    
    public void setMutation(final int mutation) {
        if (!this.isWorking() && this.slots().selectors().contains(mutation) && !this.inv()[mutation].func_190926_b()) {
            this.selectedMutation().$colon$eq((Object)BoxesRunTime.boxToInteger(mutation));
        }
    }
    
    public java.util.Map<Integer, ItemStack> getPossibleMutations() {
        return (java.util.Map)JavaConverters$.MODULE$.mapAsJavaMapConverter((scala.collection.Map)((TraversableOnce)((TraversableLike)this.slots().selectors().map((Function1)new TileMutatronAdv$$anonfun$getPossibleMutations.TileMutatronAdv$$anonfun$getPossibleMutations$1(this), IndexedSeq$.MODULE$.canBuildFrom())).filterNot((Function1)new TileMutatronAdv$$anonfun$getPossibleMutations.TileMutatronAdv$$anonfun$getPossibleMutations$2(this))).toMap(Predef$.MODULE$.$conforms())).asJava();
    }
    
    public boolean canStart() {
        return !this.func_70301_a(this.slots().inIndividual1()).func_190926_b() && !this.func_70301_a(this.slots().inIndividual2()).func_190926_b() && !this.func_70301_a(this.slots().inLabware()).func_190926_b() && this.tank().getFluidAmount() >= this.cfg().mutagenPerItem() && this.slots().selectors().contains(BoxesRunTime.unboxToInt(this.selectedMutation().value())) && !this.inv()[BoxesRunTime.unboxToInt(this.selectedMutation().value())].func_190926_b();
    }
    
    public boolean tryStart() {
        if (this.canStart()) {
            final ItemStack outStack = GeneticsHelper$.MODULE$.applyMutationDecayChance(this.func_70301_a(BoxesRunTime.unboxToInt(this.selectedMutation().value())), this.func_70301_a(0));
            this.output().$colon$eq((Option)new Some((Object)outStack));
            this.tank().drainInternal(this.cfg().mutagenPerItem(), true);
            if (this.lastPlayer().value() != null) {
                GeneticsHelper$.MODULE$.addMutationToTracker(this.inv()[0], this.inv()[1], outStack, (GameProfile)DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.lastPlayer()), this.field_145850_b);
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
    
    public boolean tryFinish() {
        final boolean v = super.tryFinish();
        this.updateSelectors();
        return v;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        switch (slot) {
            default: {
                return false;
            }
            case 3: {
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
            case 1: {
                return GeneticsHelper$.MODULE$.isPotentialMutationPair(this.func_70301_a(0), stack, (IBeeHousing)this.fakeBeeHousing());
            }
            case 0: {
                return GeneticsHelper$.MODULE$.isPotentialMutationPair(stack, this.func_70301_a(1), (IBeeHousing)this.fakeBeeHousing());
            }
        }
    }
    
    public boolean func_180461_b(final int slot, final ItemStack item, final EnumFacing side) {
        return slot == this.slots().outIndividual();
    }
    
    public boolean isValidCover(final EnumFacing side, final ItemStack cover) {
        return true;
    }
    
    public TileMutatronAdv() {
        TileWorker$class.$init$(this);
        TilePoweredRF$class.$init$(this);
        TilePoweredEU$class.$init$(this);
        TilePoweredTesla$class.$init$(this);
        TilePoweredForge$class.$init$(this);
        TileCoverable$class.$init$((TileCoverable)this);
        TileKeepData$class.$init$((TileKeepData)this);
        this.outputSlots = (Seq<Object>)Seq$.MODULE$.apply((Seq)Predef$.MODULE$.wrapIntArray(new int[] { this.slots().outIndividual() }));
        final String x$4 = "tank";
        final TileMutatronAdv x$5 = this;
        final int x$6 = this.cfg().tankSize();
        final Fluid x$7 = Fluids$.MODULE$.mutagen();
        final boolean x$8 = false;
        final boolean x$9 = DataSlotTankRestricted$.MODULE$.apply$default$5();
        this.tank = new DataSlotTankRestricted(x$4, (DataSlotContainerTicking)x$5, x$6, x$7, x$9, x$8);
        this.selectedMutation = (DataSlotInt)new DataSlotInt("selected", (DataSlotContainer)this, -1).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.GUI() }));
        this.lastPlayer = (DataSlotGameProfile)new DataSlotGameProfile("player", (DataSlotContainer)this).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE() }));
        this.addCapability(Capabilities$.MODULE$.CAP_FLUID_HANDLER(), (Object)this.tank());
        this.allowSided_$eq(true);
    }
}
