// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import scala.collection.Iterable$;
import net.minecraft.world.biome.Biome;
import scala.collection.JavaConversions$;
import net.minecraft.block.Block;
import scala.Tuple2;
import scala.collection.immutable.Set;
import net.bdew.gendustry.custom.hives.BlockFilterList;
import scala.collection.TraversableOnce;
import scala.Function1;
import scala.MatchError;
import net.bdew.gendustry.config.loader.BlockFilterRef;
import net.bdew.gendustry.custom.hives.BlockFilterReplaceable$;
import net.bdew.gendustry.config.loader.BlockFilterDefReplaceable$;
import net.bdew.gendustry.custom.hives.BlockFilterLeaves$;
import net.bdew.gendustry.config.loader.BlockFilterDefLeaves$;
import net.bdew.gendustry.custom.hives.BlockFilterAir$;
import net.bdew.gendustry.config.loader.BlockFilterDefAir$;
import net.bdew.gendustry.custom.hives.BlockFilter;
import net.bdew.gendustry.config.loader.BlockFilterDef;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import scala.collection.Iterable;
import net.bdew.lib.Misc$;
import scala.Option;
import net.bdew.gendustry.config.loader.HiveDefStatement;
import scala.collection.immutable.List$;
import net.bdew.gendustry.custom.hives.HiveDescription;
import scala.collection.immutable.Map;
import net.bdew.gendustry.config.loader.CSHiveDefinition;
import scala.collection.immutable.List;

public final class CustomHives$
{
    public static final CustomHives$ MODULE$;
    private List<CSHiveDefinition> definitions;
    private Map<String, HiveDescription> hives;
    
    static {
        new CustomHives$();
    }
    
    public List<CSHiveDefinition> definitions() {
        return this.definitions;
    }
    
    public void definitions_$eq(final List<CSHiveDefinition> x$1) {
        this.definitions = x$1;
    }
    
    public Map<String, HiveDescription> hives() {
        return this.hives;
    }
    
    public void hives_$eq(final Map<String, HiveDescription> x$1) {
        this.hives = x$1;
    }
    
    public void registerHiveDefinition(final CSHiveDefinition definition) {
        this.definitions_$eq((List<CSHiveDefinition>)this.definitions().$colon$plus((Object)definition, List$.MODULE$.canBuildFrom()));
    }
    
    public <T extends HiveDefStatement> Option<T> getSingleStatement(final CSHiveDefinition definition, final Class<T> cls) {
        final Iterable l = Misc$.MODULE$.filterType((Iterable)definition.definition(), (Class)cls);
        if (l.size() > 1) {
            Gendustry$.MODULE$.logWarn("Multiple entries of type %s in BeeHive definition '%s' - all but the first one will be ignored", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { cls.getSimpleName(), definition.id() }));
        }
        return (Option<T>)l.headOption();
    }
    
    public BlockFilter resolveFilter(final BlockFilterDef f) {
        BlockFilter blockFilter;
        if (BlockFilterDefAir$.MODULE$.equals(f)) {
            blockFilter = BlockFilterAir$.MODULE$;
        }
        else if (BlockFilterDefLeaves$.MODULE$.equals(f)) {
            blockFilter = BlockFilterLeaves$.MODULE$;
        }
        else if (BlockFilterDefReplaceable$.MODULE$.equals(f)) {
            blockFilter = BlockFilterReplaceable$.MODULE$;
        }
        else {
            if (!(f instanceof BlockFilterRef)) {
                throw new MatchError((Object)f);
            }
            final List list = ((BlockFilterRef)f).blocks();
            final List blocks = (List)list.flatMap((Function1)new CustomHives$$anonfun.CustomHives$$anonfun$4(f), List$.MODULE$.canBuildFrom());
            blockFilter = new BlockFilterList((Set<Tuple2<Block, Object>>)((TraversableOnce)blocks.flatten((Function1)new CustomHives$$anonfun$resolveFilter.CustomHives$$anonfun$resolveFilter$1())).toSet());
        }
        return blockFilter;
    }
    
    public void registerHives() {
        final Map validBiomes = ((TraversableOnce)JavaConversions$.MODULE$.iterableAsScalaIterable((java.lang.Iterable)Biome.field_185377_q).map((Function1)new CustomHives$$anonfun.CustomHives$$anonfun$5(), Iterable$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
        this.definitions().foreach((Function1)new CustomHives$$anonfun$registerHives.CustomHives$$anonfun$registerHives$1(validBiomes));
        this.definitions_$eq((List<CSHiveDefinition>)List$.MODULE$.empty());
    }
    
    private CustomHives$() {
        MODULE$ = this;
        this.definitions = (List<CSHiveDefinition>)List$.MODULE$.empty();
        this.hives = (Map<String, HiveDescription>)Predef$.MODULE$.Map().empty();
    }
}
