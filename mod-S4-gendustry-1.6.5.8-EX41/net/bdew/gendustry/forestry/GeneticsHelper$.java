// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.forestry;

import scala.collection.immutable.List$;
import scala.collection.immutable.List;
import scala.Option$;
import scala.Option;
import net.minecraft.block.state.IBlockState;
import scala.Function0;
import forestry.api.genetics.IChromosomeType;
import scala.collection.immutable.Map;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.collection.Iterable;
import scala.MatchError;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.lepidopterology.IButterflyRoot;
import net.bdew.gendustry.items.GeneTemplate$;
import forestry.api.genetics.IBreedingTracker;
import scala.collection.TraversableLike;
import scala.collection.IterableLike;
import net.minecraft.world.World;
import com.mojang.authlib.GameProfile;
import net.minecraft.item.Item;
import net.bdew.gendustry.config.Items$;
import scala.Predef$;
import scala.collection.mutable.StringBuilder;
import net.bdew.gendustry.Gendustry$;
import forestry.api.arboriculture.ITree;
import forestry.api.genetics.ISpeciesType;
import forestry.api.apiculture.IBee;
import net.bdew.gendustry.machines.mutatron.MachineMutatron$;
import forestry.api.genetics.IIndividual;
import scala.Function1;
import scala.collection.SeqLike;
import forestry.api.genetics.IAllele;
import scala.collection.JavaConverters$;
import scala.collection.mutable.Buffer;
import scala.collection.Seq$;
import scala.collection.Seq;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IMutation;
import forestry.api.genetics.AlleleManager;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.ITreeRoot;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.IBeeRoot;
import scala.Tuple2;
import scala.runtime.BoxesRunTime;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesRoot;
import java.util.Random;

public final class GeneticsHelper$
{
    public static final GeneticsHelper$ MODULE$;
    private final Random random;
    
    static {
        new GeneticsHelper$();
    }
    
    public Random random() {
        return this.random;
    }
    
    public boolean checkIndividualType(final ISpeciesRoot root, final ItemStack stack, final int slot) {
        final Tuple2 tuple2 = new Tuple2((Object)root, (Object)BoxesRunTime.boxToInteger(slot));
        if (tuple2 != null) {
            final ISpeciesRoot bees = (ISpeciesRoot)tuple2._1();
            final int 2$mcI$sp = tuple2._2$mcI$sp();
            if (bees instanceof IBeeRoot) {
                final IBeeRoot beeRoot = (IBeeRoot)bees;
                if (2$mcI$sp == 0) {
                    final EnumBeeType type = beeRoot.getType(stack);
                    final EnumBeeType princess = EnumBeeType.PRINCESS;
                    Label_0095: {
                        if (type == null) {
                            if (princess != null) {
                                break Label_0095;
                            }
                        }
                        else if (!type.equals(princess)) {
                            break Label_0095;
                        }
                        return true;
                    }
                    final boolean b = false;
                    return b;
                }
            }
        }
        if (tuple2 != null) {
            final ISpeciesRoot bees2 = (ISpeciesRoot)tuple2._1();
            final int 2$mcI$sp2 = tuple2._2$mcI$sp();
            if (bees2 instanceof IBeeRoot) {
                final IBeeRoot beeRoot2 = (IBeeRoot)bees2;
                if (2$mcI$sp2 != 0) {
                    final EnumBeeType type2 = beeRoot2.getType(stack);
                    final EnumBeeType drone = EnumBeeType.DRONE;
                    Label_0182: {
                        if (type2 == null) {
                            if (drone != null) {
                                break Label_0182;
                            }
                        }
                        else if (!type2.equals(drone)) {
                            break Label_0182;
                        }
                        return true;
                    }
                    final boolean b3 = false;
                    return b3;
                }
            }
        }
        if (tuple2 != null) {
            final ISpeciesRoot trees = (ISpeciesRoot)tuple2._1();
            final int 2$mcI$sp3 = tuple2._2$mcI$sp();
            if (trees instanceof ITreeRoot) {
                final ITreeRoot treeRoot = (ITreeRoot)trees;
                if (2$mcI$sp3 == 0) {
                    final EnumGermlingType type3 = treeRoot.getType(stack);
                    final EnumGermlingType sapling = EnumGermlingType.SAPLING;
                    Label_0269: {
                        if (type3 == null) {
                            if (sapling != null) {
                                break Label_0269;
                            }
                        }
                        else if (!type3.equals(sapling)) {
                            break Label_0269;
                        }
                        return true;
                    }
                    final boolean b4 = false;
                    return b4;
                }
            }
        }
        if (tuple2 != null) {
            final ISpeciesRoot trees2 = (ISpeciesRoot)tuple2._1();
            final int 2$mcI$sp4 = tuple2._2$mcI$sp();
            if (trees2 instanceof ITreeRoot) {
                final ITreeRoot treeRoot2 = (ITreeRoot)trees2;
                if (2$mcI$sp4 != 0) {
                    final EnumGermlingType type4 = treeRoot2.getType(stack);
                    final EnumGermlingType pollen = EnumGermlingType.POLLEN;
                    Label_0356: {
                        if (type4 == null) {
                            if (pollen != null) {
                                break Label_0356;
                            }
                        }
                        else if (!type4.equals(pollen)) {
                            break Label_0356;
                        }
                        return true;
                    }
                    final boolean b5 = false;
                    return b5;
                }
            }
        }
        return true;
    }
    
