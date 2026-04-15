// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.sampler;

import scala.collection.Seq$;
import net.bdew.gendustry.power.TilePoweredForge;
import net.bdew.gendustry.power.TilePoweredForge$class;
import net.bdew.gendustry.power.TilePoweredTesla;
import net.bdew.gendustry.power.TilePoweredTesla$class;
import net.bdew.lib.machine.ProcessorMachine;
import net.bdew.lib.items.BaseItem;
import scala.Option;
import scala.Some;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.ISpeciesRoot;
import scala.MatchError;
import net.bdew.gendustry.forestry.GeneSampleInfo;
import net.bdew.gendustry.items.GeneSample$;
import scala.runtime.BoxesRunTime;
import forestry.api.genetics.IAllele;
import scala.util.Random;
import scala.Function1;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Predef$;
import scala.Tuple2;
import net.minecraft.item.Item;
import net.bdew.gendustry.config.Items$;
import forestry.api.genetics.AlleleManager;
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

@ScalaSignature(bytes = "\u0006\u0001\u0005Ub\u0001B\u0001\u0003\u00015\u00111\u0002V5mKN\u000bW\u000e\u001d7fe*\u00111\u0001B\u0001\bg\u0006l\u0007\u000f\\3s\u0015\t)a!\u0001\u0005nC\u000eD\u0017N\\3t\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0019\u0001aB\u0006\u000f\"OA\u0011q\u0002F\u0007\u0002!)\u0011\u0011CE\u0001\u0006a><XM\u001d\u0006\u0003'!\t1\u0001\\5c\u0013\t)\u0002CA\tUS2,\u0017\n^3n!J|7-Z:t_J\u0004\"a\u0006\u000e\u000e\u0003aQ!!\u0007\u0004\u0002\u000f\u0005\u0004\u0018.[7qY&\u00111\u0004\u0007\u0002\u000b)&dWmV8sW\u0016\u0014\bCA\u000f \u001b\u0005q\"BA\t\u0007\u0013\t\u0001cDA\u0006US2,\u0007k\\<fe\u0016$\u0007C\u0001\u0012&\u001b\u0005\u0019#B\u0001\u0013\u0013\u0003\u0019\u0019wN^3sg&\u0011ae\t\u0002\u000e)&dWmQ8wKJ\f'\r\\3\u0011\u0005!ZS\"A\u0015\u000b\u0005)\u0012\u0012!\u00022m_\u000e\\\u0017B\u0001\u0017*\u00051!\u0016\u000e\\3LK\u0016\u0004H)\u0019;b\u0011\u0015q\u0003\u0001\"\u00010\u0003\u0019a\u0014N\\5u}Q\t\u0001\u0007\u0005\u00022\u00015\t!\u0001\u0003\u00054\u0001!\u0015\r\u0011\"\u00015\u0003\r\u0019gmZ\u000b\u0002k9\u0011\u0011GN\u0005\u0003o\t\ta\"T1dQ&tWmU1na2,'\u000f\u0003\u0005:\u0001!\u0005\t\u0015)\u00036\u0003\u0011\u0019gm\u001a\u0011\t\u000fm\u0002!\u0019!C\u0001y\u0005Yq.\u001e;qkR\u001cFn\u001c;t+\u0005i\u0004c\u0001 D\u000b6\tqH\u0003\u0002A\u0003\u0006Q1m\u001c7mK\u000e$\u0018n\u001c8\u000b\u0003\t\u000bQa]2bY\u0006L!\u0001R \u0003\u0007M+\u0017\u000f\u0005\u0002G\u000f6\t\u0011)\u0003\u0002I\u0003\n\u0019\u0011J\u001c;\t\r)\u0003\u0001\u0015!\u0003>\u00031yW\u000f\u001e9viNcw\u000e^:!\u000f\u0015a\u0005\u0001#\u0001N\u0003\u0015\u0019Hn\u001c;t!\tqu*D\u0001\u0001\r\u0015\u0001\u0006\u0001#\u0001R\u0005\u0015\u0019Hn\u001c;t'\ty%\u000b\u0005\u0002G'&\u0011A+\u0011\u0002\u0007\u0003:L(+\u001a4\t\u000b9zE\u0011\u0001,\u0015\u00035Cq\u0001W(C\u0002\u0013\u0005\u0011,A\u0007j]N\u000bW\u000e\u001d7f\u00052\fgn[\u000b\u0002\u000b\"11l\u0014Q\u0001\n\u0015\u000ba\"\u001b8TC6\u0004H.\u001a\"mC:\\\u0007\u0005C\u0004^\u001f\n\u0007I\u0011A-\u0002\u0013%tG*\u00192xCJ,\u0007BB0PA\u0003%Q)\u0001\u0006j]2\u000b'm^1sK\u0002Bq!Y(C\u0002\u0013\u0005\u0011,\u0001\u0007j]&sG-\u001b<jIV\fG\u000e\u0003\u0004d\u001f\u0002\u0006I!R\u0001\u000eS:Le\u000eZ5wS\u0012,\u0018\r\u001c\u0011\t\u000f\u0015|%\u0019!C\u00013\u0006Iq.\u001e;TC6\u0004H.\u001a\u0005\u0007O>\u0003\u000b\u0011B#\u0002\u0015=,HoU1na2,\u0007\u0005C\u0003j\u0001\u0011\u0005!.\u0001\thKR\u001c\u0016N_3J]Z,g\u000e^8ssR\tQ\tC\u0003m\u0001\u0011\u0005Q.\u0001\ntK2,7\r\u001e*b]\u0012|W.\u00117mK2,GC\u00018w!\tyG/D\u0001q\u0015\t\t(/\u0001\u0003ji\u0016l'BA:\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002va\nI\u0011\n^3n'R\f7m\u001b\u0005\u0006o.\u0004\rA\\\u0001\u0006gR\f7m\u001b\u0005\u0006s\u0002!\tA_\u0001\tG\u0006t7\u000b^1siV\t1\u0010\u0005\u0002Gy&\u0011Q0\u0011\u0002\b\u0005>|G.Z1o\u0011\u0019y\b\u0001\"\u0001\u0002\u0002\u0005AAO]=Ti\u0006\u0014H\u000fF\u0001|\u0011\u001d\t)\u0001\u0001C!\u0003\u000f\t!#[:Ji\u0016lg+\u00197jI\u001a{'o\u00157piR)10!\u0003\u0002\u000e!9\u00111BA\u0002\u0001\u0004)\u0015\u0001B:m_RDaa^A\u0002\u0001\u0004q\u0007bBA\t\u0001\u0011\u0005\u00131C\u0001\u000fG\u0006tW\t\u001f;sC\u000e$\u0018\n^3n)\u001dY\u0018QCA\f\u00033Aq!a\u0003\u0002\u0010\u0001\u0007Q\t\u0003\u0004r\u0003\u001f\u0001\rA\u001c\u0005\t\u00037\ty\u00011\u0001\u0002\u001e\u0005!1/\u001b3f!\u0011\ty\"!\n\u000e\u0005\u0005\u0005\"bAA\u0012e\u0006!Q\u000f^5m\u0013\u0011\t9#!\t\u0003\u0015\u0015sW/\u001c$bG&tw\rC\u0004\u0002,\u0001!\t%!\f\u0002\u0019%\u001ch+\u00197jI\u000e{g/\u001a:\u0015\u000bm\fy#!\r\t\u0011\u0005m\u0011\u0011\u0006a\u0001\u0003;Aq!a\r\u0002*\u0001\u0007a.A\u0003d_Z,'\u000f")
public class TileSampler extends TileItemProcessor implements TileWorker, TilePowered, TileCoverable, TileKeepData
{
    private MachineSampler$ cfg;
    private final Seq<Object> outputSlots;
    private volatile TileSampler$slots$ slots$module;
    private final Map<EnumFacing, DataSlotOption<ItemStack>> covers;
    private boolean sentLoaded;
    private final float net$bdew$gendustry$power$TilePoweredEU$$ratio;
    private final int sinkTier;
    private final float net$bdew$gendustry$power$TilePoweredRF$$ratio;
    private volatile byte bitmap$0;
    
