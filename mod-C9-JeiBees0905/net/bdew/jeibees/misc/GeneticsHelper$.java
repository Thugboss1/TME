// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.misc;

import forestry.api.arboriculture.ITree;
import scala.collection.GenTraversableOnce;
import scala.Predef;
import scala.collection.immutable.MapLike;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.apiculture.IAlleleBeeSpecies;
import scala.Tuple2;
import scala.collection.JavaConversions$;
import java.util.Map;
import scala.Function1;
import scala.collection.Seq;
import scala.collection.immutable.List$;
import scala.Predef$;
import scala.collection.immutable.List;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IIndividual;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import net.bdew.jeibees.Config$;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IAllele;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.lepidopterology.IButterflyRoot;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.ITreeRoot;
import scala.MatchError;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.IBeeRoot;
import forestry.api.genetics.ISpeciesType;
import scala.Enumeration;
import forestry.api.genetics.ISpeciesRoot;

public final class GeneticsHelper$
{
    public static final GeneticsHelper$ MODULE$;
    
    static {
        new GeneticsHelper$();
    }
    
    public ISpeciesType getSpeciesTypeForPosition(final ISpeciesRoot root, final Enumeration.Value position) {
        Object o;
        if (root instanceof IBeeRoot) {
            final Enumeration.Value p1 = GeneticsHelper.GeneticsHelper$Position$.MODULE$.P1();
            EnumBeeType enumBeeType = null;
            Label_0126: {
                Label_0051: {
                    if (p1 == null) {
                        if (position != null) {
                            break Label_0051;
                        }
                    }
                    else if (!p1.equals(position)) {
                        break Label_0051;
                    }
                    enumBeeType = EnumBeeType.PRINCESS;
                    break Label_0126;
                }
                final Enumeration.Value p2 = GeneticsHelper.GeneticsHelper$Position$.MODULE$.P2();
                Label_0090: {
                    if (p2 == null) {
                        if (position != null) {
                            break Label_0090;
                        }
                    }
                    else if (!p2.equals(position)) {
                        break Label_0090;
                    }
                    enumBeeType = EnumBeeType.DRONE;
                    break Label_0126;
                }
                final Enumeration.Value res = GeneticsHelper.GeneticsHelper$Position$.MODULE$.RES();
                if (res == null) {
                    if (position != null) {
                        throw new MatchError((Object)position);
                    }
                }
                else if (!res.equals(position)) {
                    throw new MatchError((Object)position);
                }
                enumBeeType = EnumBeeType.QUEEN;
            }
            o = enumBeeType;
        }
        else if (root instanceof ITreeRoot) {
            o = EnumGermlingType.SAPLING;
        }
        else if (root instanceof IButterflyRoot) {
            o = EnumFlutterType.BUTTERFLY;
        }
        else {
            o = root.getIconType();
        }
        return (ISpeciesType)o;
    }
    
    public ItemStack getItemFromTemplate(final ISpeciesRoot root, final IAllele[] tpl, final Enumeration.Value position) {
        final IIndividual individual = root.templateAsIndividual(tpl);
        if (Config$.MODULE$.identifyGenome()) {
            BoxesRunTime.boxToBoolean(individual.analyze());
        }
        else {
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        return root.getMemberStack(individual, this.getSpeciesTypeForPosition(root, position));
    }
    
    public ItemStack getItemFromSpecies(final IAlleleSpecies species, final Enumeration.Value position) {
        final ISpeciesRoot root = species.getRoot();
        final IAllele[] tpl = root.getTemplate(species.getUID());
        return this.getItemFromTemplate(root, tpl, position);
    }
    
    public List<ISpeciesType> getAllSpeciesTypes(final ISpeciesRoot root) {
        List list;
        if (root instanceof IBeeRoot) {
            list = Predef$.MODULE$.refArrayOps((Object[])EnumBeeType.VALUES).toList();
        }
        else if (root instanceof ITreeRoot) {
            list = Predef$.MODULE$.refArrayOps((Object[])EnumGermlingType.VALUES).toList();
        }
        else if (root instanceof IButterflyRoot) {
            list = Predef$.MODULE$.refArrayOps((Object[])EnumFlutterType.VALUES).toList();
        }
        else {
            list = List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new ISpeciesType[] { root.getIconType() }));
        }
        return (List<ISpeciesType>)list;
    }
    
    public List<ItemStack> getAllItemsFromTemplate(final ISpeciesRoot root, final IAllele[] tpl) {
        final IIndividual individual = root.templateAsIndividual(tpl);
        if (Config$.MODULE$.identifyGenome()) {
            BoxesRunTime.boxToBoolean(individual.analyze());
        }
        else {
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        return (List<ItemStack>)this.getAllSpeciesTypes(root).map((Function1)new GeneticsHelper$$anonfun$getAllItemsFromTemplate.GeneticsHelper$$anonfun$getAllItemsFromTemplate$1(root, individual), List$.MODULE$.canBuildFrom());
    }
    
    public List<ItemStack> getAllItemsFromSpecies(final IAlleleSpecies species) {
        final ISpeciesRoot root = species.getRoot();
        final IAllele[] tpl = root.getTemplate(species.getUID());
        return this.getAllItemsFromTemplate(root, tpl);
    }
    
    public scala.collection.immutable.Map<ItemStack, Object> fixMap(final Map<ItemStack, Float> j) {
        return (scala.collection.immutable.Map<ItemStack, Object>)JavaConversions$.MODULE$.mapAsScalaMap((Map)j).mapValues((Function1)new GeneticsHelper$$anonfun$fixMap.GeneticsHelper$$anonfun$fixMap$1()).toMap(Predef$.MODULE$.$conforms());
    }
    
    public Tuple2<scala.collection.immutable.Map<ItemStack, Object>, scala.collection.immutable.Map<ItemStack, Object>> getProduceAndSpecialty(final IAlleleSpecies species) {
        Tuple2 tuple2;
        if (species instanceof IAlleleBeeSpecies) {
            final IAlleleBeeSpecies alleleBeeSpecies = (IAlleleBeeSpecies)species;
            tuple2 = new Tuple2((Object)this.fixMap(alleleBeeSpecies.getProductChances()), (Object)this.fixMap(alleleBeeSpecies.getSpecialtyChances()));
        }
        else if (species instanceof IAlleleTreeSpecies) {
            final IAlleleTreeSpecies alleleTreeSpecies = (IAlleleTreeSpecies)species;
            final ITreeRoot root = alleleTreeSpecies.getRoot();
            final IAllele[] template = root.getTemplate(alleleTreeSpecies.getUID());
            final ITree individual = root.templateAsIndividual(template);
            tuple2 = new Tuple2((Object)((MapLike)Predef$.MODULE$.Map().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Tuple2[] { Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)alleleTreeSpecies.getWoodProvider().getWoodStack()), (Object)BoxesRunTime.boxToFloat(1.0f)) }))).$plus$plus((GenTraversableOnce)this.fixMap(individual.getProducts())), (Object)this.fixMap(individual.getSpecialties()));
        }
        else {
            tuple2 = new Tuple2((Object)Predef$.MODULE$.Map().empty(), (Object)Predef$.MODULE$.Map().empty());
        }
        return (Tuple2<scala.collection.immutable.Map<ItemStack, Object>, scala.collection.immutable.Map<ItemStack, Object>>)tuple2;
    }
    
    private GeneticsHelper$() {
        MODULE$ = this;
    }
}
