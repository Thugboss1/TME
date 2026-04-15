// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.transposer;

import scala.Predef$;
import scala.collection.Seq$;
import net.bdew.gendustry.power.TilePoweredForge;
import net.bdew.gendustry.power.TilePoweredForge$class;
import net.bdew.gendustry.power.TilePoweredTesla;
import net.bdew.gendustry.power.TilePoweredTesla$class;
import net.bdew.lib.machine.ProcessorMachine;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import forestry.api.genetics.ISpeciesRoot;
import net.bdew.lib.items.BaseItem;
import net.bdew.gendustry.config.Items$;
import net.bdew.lib.items.IStack$;
import scala.Tuple2;
import net.minecraft.item.Item;
import scala.Function1;
import net.bdew.gendustry.items.GeneTemplate$;
import scala.Option;
import scala.Some;
import net.bdew.gendustry.items.GeneSample$;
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
import scala.collection.Seq;
import scala.reflect.ScalaSignature;
import net.bdew.lib.block.TileKeepData;
import net.bdew.lib.covers.TileCoverable;
import net.bdew.gendustry.power.TilePowered;
import net.bdew.gendustry.apiimpl.TileWorker;
import net.bdew.lib.power.TileItemProcessor;

@ScalaSignature(bytes = "\u0006\u0001\u0005mb\u0001B\u0001\u0003\u00015\u0011a\u0002V5mKR\u0013\u0018M\\:q_N,'O\u0003\u0002\u0004\t\u0005QAO]1ogB|7/\u001a:\u000b\u0005\u00151\u0011\u0001C7bG\"Lg.Z:\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\r\u0001qa\u0003H\u0011(!\tyA#D\u0001\u0011\u0015\t\t\"#A\u0003q_^,'O\u0003\u0002\u0014\u0011\u0005\u0019A.\u001b2\n\u0005U\u0001\"!\u0005+jY\u0016LE/Z7Qe>\u001cWm]:peB\u0011qCG\u0007\u00021)\u0011\u0011DB\u0001\bCBL\u0017.\u001c9m\u0013\tY\u0002D\u0001\u0006US2,wk\u001c:lKJ\u0004\"!H\u0010\u000e\u0003yQ!!\u0005\u0004\n\u0005\u0001r\"a\u0003+jY\u0016\u0004vn^3sK\u0012\u0004\"AI\u0013\u000e\u0003\rR!\u0001\n\n\u0002\r\r|g/\u001a:t\u0013\t13EA\u0007US2,7i\u001c<fe\u0006\u0014G.\u001a\t\u0003Q-j\u0011!\u000b\u0006\u0003UI\tQA\u00197pG.L!\u0001L\u0015\u0003\u0019QKG.Z&fKB$\u0015\r^1\t\u000b9\u0002A\u0011A\u0018\u0002\rqJg.\u001b;?)\u0005\u0001\u0004CA\u0019\u0001\u001b\u0005\u0011\u0001\u0002C\u001a\u0001\u0011\u000b\u0007I\u0011\u0001\u001b\u0002\u0007\r4w-F\u00016\u001d\t\td'\u0003\u00028\u0005\u0005\tR*Y2iS:,GK]1ogB|7/\u001a:\t\u0011e\u0002\u0001\u0012!Q!\nU\nAa\u00194hA!91\b\u0001b\u0001\n\u0003a\u0014aC8viB,Ho\u00157piN,\u0012!\u0010\t\u0004}\r+U\"A \u000b\u0005\u0001\u000b\u0015AC2pY2,7\r^5p]*\t!)A\u0003tG\u0006d\u0017-\u0003\u0002E\u007f\t\u00191+Z9\u0011\u0005\u0019;U\"A!\n\u0005!\u000b%aA%oi\"1!\n\u0001Q\u0001\nu\nAb\\;uaV$8\u000b\\8ug\u0002:Q\u0001\u0014\u0001\t\u00025\u000bQa\u001d7piN\u0004\"AT(\u000e\u0003\u00011Q\u0001\u0015\u0001\t\u0002E\u0013Qa\u001d7piN\u001c\"a\u0014*\u0011\u0005\u0019\u001b\u0016B\u0001+B\u0005\u0019\te.\u001f*fM\")af\u0014C\u0001-R\tQ\nC\u0004Y\u001f\n\u0007I\u0011A-\u0002\u000f%t'\t\\1oWV\tQ\t\u0003\u0004\\\u001f\u0002\u0006I!R\u0001\tS:\u0014E.\u00198lA!9Ql\u0014b\u0001\n\u0003I\u0016!C5o\u0019\u0006\u0014w/\u0019:f\u0011\u0019yv\n)A\u0005\u000b\u0006Q\u0011N\u001c'bE^\f'/\u001a\u0011\t\u000f\u0005|%\u0019!C\u00013\u0006Q\u0011N\u001c+f[Bd\u0017\r^3\t\r\r|\u0005\u0015!\u0003F\u0003-Ig\u000eV3na2\fG/\u001a\u0011\t\u000f\u0015|%\u0019!C\u00013\u00069q.\u001e;D_BL\bBB4PA\u0003%Q)\u0001\u0005pkR\u001cu\u000e]=!\u0011\u0015I\u0007\u0001\"\u0001k\u0003A9W\r^*ju\u0016LeN^3oi>\u0014\u0018\u0010F\u0001F\u0011\u0015a\u0007\u0001\"\u0001n\u0003!\u0019\u0017M\\*uCJ$X#\u00018\u0011\u0005\u0019{\u0017B\u00019B\u0005\u001d\u0011un\u001c7fC:DQA\u001d\u0001\u0005\u0002M\f\u0001\u0002\u001e:z'R\f'\u000f\u001e\u000b\u0002]\")Q\u000f\u0001C\u0001m\u0006i\u0011n\u001d,bY&$\u0017J\u001c9viN$BA\\<\u0002\u0004!)\u0001\u0010\u001ea\u0001s\u0006)!\r\\1oWB\u0011!p`\u0007\u0002w*\u0011A0`\u0001\u0005SR,WN\u0003\u0002\u007f\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0004\u0003\u0003Y(!C%uK6\u001cF/Y2l\u0011\u0019\t)\u0001\u001ea\u0001s\u0006AA/Z7qY\u0006$X\rC\u0004\u0002\n\u0001!\t%a\u0003\u0002%%\u001c\u0018\n^3n-\u0006d\u0017\u000e\u001a$peNcw\u000e\u001e\u000b\u0006]\u00065\u0011\u0011\u0003\u0005\b\u0003\u001f\t9\u00011\u0001F\u0003\u0011\u0019Hn\u001c;\t\u000f\u0005M\u0011q\u0001a\u0001s\u0006)1\u000f^1dW\"9\u0011q\u0003\u0001\u0005B\u0005e\u0011AD2b]\u0016CHO]1di&#X-\u001c\u000b\b]\u0006m\u0011QDA\u0010\u0011\u001d\ty!!\u0006A\u0002\u0015Ca\u0001`A\u000b\u0001\u0004I\b\u0002CA\u0011\u0003+\u0001\r!a\t\u0002\tMLG-\u001a\t\u0005\u0003K\tY#\u0004\u0002\u0002()\u0019\u0011\u0011F?\u0002\tU$\u0018\u000e\\\u0005\u0005\u0003[\t9C\u0001\u0006F]Vlg)Y2j]\u001eDq!!\r\u0001\t\u0003\n\u0019$\u0001\u0007jgZ\u000bG.\u001b3D_Z,'\u000fF\u0003o\u0003k\t9\u0004\u0003\u0005\u0002\"\u0005=\u0002\u0019AA\u0012\u0011\u001d\tI$a\fA\u0002e\fQaY8wKJ\u0004")
public class TileTransposer extends TileItemProcessor implements TileWorker, TilePowered, TileCoverable, TileKeepData
{
    private MachineTransposer$ cfg;
    private final Seq<Object> outputSlots;
    private volatile TileTransposer$slots$ slots$module;
    private final Map<EnumFacing, DataSlotOption<ItemStack>> covers;
    private boolean sentLoaded;
    private final float net$bdew$gendustry$power$TilePoweredEU$$ratio;
    private final int sinkTier;
    private final float net$bdew$gendustry$power$TilePoweredRF$$ratio;
    private volatile byte bitmap$0;
    