    private MachineSampler$ cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = MachineSampler$.MODULE$;
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
        }
    }
    
    private TileSampler$slots$ slots$lzycompute() {
        synchronized (this) {
            if (this.slots$module == null) {
                this.slots$module = new Object(this) {
                    private final int inSampleBlank = 0;
                    private final int inLabware = 1;
                    private final int inIndividual = 2;
                    private final int outSample = 3;
                    
                    public int inSampleBlank() {
                        return this.inSampleBlank;
                    }
                    
                    public int inLabware() {
                        return this.inLabware;
                    }
                    
                    public int inIndividual() {
                        return this.inIndividual;
                    }
                    
                    public int outSample() {
                        return this.outSample;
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
    
    public MachineSampler$ cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public Seq<Object> outputSlots() {
        return this.outputSlots;
    }
    
    public TileSampler$slots$ slots() {
        return (this.slots$module == null) ? this.slots$lzycompute() : this.slots$module;
    }
    
    public int func_70302_i_() {
        return 4;
    }
    
    public ItemStack selectRandomAllele(final ItemStack stack) {
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(stack);
        if (root == null) {
            return new ItemStack((Item)Items$.MODULE$.waste());
        }
        final IIndividual member = root.getMember(stack);
        final IGenome genome = member.getGenome();
        final Tuple2[] chromosomes = (Tuple2[])Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])genome.getChromosomes()).zipWithIndex(Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).filter((Function1)new TileSampler$$anonfun.TileSampler$$anonfun$1(this));
        final Tuple2[] alleles = (Tuple2[])Predef$.MODULE$.refArrayOps((Object[])chromosomes).flatMap((Function1)new TileSampler$$anonfun.TileSampler$$anonfun$2(this), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)));
        final Random rand = new Random();
        final Tuple2 tuple2 = alleles[rand.nextInt(alleles.length)];
        if (tuple2 != null) {
            final int chr = tuple2._1$mcI$sp();
            final IAllele allele = (IAllele)tuple2._2();
            final Tuple2 tuple3 = new Tuple2((Object)BoxesRunTime.boxToInteger(chr), (Object)allele);
            final int chr2 = tuple3._1$mcI$sp();
            final IAllele allele2 = (IAllele)tuple3._2();
            return GeneSample$.MODULE$.newStack(new GeneSampleInfo(root, chr2, allele2));
        }
        throw new MatchError((Object)tuple2);
    }
    
    public boolean canStart() {
        return !this.func_70301_a(this.slots().inSampleBlank()).func_190926_b() && !this.func_70301_a(this.slots().inLabware()).func_190926_b() && !this.func_70301_a(this.slots().inIndividual()).func_190926_b();
    }
    
    public boolean tryStart() {
        if (this.canStart()) {
            this.output().$colon$eq((Option)new Some((Object)this.selectRandomAllele(this.func_70301_a(this.slots().inIndividual()))));
            this.func_70298_a(this.slots().inSampleBlank(), 1);
            this.func_70298_a(this.slots().inIndividual(), 1);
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
        if (stack.func_190926_b()) {
            return false;
        }
        if (this.slots().inSampleBlank() == slot) {
            final Item func_77973_b = stack.func_77973_b();
            final BaseItem geneSampleBlank = Items$.MODULE$.geneSampleBlank();
            if (func_77973_b == null) {
                if (geneSampleBlank != null) {
                    return false;
                }
            }
            else if (!func_77973_b.equals(geneSampleBlank)) {
                return false;
            }
            return true;
            b = false;
            return b;
        }
        if (this.slots().inLabware() == slot) {
            final Item func_77973_b2 = stack.func_77973_b();
            final BaseItem labware = Items$.MODULE$.labware();
            if (func_77973_b2 == null) {
                if (labware != null) {
                    return false;
                }
            }
            else if (!func_77973_b2.equals(labware)) {
                return false;
            }
            return true;
            b2 = false;
            return b2;
        }
        return this.slots().inIndividual() == slot && AlleleManager.alleleRegistry.getIndividual(stack) != null;
    }
    
    public boolean func_180461_b(final int slot, final ItemStack item, final EnumFacing side) {
        return slot == this.slots().outSample();
    }
    
    public boolean isValidCover(final EnumFacing side, final ItemStack cover) {
        return true;
    }
    
    public TileSampler() {
        TileWorker$class.$init$(this);
        TilePoweredRF$class.$init$(this);
        TilePoweredEU$class.$init$(this);
        TilePoweredTesla$class.$init$(this);
        TilePoweredForge$class.$init$(this);
        TileCoverable$class.$init$((TileCoverable)this);
        TileKeepData$class.$init$((TileKeepData)this);
        this.outputSlots = (Seq<Object>)Seq$.MODULE$.apply((Seq)Predef$.MODULE$.wrapIntArray(new int[] { this.slots().outSample() }));
        this.allowSided_$eq(true);
    }
}