    public boolean isValidItemForSlot(final ItemStack stack, final int slot) {
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(stack);
        return root != null && this.checkIndividualType(root, stack, slot);
    }
    
    public boolean checkMutation(final IMutation m, final IAlleleSpecies s1, final IAlleleSpecies s2) {
        final IAlleleSpecies allele0 = m.getAllele0();
        Label_0062: {
            if (allele0 == null) {
                if (s1 != null) {
                    break Label_0062;
                }
            }
            else if (!allele0.equals(s1)) {
                break Label_0062;
            }
            final IAlleleSpecies allele2 = m.getAllele1();
            if (allele2 == null) {
                if (s2 != null) {
                    break Label_0062;
                }
            }
            else if (!allele2.equals(s2)) {
                break Label_0062;
            }
            return true;
        }
        final IAlleleSpecies allele3 = m.getAllele0();
        if (allele3 == null) {
            if (s2 != null) {
                return false;
            }
        }
        else if (!allele3.equals(s2)) {
            return false;
        }
        final IAlleleSpecies allele4 = m.getAllele1();
        if (allele4 == null) {
            if (s1 != null) {
                return false;
            }
        }
        else if (!allele4.equals(s1)) {
            return false;
        }
        return true;
    }
    
    public Seq<IMutation> getValidMutations(final ItemStack fromStack, final ItemStack toStack, final IBeeHousing beeHousing) {
        final Seq emptyMutations = (Seq)Seq$.MODULE$.empty();
        if (fromStack.func_190926_b() || toStack.func_190926_b()) {
            return (Seq<IMutation>)emptyMutations;
        }
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(fromStack);
        if (root == null || !root.isMember(toStack)) {
            return (Seq<IMutation>)emptyMutations;
        }
        if (!this.checkIndividualType(root, fromStack, 0)) {
            return (Seq<IMutation>)emptyMutations;
        }
        if (!this.checkIndividualType(root, toStack, 1)) {
            return (Seq<IMutation>)emptyMutations;
        }
        final IIndividual fromIndividual = root.getMember(fromStack);
        final IIndividual toIndividual = root.getMember(toStack);
        if (fromIndividual == null || toIndividual == null) {
            return (Seq<IMutation>)emptyMutations;
        }
        final IAlleleSpecies fromSpecies = fromIndividual.getGenome().getPrimary();
        final IAlleleSpecies toSpecies = toIndividual.getGenome().getPrimary();
        if (fromSpecies == null || toSpecies == null) {
            return (Seq<IMutation>)emptyMutations;
        }
        final Buffer mutations = (Buffer)JavaConverters$.MODULE$.asScalaBufferConverter(root.getCombinations((IAllele)fromSpecies)).asScala();
        return (Seq<IMutation>)((SeqLike)mutations.filter((Function1)new GeneticsHelper$$anonfun$getValidMutations.GeneticsHelper$$anonfun$getValidMutations$1(fromSpecies, toSpecies))).toSeq().filter((Function1)new GeneticsHelper$$anonfun$getValidMutations.GeneticsHelper$$anonfun$getValidMutations$2(beeHousing, fromIndividual, toIndividual, fromSpecies, toSpecies));
    }
    
    public boolean isPotentialMutationPair(final ItemStack fromStack, final ItemStack toStack, final IBeeHousing beeHousing) {
        if (fromStack.func_190926_b() && toStack.func_190926_b()) {
            return false;
        }
        if (toStack.func_190926_b()) {
            return this.isValidItemForSlot(fromStack, 0);
        }
        if (fromStack.func_190926_b()) {
            return this.isValidItemForSlot(toStack, 1);
        }
        return this.getValidMutations(fromStack, toStack, beeHousing).nonEmpty();
    }
    