    private MachineTransposer$ cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = MachineTransposer$.MODULE$;
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
        }
    }
    
    private TileTransposer$slots$ slots$lzycompute() {
        synchronized (this) {
            if (this.slots$module == null) {
                this.slots$module = new Object(this) {
                    private final int inBlank = 0;
                    private final int inLabware = 1;
                    private final int inTemplate = 2;
                    private final int outCopy = 3;
                    
                    public int inBlank() {
                        return this.inBlank;
                    }
                    
                    public int inLabware() {
                        return this.inLabware;
                    }
                    
                    public int inTemplate() {
                        return this.inTemplate;
                    }
                    
                    public int outCopy() {
                        return this.outCopy;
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
    
    public MachineTransposer$ cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public Seq<Object> outputSlots() {
        return this.outputSlots;
    }
    
    public TileTransposer$slots$ slots() {
        return (this.slots$module == null) ? this.slots$lzycompute() : this.slots$module;
    }
    
    public int func_70302_i_() {
        return 4;
    }
    
    public boolean canStart() {
        return !this.func_70301_a(this.slots().inBlank()).func_190926_b() && !this.func_70301_a(this.slots().inLabware()).func_190926_b() && !this.func_70301_a(this.slots().inTemplate()).func_190926_b();
    }
    
    public boolean tryStart() {
        if (this.canStart()) {
            final ItemStack tpl = this.func_70301_a(this.slots().inTemplate());
            final Item func_77973_b = tpl.func_77973_b();
            final GeneSample$ module$ = GeneSample$.MODULE$;
            Label_0158: {
                Label_0067: {
                    if (func_77973_b == null) {
                        if (module$ != null) {
                            break Label_0067;
                        }
                    }
                    else if (!func_77973_b.equals(module$)) {
                        break Label_0067;
                    }
                    this.output().$colon$eq((Option)new Some((Object)tpl.func_77946_l()));
                    break Label_0158;
                }
                final Item func_77973_b2 = tpl.func_77973_b();
                final GeneTemplate$ module$2 = GeneTemplate$.MODULE$;
                if (func_77973_b2 == null) {
                    if (module$2 != null) {
                        return false;
                    }
                }
                else if (!func_77973_b2.equals(module$2)) {
                    return false;
                }
                if (GeneTemplate$.MODULE$.getSamples(tpl) != null) {
                    final ItemStack tplItem = this.func_70301_a(this.slots().inBlank()).func_77946_l();
                    GeneTemplate$.MODULE$.getSamples(tpl).foreach((Function1)new TileTransposer$$anonfun$tryStart.TileTransposer$$anonfun$tryStart$1(this, tplItem));
                    this.output().$colon$eq((Option)new Some((Object)tplItem));
                    break Label_0158;
                }
                return false;
            }
            this.func_70298_a(this.slots().inBlank(), 1);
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
    
    public boolean isValidInputs(final ItemStack blank, final ItemStack template) {
        final Tuple2 tuple2 = new Tuple2((Object)blank, (Object)template);
        Label_0105: {
            if (tuple2 != null) {
                final ItemStack itemStack = (ItemStack)tuple2._1();
                final ItemStack x = (ItemStack)tuple2._2();
                final Option unapply = IStack$.MODULE$.unapply(itemStack);
                if (!unapply.isEmpty()) {
                    final Item item = (Item)unapply.get();
                    final BaseItem geneSampleBlank = Items$.MODULE$.geneSampleBlank();
                    final Item item2 = item;
                    if (geneSampleBlank == null) {
                        if (item2 != null) {
                            break Label_0105;
                        }
                    }
                    else if (!geneSampleBlank.equals(item2)) {
                        break Label_0105;
                    }
                    if (x.func_190926_b()) {
                        return true;
                    }
                }
            }
        }
        Label_0231: {
            if (tuple2 != null) {
                final ItemStack itemStack2 = (ItemStack)tuple2._1();
                final ItemStack itemStack3 = (ItemStack)tuple2._2();
                final Option unapply2 = IStack$.MODULE$.unapply(itemStack2);
                if (!unapply2.isEmpty()) {
                    final Item item3 = (Item)unapply2.get();
                    final BaseItem geneSampleBlank2 = Items$.MODULE$.geneSampleBlank();
                    final Item item4 = item3;
                    if (geneSampleBlank2 == null) {
                        if (item4 != null) {
                            break Label_0231;
                        }
                    }
                    else if (!geneSampleBlank2.equals(item4)) {
                        break Label_0231;
                    }
                    final Option unapply3 = IStack$.MODULE$.unapply(itemStack3);
                    if (!unapply3.isEmpty() && GeneSample$.MODULE$.equals(unapply3.get())) {
                        return true;
                    }
                }
            }
        }
        if (tuple2 != null) {
            final ItemStack x2 = (ItemStack)tuple2._1();
            final Option unapply4 = IStack$.MODULE$.unapply((ItemStack)tuple2._2());
            if (!unapply4.isEmpty() && GeneSample$.MODULE$.equals(unapply4.get()) && x2.func_190926_b()) {
                return true;
            }
        }
        if (tuple2 != null) {
            final ItemStack itemStack4 = (ItemStack)tuple2._1();
            final ItemStack x3 = (ItemStack)tuple2._2();
            final Option unapply5 = IStack$.MODULE$.unapply(itemStack4);
            if (!unapply5.isEmpty() && GeneTemplate$.MODULE$.equals(unapply5.get()) && x3.func_190926_b()) {
                return true;
            }
        }
        if (tuple2 != null) {
            final ItemStack x4 = (ItemStack)tuple2._1();
            final Option unapply6 = IStack$.MODULE$.unapply((ItemStack)tuple2._2());
            if (!unapply6.isEmpty() && GeneTemplate$.MODULE$.equals(unapply6.get()) && x4.func_190926_b()) {
                return GeneTemplate$.MODULE$.getSpecies(template) != null;
            }
        }
        if (tuple2 != null) {
            final ItemStack itemStack5 = (ItemStack)tuple2._1();
            final ItemStack itemStack6 = (ItemStack)tuple2._2();
            final Option unapply7 = IStack$.MODULE$.unapply(itemStack5);
            if (!unapply7.isEmpty() && GeneTemplate$.MODULE$.equals(unapply7.get())) {
                final Option unapply8 = IStack$.MODULE$.unapply(itemStack6);
                if (!unapply8.isEmpty() && GeneTemplate$.MODULE$.equals(unapply8.get())) {
                    final ISpeciesRoot bsp = GeneTemplate$.MODULE$.getSpecies(blank);
                    final ISpeciesRoot tsp = GeneTemplate$.MODULE$.getSpecies(template);
                    Label_0629: {
                        if (tsp != null) {
                            if (bsp != null) {
                                final ISpeciesRoot speciesRoot = bsp;
                                final ISpeciesRoot speciesRoot2 = tsp;
                                if (speciesRoot == null) {
                                    if (speciesRoot2 != null) {
                                        break Label_0629;
                                    }
                                }
                                else if (!speciesRoot.equals(speciesRoot2)) {
                                    break Label_0629;
                                }
                            }
                            return true;
                        }
                    }
                    final boolean b2 = false;
                    return b2;
                }
            }
        }
        return false;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        boolean b2;
        if (this.slots().inLabware() == slot) {
            final Item func_77973_b = stack.func_77973_b();
            final BaseItem labware = Items$.MODULE$.labware();
            boolean b = false;
            Label_0060: {
                Label_0059: {
                    if (func_77973_b == null) {
                        if (labware != null) {
                            break Label_0059;
                        }
                    }
                    else if (!func_77973_b.equals(labware)) {
                        break Label_0059;
                    }
                    b = true;
                    break Label_0060;
                }
                b = false;
            }
            b2 = b;
        }
        else if (this.slots().inBlank() == slot) {
            b2 = this.isValidInputs(stack, this.func_70301_a(this.slots().inTemplate()));
        }
        else {
            if (this.slots().inTemplate() != slot) {
                return false;
            }
            b2 = this.isValidInputs(this.func_70301_a(this.slots().inBlank()), stack);
        }
        return b2;
    }
    
    public boolean func_180461_b(final int slot, final ItemStack item, final EnumFacing side) {
        return slot == this.slots().outCopy() || (slot == this.slots().inTemplate() && this.inv()[this.slots().inBlank()].func_190926_b() && ((Option)DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.output())).isEmpty());
    }
    
    public boolean isValidCover(final EnumFacing side, final ItemStack cover) {
        return true;
    }
    
    public TileTransposer() {
        TileWorker$class.$init$(this);
        TilePoweredRF$class.$init$(this);
        TilePoweredEU$class.$init$(this);
        TilePoweredTesla$class.$init$(this);
        TilePoweredForge$class.$init$(this);
        TileCoverable$class.$init$((TileCoverable)this);
        TileKeepData$class.$init$((TileKeepData)this);
        this.outputSlots = (Seq<Object>)Seq$.MODULE$.apply((Seq)Predef$.MODULE$.wrapIntArray(new int[] { this.slots().outCopy() }));
        this.allowSided_$eq(true);
    }
}
