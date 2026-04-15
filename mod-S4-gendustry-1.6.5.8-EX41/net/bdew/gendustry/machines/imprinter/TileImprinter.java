// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.imprinter;

import scala.collection.Seq$;
import net.bdew.gendustry.power.TilePoweredForge;
import net.bdew.gendustry.power.TilePoweredForge$class;
import net.bdew.gendustry.power.TilePoweredTesla;
import net.bdew.gendustry.power.TilePoweredTesla$class;
import net.bdew.lib.machine.ProcessorMachine;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import forestry.api.genetics.ISpeciesType;
import net.bdew.lib.items.BaseItem;
import net.bdew.gendustry.compat.ForestryHelper$;
import scala.Option;
import scala.Some;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IChromosome;
import forestry.api.genetics.IIndividual;
import net.minecraft.nbt.NBTBase;
import net.bdew.lib.nbt.NBT$;
import scala.Function1;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Predef$;
import forestry.api.genetics.IAllele;
import net.minecraft.item.Item;
import net.bdew.gendustry.config.Items$;
import scala.util.Random;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.IBeeRoot;
import forestry.api.apiculture.IBee;
import net.bdew.gendustry.items.GeneTemplate$;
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

@ScalaSignature(bytes = "\u0006\u0001\u0005ub\u0001B\u0001\u0003\u00015\u0011Q\u0002V5mK&k\u0007O]5oi\u0016\u0014(BA\u0002\u0005\u0003%IW\u000e\u001d:j]R,'O\u0003\u0002\u0006\r\u0005AQ.Y2iS:,7O\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0004\u0001\u001dYa\u0012e\n\t\u0003\u001fQi\u0011\u0001\u0005\u0006\u0003#I\tQ\u0001]8xKJT!a\u0005\u0005\u0002\u00071L'-\u0003\u0002\u0016!\t\tB+\u001b7f\u0013R,W\u000e\u0015:pG\u0016\u001c8o\u001c:\u0011\u0005]QR\"\u0001\r\u000b\u0005e1\u0011aB1qS&l\u0007\u000f\\\u0005\u00037a\u0011!\u0002V5mK^{'o[3s!\tir$D\u0001\u001f\u0015\t\tb!\u0003\u0002!=\tYA+\u001b7f!><XM]3e!\t\u0011S%D\u0001$\u0015\t!##\u0001\u0004d_Z,'o]\u0005\u0003M\r\u0012Q\u0002V5mK\u000e{g/\u001a:bE2,\u0007C\u0001\u0015,\u001b\u0005I#B\u0001\u0016\u0013\u0003\u0015\u0011Gn\\2l\u0013\ta\u0013F\u0001\u0007US2,7*Z3q\t\u0006$\u0018\rC\u0003/\u0001\u0011\u0005q&\u0001\u0004=S:LGO\u0010\u000b\u0002aA\u0011\u0011\u0007A\u0007\u0002\u0005!A1\u0007\u0001EC\u0002\u0013\u0005A'A\u0002dM\u001e,\u0012!\u000e\b\u0003cYJ!a\u000e\u0002\u0002!5\u000b7\r[5oK&k\u0007O]5oi\u0016\u0014\b\u0002C\u001d\u0001\u0011\u0003\u0005\u000b\u0015B\u001b\u0002\t\r4w\r\t\u0005\bw\u0001\u0011\r\u0011\"\u0001=\u0003-yW\u000f\u001e9viNcw\u000e^:\u0016\u0003u\u00022AP\"F\u001b\u0005y$B\u0001!B\u0003)\u0019w\u000e\u001c7fGRLwN\u001c\u0006\u0002\u0005\u0006)1oY1mC&\u0011Ai\u0010\u0002\u0004'\u0016\f\bC\u0001$H\u001b\u0005\t\u0015B\u0001%B\u0005\rIe\u000e\u001e\u0005\u0007\u0015\u0002\u0001\u000b\u0011B\u001f\u0002\u0019=,H\u000f];u'2|Go\u001d\u0011\b\u000b1\u0003\u0001\u0012A'\u0002\u000bMdw\u000e^:\u0011\u00059{U\"\u0001\u0001\u0007\u000bA\u0003\u0001\u0012A)\u0003\u000bMdw\u000e^:\u0014\u0005=\u0013\u0006C\u0001$T\u0013\t!\u0016I\u0001\u0004B]f\u0014VM\u001a\u0005\u0006]=#\tA\u0016\u000b\u0002\u001b\"9\u0001l\u0014b\u0001\n\u0003I\u0016AC5o)\u0016l\u0007\u000f\\1uKV\tQ\t\u0003\u0004\\\u001f\u0002\u0006I!R\u0001\fS:$V-\u001c9mCR,\u0007\u0005C\u0004^\u001f\n\u0007I\u0011A-\u0002\u0013%tG*\u00192xCJ,\u0007BB0PA\u0003%Q)\u0001\u0006j]2\u000b'm^1sK\u0002Bq!Y(C\u0002\u0013\u0005\u0011,\u0001\u0007j]&sG-\u001b<jIV\fG\u000e\u0003\u0004d\u001f\u0002\u0006I!R\u0001\u000eS:Le\u000eZ5wS\u0012,\u0018\r\u001c\u0011\t\u000f\u0015|%\u0019!C\u00013\u0006iq.\u001e;J]\u0012Lg/\u001b3vC2DaaZ(!\u0002\u0013)\u0015AD8vi&sG-\u001b<jIV\fG\u000e\t\u0005\u0006S\u0002!\tA[\u0001\u0011O\u0016$8+\u001b>f\u0013:4XM\u001c;pef$\u0012!\u0012\u0005\u0006Y\u0002!\t!\\\u0001\tG\u0006t7\u000b^1siV\ta\u000e\u0005\u0002G_&\u0011\u0001/\u0011\u0002\b\u0005>|G.Z1o\u0011\u0015\u0011\b\u0001\"\u0001t\u0003!!(/_*uCJ$H#\u00018\t\u000bU\u0004A\u0011\u0001<\u0002\u000f\u0011|7\u000b^1siR\u0011qO\u001f\t\u0003\rbL!!_!\u0003\tUs\u0017\u000e\u001e\u0005\u0006wR\u0004\r\u0001`\u0001\u0002gB\u0019Q0!\u0002\u000e\u0003yT1a`A\u0001\u0003\u0011IG/Z7\u000b\u0007\u0005\r!\"A\u0005nS:,7M]1gi&\u0019\u0011q\u0001@\u0003\u0013%#X-\\*uC\u000e\\\u0007bBA\u0006\u0001\u0011\u0005\u0013QB\u0001\u0013SNLE/Z7WC2LGMR8s'2|G\u000fF\u0003o\u0003\u001f\t\u0019\u0002C\u0004\u0002\u0012\u0005%\u0001\u0019A#\u0002\tMdw\u000e\u001e\u0005\b\u0003+\tI\u00011\u0001}\u0003\u0015\u0019H/Y2l\u0011\u001d\tI\u0002\u0001C!\u00037\tabY1o\u000bb$(/Y2u\u0013R,W\u000eF\u0004o\u0003;\ty\"!\t\t\u000f\u0005E\u0011q\u0003a\u0001\u000b\"1q0a\u0006A\u0002qD\u0001\"a\t\u0002\u0018\u0001\u0007\u0011QE\u0001\u0005g&$W\r\u0005\u0003\u0002(\u00055RBAA\u0015\u0015\u0011\tY#!\u0001\u0002\tU$\u0018\u000e\\\u0005\u0005\u0003_\tIC\u0001\u0006F]Vlg)Y2j]\u001eDq!a\r\u0001\t\u0003\n)$\u0001\u0007jgZ\u000bG.\u001b3D_Z,'\u000fF\u0003o\u0003o\tI\u0004\u0003\u0005\u0002$\u0005E\u0002\u0019AA\u0013\u0011\u001d\tY$!\rA\u0002q\fQaY8wKJ\u0004")
public class TileImprinter extends TileItemProcessor implements TileWorker, TilePowered, TileCoverable, TileKeepData
{
    private MachineImprinter$ cfg;
    private final Seq<Object> outputSlots;
    private volatile TileImprinter$slots$ slots$module;
    private final Map<EnumFacing, DataSlotOption<ItemStack>> covers;
    private boolean sentLoaded;
    private final float net$bdew$gendustry$power$TilePoweredEU$$ratio;
    private final int sinkTier;
    private final float net$bdew$gendustry$power$TilePoweredRF$$ratio;
    private volatile byte bitmap$0;
    