    public ItemStack getMutationResult(final ItemStack fromStack, final ItemStack toStack, final IBeeHousing beeHousing) {
        final Seq valid = this.getValidMutations(fromStack, toStack, beeHousing);
        if (valid.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        IMutation mutation;
        if (valid.size() > 1) {
            final Seq secret = (Seq)valid.filter((Function1)new GeneticsHelper$$anonfun.GeneticsHelper$$anonfun$1());
            final Seq normal = (Seq)valid.filter((Function1)new GeneticsHelper$$anonfun.GeneticsHelper$$anonfun$2());
            mutation = (IMutation)(secret.nonEmpty() ? (normal.nonEmpty() ? ((this.random().nextInt(100) < MachineMutatron$.MODULE$.secretChance()) ? secret.apply(this.random().nextInt(secret.size())) : ((IMutation)normal.apply(this.random().nextInt(normal.size())))) : ((IMutation)secret.apply(this.random().nextInt(secret.size())))) : ((IMutation)normal.apply(this.random().nextInt(normal.size()))));
        }
        else {
            mutation = (IMutation)valid.head();
        }
        final IMutation selected = mutation;
        return this.getFinalMutationResult(selected, fromStack, true);
    }
    
    public ItemStack getFinalMutationResult(final IMutation selected, final ItemStack fromStack, final boolean applyDecay) {
        final ISpeciesRoot root = selected.getRoot();
        final IIndividual templateAsIndividual;
        final IIndividual individual = templateAsIndividual = root.templateAsIndividual(selected.getTemplate());
        ItemStack itemStack;
        if (templateAsIndividual instanceof IBee) {
            final IBee bee = (IBee)templateAsIndividual;
            final IBee orig = (IBee)root.getMember(fromStack);
            bee.mate((IIndividual)bee);
            bee.setIsNatural(orig.isNatural());
            itemStack = root.getMemberStack((IIndividual)bee, (ISpeciesType)EnumBeeType.QUEEN);
        }
        else if (templateAsIndividual instanceof ITree) {
            itemStack = root.getMemberStack((IIndividual)templateAsIndividual, (ISpeciesType)EnumGermlingType.SAPLING);
        }
        else {
            Gendustry$.MODULE$.logWarn(new StringBuilder().append((Object)"Don't know how to create mutation result for ").append((Object)individual.getClass().getName()).toString(), (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
            itemStack = new ItemStack((Item)Items$.MODULE$.waste());
        }
        final ItemStack res = itemStack;
        if (applyDecay) {
            return this.applyMutationDecayChance(res, fromStack);
        }
        return res;
    }
    
    public ItemStack applyMutationDecayChance(final ItemStack result, final ItemStack original) {
        final ISpeciesRoot speciesRoot;
        final ISpeciesRoot root = speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(result);
        if (speciesRoot instanceof IBeeRoot) {
            final IBeeRoot beeRoot = (IBeeRoot)speciesRoot;
            final IBee beeResult = beeRoot.getMember(result);
            final IBee beeOriginal = beeRoot.getMember(original);
            if (beeOriginal.isNatural()) {
                if (this.random().nextInt(100) < MachineMutatron$.MODULE$.degradeChanceNatural()) {
                    beeResult.setIsNatural(false);
                }
            }
            else if (this.random().nextInt(100) < MachineMutatron$.MODULE$.deathChanceArtificial()) {
                return new ItemStack((Item)Items$.MODULE$.waste());
            }
            beeResult.writeToNBT(result.func_77978_p());
            return result;
        }
        return result;
    }
    
    public void addMutationToTracker(final ItemStack in1, final ItemStack in2, final ItemStack out, final GameProfile player, final World world) {
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(in1);
        if (root != null && root.isMember(in1) && root.isMember(in2) && root.isMember(out)) {
            final IAlleleSpecies sp1 = root.getMember(in1).getGenome().getPrimary();
            final IAlleleSpecies sp2 = root.getMember(in2).getGenome().getPrimary();
            final IAlleleSpecies spR = root.getMember(out).getGenome().getPrimary();
            final IBreedingTracker tracker = root.getBreedingTracker(world, player);
            ((IterableLike)((TraversableLike)JavaConverters$.MODULE$.asScalaBufferConverter(root.getCombinations((IAllele)sp1)).asScala()).filter((Function1)new GeneticsHelper$$anonfun$addMutationToTracker.GeneticsHelper$$anonfun$addMutationToTracker$1(sp1, sp2, spR))).foreach((Function1)new GeneticsHelper$$anonfun$addMutationToTracker.GeneticsHelper$$anonfun$addMutationToTracker$2(tracker));
        }
    }
    
    public ItemStack individualFromTemplate(final ItemStack tpl, final boolean pristine) {
        final ISpeciesRoot root = GeneTemplate$.MODULE$.getSpecies(tpl);
        final Iterable samples = GeneTemplate$.MODULE$.getSamples(tpl);
        final IAllele[] template = root.getDefaultTemplate();
        samples.foreach((Function1)new GeneticsHelper$$anonfun$individualFromTemplate.GeneticsHelper$$anonfun$individualFromTemplate$1(template));
        final IIndividual individual = root.templateAsIndividual(template);
        individual.analyze();
        final ISpeciesRoot speciesRoot = root;
        ItemStack itemStack;
        if (speciesRoot instanceof IBeeRoot) {
            final IBeeRoot beeRoot = (IBeeRoot)speciesRoot;
            final IBee bee = (IBee)individual;
            bee.setIsNatural(pristine);
            bee.mate((IIndividual)bee);
            itemStack = beeRoot.getMemberStack((IIndividual)bee, (ISpeciesType)EnumBeeType.QUEEN);
        }
        else if (speciesRoot instanceof ITreeRoot) {
            itemStack = ((ITreeRoot)speciesRoot).getMemberStack(individual, (ISpeciesType)EnumGermlingType.SAPLING);
        }
        else if (speciesRoot instanceof IButterflyRoot) {
            itemStack = ((IButterflyRoot)speciesRoot).getMemberStack(individual, (ISpeciesType)EnumFlutterType.BUTTERFLY);
        }
        else {
            if (speciesRoot == null) {
                throw new MatchError((Object)speciesRoot);
            }
            Gendustry$.MODULE$.logWarn(new StringBuilder().append((Object)"Don't know how to create item from template ").append((Object)individual.getClass().getName()).toString(), (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
            itemStack = new ItemStack((Item)Items$.MODULE$.waste());
        }
        return itemStack;
    }
    
    public boolean individualFromTemplate$default$2() {
        return false;
    }
    
    public ItemStack templateFromSpeciesUID(final String uid) {
        final ISpeciesRoot root = ((IAlleleSpecies)AlleleManager.alleleRegistry.getAllele(uid)).getRoot();
        final IAllele[] template = root.getTemplate(uid);
        final ItemStack item = new ItemStack((Item)GeneTemplate$.MODULE$);
        Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])template).zipWithIndex(Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).withFilter((Function1)new GeneticsHelper$$anonfun$templateFromSpeciesUID.GeneticsHelper$$anonfun$templateFromSpeciesUID$1()).withFilter((Function1)new GeneticsHelper$$anonfun$templateFromSpeciesUID.GeneticsHelper$$anonfun$templateFromSpeciesUID$2()).foreach((Function1)new GeneticsHelper$$anonfun$templateFromSpeciesUID.GeneticsHelper$$anonfun$templateFromSpeciesUID$3(root, item));
        return item;
    }
    
    public Map<Object, IChromosomeType> getCleanKaryotype(final ISpeciesRoot root) {
        return (Map<Object, IChromosomeType>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])root.getKaryotype()).filter((Function1)new GeneticsHelper$$anonfun$getCleanKaryotype.GeneticsHelper$$anonfun$getCleanKaryotype$1(root))).map((Function1)new GeneticsHelper$$anonfun$getCleanKaryotype.GeneticsHelper$$anonfun$getCleanKaryotype$2(), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms());
    }
    
    public IAlleleSpecies getMutationSpecies(final IMutation m) {
        return (IAlleleSpecies)Predef$.MODULE$.refArrayOps((Object[])m.getTemplate()).find((Function1)new GeneticsHelper$$anonfun$getMutationSpecies.GeneticsHelper$$anonfun$getMutationSpecies$1(m.getRoot().getSpeciesChromosomeType().getAlleleClass())).getOrElse((Function0)new GeneticsHelper$$anonfun$getMutationSpecies.GeneticsHelper$$anonfun$getMutationSpecies$2(m));
    }
    
    public Option<ITree> getVanillaLeafPollen(final IBlockState state) {
        return (Option<ITree>)Option$.MODULE$.apply((Object)((ITreeRoot)AlleleManager.alleleRegistry.getSpeciesRoot("rootTrees")).getTranslator((Object)state.func_177230_c())).flatMap((Function1)new GeneticsHelper$$anonfun$getVanillaLeafPollen.GeneticsHelper$$anonfun$getVanillaLeafPollen$1(state));
    }
    
    public List<String> safeMutationConditions(final IMutation m) {
        List empty = null;
        try {
            (List)Option$.MODULE$.apply((Object)m.getSpecialConditions()).map((Function1)new GeneticsHelper$$anonfun$safeMutationConditions.GeneticsHelper$$anonfun$safeMutationConditions$1()).getOrElse((Function0)new GeneticsHelper$$anonfun$safeMutationConditions.GeneticsHelper$$anonfun$safeMutationConditions$2());
        }
        finally {
            final Throwable t;
            Gendustry$.MODULE$.logWarnException("Error getting conditions of mutation %s + %s => %s", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { m.getAllele0().getUID(), m.getAllele1().getUID(), this.getMutationSpecies(m).getUID() }));
            empty = List$.MODULE$.empty();
        }
        return (List<String>)empty;
    }
    
    private GeneticsHelper$() {
        MODULE$ = this;
        this.random = new Random();
    }
}