    private MachineImprinter$ cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = MachineImprinter$.MODULE$;
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
        }
    }
    
    private TileImprinter$slots$ slots$lzycompute() {
        synchronized (this) {
            if (this.slots$module == null) {
                this.slots$module = new Object(this) {
                    private final int inTemplate = 0;
                    private final int inLabware = 1;
                    private final int inIndividual = 2;
                    private final int outIndividual = 3;
                    
                    public int inTemplate() {
                        return this.inTemplate;
                    }
                    
                    public int inLabware() {
                        return this.inLabware;
                    }
                    
                    public int inIndividual() {
                        return this.inIndividual;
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
    
    public MachineImprinter$ cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public Seq<Object> outputSlots() {
        return this.outputSlots;
    }
    
    public TileImprinter$slots$ slots() {
        return (this.slots$module == null) ? this.slots$lzycompute() : this.slots$module;
    }
    
    public int func_70302_i_() {
        return 4;
    }
    
    public boolean canStart() {
        return !this.func_70301_a(this.slots().inTemplate()).func_190926_b() && !this.func_70301_a(this.slots().inLabware()).func_190926_b() && !this.func_70301_a(this.slots().inIndividual()).func_190926_b();
    }
    
    public boolean tryStart() {
        if (this.canStart()) {
            final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(this.func_70301_a(this.slots().inIndividual()));
            final IChromosome[] genome = individual.getGenome().getChromosomes();
            final ISpeciesRoot species;
            final ISpeciesRoot root = species = GeneTemplate$.MODULE$.getSpecies(this.func_70301_a(this.slots().inTemplate()));
            final ISpeciesRoot speciesRoot = individual.getGenome().getSpeciesRoot();
            if (species == null) {
                if (speciesRoot != null) {
                    return false;
                }
            }
            else if (!species.equals(speciesRoot)) {
                return false;
            }
            Label_0238: {
                if (individual instanceof IBee) {
                    final EnumBeeType type = ((IBeeRoot)root).getType(this.func_70301_a(this.slots().inIndividual()));
                    final EnumBeeType drone = EnumBeeType.DRONE;
                    if (type == null) {
                        if (drone == null) {
                            break Label_0238;
                        }
                    }
                    else if (type.equals(drone)) {
                        break Label_0238;
                    }
                    final Random random = new Random();
                    if (((IBee)individual).isNatural()) {
                        if (random.nextInt(100) < this.cfg().deathChanceNatural()) {
                            this.doStart(new ItemStack((Item)Items$.MODULE$.waste()));
                            return true;
                        }
                    }
                    else if (random.nextInt(100) < this.cfg().deathChanceArtificial()) {
                        this.doStart(new ItemStack((Item)Items$.MODULE$.waste()));
                        return true;
                    }
                }
            }
            final IAllele[] primary = (IAllele[])Predef$.MODULE$.refArrayOps((Object[])genome).map((Function1)new TileImprinter$$anonfun.TileImprinter$$anonfun$1(this), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)IAllele.class)));
            final IAllele[] secondary = (IAllele[])Predef$.MODULE$.refArrayOps((Object[])genome).map((Function1)new TileImprinter$$anonfun.TileImprinter$$anonfun$2(this), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)IAllele.class)));
            GeneTemplate$.MODULE$.getSamples(this.func_70301_a(this.slots().inTemplate())).foreach((Function1)new TileImprinter$$anonfun$tryStart.TileImprinter$$anonfun$tryStart$1(this, primary, secondary));
            final ItemStack newStack = this.func_70301_a(this.slots().inIndividual()).func_77946_l();
            newStack.func_190920_e(1);
            newStack.func_77978_p().func_74782_a("Genome", (NBTBase)NBT$.MODULE$.from((Function1)new TileImprinter$$anonfun$tryStart.TileImprinter$$anonfun$tryStart$2(this, root.templateAsGenome(primary, secondary))));
            if (individual.isAnalyzed() || GeneTemplate$.MODULE$.isComplete(this.func_70301_a(this.slots().inTemplate()))) {
                newStack.func_77978_p().func_74757_a("IsAnalyzed", true);
            }
            this.doStart(newStack);
            return true;
        }
        return false;
    }
    
    public void doStart(final ItemStack s) {
        this.output().$colon$eq((Option)new Some((Object)s));
        this.func_70298_a(this.slots().inIndividual(), 1);
        if (this.field_145850_b.field_73012_v.nextInt(100) < this.cfg().labwareConsumeChance()) {
            this.func_70298_a(this.slots().inLabware(), 1);
        }
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        if (this.slots().inTemplate() == slot) {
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
            if (!this.inv()[this.slots().inIndividual()].func_190926_b()) {
                final ISpeciesRoot species = GeneTemplate$.MODULE$.getSpecies(stack);
                final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(this.inv()[this.slots().inIndividual()]);
                if (species == null) {
                    if (speciesRoot != null) {
                        return false;
                    }
                }
                else if (!species.equals(speciesRoot)) {
                    return false;
                }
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
        if (this.slots().inIndividual() == slot) {
            if (AlleleManager.alleleRegistry.getIndividual(stack) != null) {
                final ISpeciesType type = ForestryHelper$.MODULE$.getRoot("Bees").getType(stack);
                final EnumBeeType queen = EnumBeeType.QUEEN;
                if (type == null) {
                    if (queen == null) {
                        return false;
                    }
                }
                else if (type.equals(queen)) {
                    return false;
                }
                if (!this.inv()[this.slots().inTemplate()].func_190926_b()) {
                    final ISpeciesRoot species2 = GeneTemplate$.MODULE$.getSpecies(this.inv()[this.slots().inTemplate()]);
                    final ISpeciesRoot speciesRoot2 = AlleleManager.alleleRegistry.getSpeciesRoot(stack);
                    if (species2 == null) {
                        if (speciesRoot2 != null) {
                            return false;
                        }
                    }
                    else if (!species2.equals(speciesRoot2)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }
    
    public boolean func_180461_b(final int slot, final ItemStack item, final EnumFacing side) {
        return slot == this.slots().outIndividual() || (slot == this.slots().inTemplate() && this.inv()[this.slots().inIndividual()].func_190926_b() && ((Option)DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.output())).isEmpty());
    }
    
    public boolean isValidCover(final EnumFacing side, final ItemStack cover) {
        return true;
    }
    
    public TileImprinter() {
        TileWorker$class.$init$(this);
        TilePoweredRF$class.$init$(this);
        TilePoweredEU$class.$init$(this);
        TilePoweredTesla$class.$init$(this);
        TilePoweredForge$class.$init$(this);
        TileCoverable$class.$init$((TileCoverable)this);
        TileKeepData$class.$init$((TileKeepData)this);
        this.outputSlots = (Seq<Object>)Seq$.MODULE$.apply((Seq)Predef$.MODULE$.wrapIntArray(new int[] { this.slots().outIndividual() }));
        this.allowSided_$eq(true);
    }
}
