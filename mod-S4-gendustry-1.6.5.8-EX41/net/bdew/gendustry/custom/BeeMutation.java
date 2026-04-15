// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import forestry.api.genetics.AlleleManager;
import scala.None$;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAlleleSpecies;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable$;
import scala.Option$;
import scala.collection.TraversableLike;
import scala.collection.Iterable;
import scala.collection.JavaConversions$;
import java.util.Collection;
import forestry.api.apiculture.IBeekeepingMode;
import net.bdew.gendustry.forestry.BeeModifiers$;
import forestry.api.apiculture.IBeeGenome;
import scala.runtime.BoxesRunTime;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import forestry.api.apiculture.IBeeHousing;
import scala.Function1;
import net.minecraft.util.ResourceLocation;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.IBeeRoot;
import net.minecraft.world.biome.Biome;
import net.minecraft.block.Block;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import scala.Option;
import forestry.api.apiculture.IAlleleBeeSpecies;
import scala.reflect.ScalaSignature;
import forestry.api.apiculture.IBeeMutation;

@ScalaSignature(bytes = "\u0006\u0001\tEa\u0001B\u0001\u0003\u0001-\u00111BQ3f\u001bV$\u0018\r^5p]*\u00111\u0001B\u0001\u0007GV\u001cHo\\7\u000b\u0005\u00151\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001aA\u0003\u0005\u0002\u000e%5\taB\u0003\u0002\u0010!\u0005!A.\u00198h\u0015\u0005\t\u0012\u0001\u00026bm\u0006L!a\u0005\b\u0003\r=\u0013'.Z2u!\t)B$D\u0001\u0017\u0015\t9\u0002$\u0001\u0006ba&\u001cW\u000f\u001c;ve\u0016T!!\u0007\u000e\u0002\u0007\u0005\u0004\u0018NC\u0001\u001c\u0003!1wN]3tiJL\u0018BA\u000f\u0017\u00051I%)Z3NkR\fG/[8o\u0011!y\u0002A!A!\u0002\u0013\u0001\u0013a\u00029be\u0016tG/\r\t\u0003+\u0005J!A\t\f\u0003#%\u000bE\u000e\\3mK\n+Wm\u00159fG&,7\u000f\u0003\u0005%\u0001\t\u0005\t\u0015!\u0003!\u0003\u001d\u0001\u0018M]3oiJB\u0001B\n\u0001\u0003\u0002\u0003\u0006I\u0001I\u0001\u0007e\u0016\u001cX\u000f\u001c;\t\u0011!\u0002!\u0011!Q\u0001\n%\naa\u00195b]\u000e,\u0007C\u0001\u0016.\u001b\u0005Y#\"\u0001\u0017\u0002\u000bM\u001c\u0017\r\\1\n\u00059Z#!\u0002$m_\u0006$\b\"\u0002\u0019\u0001\t\u0003\t\u0014A\u0002\u001fj]&$h\bF\u00033iU2t\u0007\u0005\u00024\u00015\t!\u0001C\u0003 _\u0001\u0007\u0001\u0005C\u0003%_\u0001\u0007\u0001\u0005C\u0003'_\u0001\u0007\u0001\u0005C\u0003)_\u0001\u0007\u0011\u0006C\u0004:\u0001\u0001\u0007I\u0011\u0001\u001e\u0002\u001dI,\u0017\u000fV3na\u0016\u0014\u0018\r^;sKV\t1\bE\u0002+yyJ!!P\u0016\u0003\r=\u0003H/[8o!\ty$)D\u0001A\u0015\t\t\u0005$\u0001\u0003d_J,\u0017BA\"A\u0005=)e.^7UK6\u0004XM]1ukJ,\u0007bB#\u0001\u0001\u0004%\tAR\u0001\u0013e\u0016\fH+Z7qKJ\fG/\u001e:f?\u0012*\u0017\u000f\u0006\u0002H\u0015B\u0011!\u0006S\u0005\u0003\u0013.\u0012A!\u00168ji\"91\nRA\u0001\u0002\u0004Y\u0014a\u0001=%c!1Q\n\u0001Q!\nm\nqB]3r)\u0016l\u0007/\u001a:biV\u0014X\r\t\u0005\b\u001f\u0002\u0001\r\u0011\"\u0001Q\u0003-\u0011X-\u001d%v[&$\u0017\u000e^=\u0016\u0003E\u00032A\u000b\u001fS!\ty4+\u0003\u0002U\u0001\naQI\\;n\u0011Vl\u0017\u000eZ5us\"9a\u000b\u0001a\u0001\n\u00039\u0016a\u0004:fc\"+X.\u001b3jif|F%Z9\u0015\u0005\u001dC\u0006bB&V\u0003\u0003\u0005\r!\u0015\u0005\u00075\u0002\u0001\u000b\u0015B)\u0002\u0019I,\u0017\u000fS;nS\u0012LG/\u001f\u0011\t\u000fq\u0003\u0001\u0019!C\u0001;\u0006A!/Z9CY>\u001c7.F\u0001_!\rQCh\u0018\t\u0003A\u0016l\u0011!\u0019\u0006\u0003E\u000e\fQA\u00197pG.T!\u0001\u001a\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018B\u00014b\u0005\u0015\u0011En\\2l\u0011\u001dA\u0007\u00011A\u0005\u0002%\fAB]3r\u00052|7m[0%KF$\"a\u00126\t\u000f-;\u0017\u0011!a\u0001=\"1A\u000e\u0001Q!\ny\u000b\u0011B]3r\u00052|7m\u001b\u0011\t\u000f9\u0004\u0001\u0019!C\u0001_\u0006a!/Z9CY>\u001c7.T3uCV\t\u0001\u000fE\u0002+yE\u0004\"A\u000b:\n\u0005M\\#aA%oi\"9Q\u000f\u0001a\u0001\n\u00031\u0018\u0001\u0005:fc\ncwnY6NKR\fw\fJ3r)\t9u\u000fC\u0004Li\u0006\u0005\t\u0019\u00019\t\re\u0004\u0001\u0015)\u0003q\u00035\u0011X-\u001d\"m_\u000e\\W*\u001a;bA!91\u0010\u0001a\u0001\n\u0003a\u0018\u0001\u0003:fc\nKw.\\3\u0016\u0003u\u00042A\u000b\u001f\u007f!\ry\u0018\u0011B\u0007\u0003\u0003\u0003QA!a\u0001\u0002\u0006\u0005)!-[8nK*\u0019\u0011qA2\u0002\u000b]|'\u000f\u001c3\n\t\u0005-\u0011\u0011\u0001\u0002\u0006\u0005&|W.\u001a\u0005\n\u0003\u001f\u0001\u0001\u0019!C\u0001\u0003#\tAB]3r\u0005&|W.Z0%KF$2aRA\n\u0011!Y\u0015QBA\u0001\u0002\u0004i\bbBA\f\u0001\u0001\u0006K!`\u0001\ne\u0016\f()[8nK\u0002Bq!a\u0007\u0001\t\u0003\ti\"\u0001\u0006sKF\u0014\u0015n\\7f\u0013\u0012,\"!a\b\u0011\t)b\u0014\u0011\u0005\t\u0005\u0003G\tI#\u0004\u0002\u0002&)\u0019\u0011qE2\u0002\tU$\u0018\u000e\\\u0005\u0005\u0003W\t)C\u0001\tSKN|WO]2f\u0019>\u001c\u0017\r^5p]\"9\u0011q\u0006\u0001\u0005\u0002\u0005E\u0012\u0001F4fi\ncwnY6V]\u0012,'\u000fS8vg&tw\rF\u0002`\u0003gA\u0001\"!\u000e\u0002.\u0001\u0007\u0011qG\u0001\u0002QB\u0019Q#!\u000f\n\u0007\u0005mbCA\u0006J\u0005\u0016,\u0007j\\;tS:<\u0007bBA \u0001\u0011\u0005\u0011\u0011I\u0001\u0019O\u0016$(\t\\8dW6+G/Y+oI\u0016\u0014\bj\\;tS:<GcA9\u0002D!A\u0011QGA\u001f\u0001\u0004\t9\u0004C\u0004\u0002H\u0001!\t!!\u0013\u0002\u000fQ,7\u000f\u001e*fcV!\u00111JA/)\u0019\ti%a\u0015\u0002pA\u0019!&a\u0014\n\u0007\u0005E3FA\u0004C_>dW-\u00198\t\u0011\u0005U\u0013Q\ta\u0001\u0003/\n1A]3r!\u0011QC(!\u0017\u0011\t\u0005m\u0013Q\f\u0007\u0001\t!\ty&!\u0012C\u0002\u0005\u0005$!\u0001+\u0012\t\u0005\r\u0014\u0011\u000e\t\u0004U\u0005\u0015\u0014bAA4W\t9aj\u001c;iS:<\u0007c\u0001\u0016\u0002l%\u0019\u0011QN\u0016\u0003\u0007\u0005s\u0017\u0010\u0003\u0005\u0002r\u0005\u0015\u0003\u0019AA-\u0003\u00051\bbBA;\u0001\u0011\u0005\u0013qO\u0001\nO\u0016$8\t[1oG\u0016$2\"KA=\u0003{\n\t)!\"\u0002\u0010\"A\u00111PA:\u0001\u0004\t9$A\u0004i_V\u001c\u0018N\\4\t\u000f\u0005}\u00141\u000fa\u0001A\u00059\u0011\r\u001c7fY\u0016\u0004\u0004bBAB\u0003g\u0002\r\u0001I\u0001\bC2dW\r\\32\u0011!\t9)a\u001dA\u0002\u0005%\u0015aB4f]>lW\r\r\t\u0004+\u0005-\u0015bAAG-\tQ\u0011JQ3f\u000f\u0016tw.\\3\t\u0011\u0005E\u00151\u000fa\u0001\u0003\u0013\u000bqaZ3o_6,\u0017\u0007C\u0005\u0002\u0016\u0002\u0011\r\u0011\"\u0011\u0002\u0018\u00069q-\u001a;S_>$XCAAM!\r)\u00121T\u0005\u0004\u0003;3\"\u0001C%CK\u0016\u0014vn\u001c;\t\u0011\u0005\u0005\u0006\u0001)A\u0005\u00033\u000b\u0001bZ3u%>|G\u000f\t\u0005\n\u0003K\u0003\u0001\u0019!C\u0001\u0003O\u000b\u0001\"[:TK\u000e\u0014X\r^\u000b\u0003\u0003\u001bB\u0011\"a+\u0001\u0001\u0004%\t!!,\u0002\u0019%\u001c8+Z2sKR|F%Z9\u0015\u0007\u001d\u000by\u000bC\u0005L\u0003S\u000b\t\u00111\u0001\u0002N!A\u00111\u0017\u0001!B\u0013\ti%A\u0005jgN+7M]3uA!9\u0011q\u0017\u0001\u0005B\u0005e\u0016AC4fiB\u000b'\u000f\u001e8feR!\u00111XAd!\u0011\ti,a1\u000e\u0005\u0005}&bAAa1\u0005Aq-\u001a8fi&\u001c7/\u0003\u0003\u0002F\u0006}&aB%BY2,G.\u001a\u0005\t\u0003\u0013\f)\f1\u0001\u0002<\u00061\u0011\r\u001c7fY\u0016Dq!!4\u0001\t\u0003\ny-A\u0005jgB\u000b'\u000f\u001e8feR!\u0011QJAi\u0011!\tI-a3A\u0002\u0005m\u0006bBAk\u0001\u0011\u0005\u0013q[\u0001\u0015O\u0016$8\u000b]3dS\u0006d7i\u001c8eSRLwN\\:\u0015\u0005\u0005e\u0007CBAn\u0003?\f\u0019/\u0004\u0002\u0002^*\u0019\u0011q\u0005\t\n\t\u0005\u0005\u0018Q\u001c\u0002\u000b\u0007>dG.Z2uS>t\u0007\u0003BAs\u0003Wt1AKAt\u0013\r\tIoK\u0001\u0007!J,G-\u001a4\n\t\u00055\u0018q\u001e\u0002\u0007'R\u0014\u0018N\\4\u000b\u0007\u0005%8\u0006C\u0004\u0002t\u0002!\t%!>\u0002\u001b\u001d,GOQ1tK\u000eC\u0017M\\2f)\u0005I\u0003\"CA}\u0001\t\u0007I\u0011IA~\u0003-9W\r\u001e+f[Bd\u0017\r^3\u0016\u0005\u0005u\b#\u0002\u0016\u0002\u0000\u0006m\u0016b\u0001B\u0001W\t)\u0011I\u001d:bs\"A!Q\u0001\u0001!\u0002\u0013\ti0\u0001\u0007hKR$V-\u001c9mCR,\u0007\u0005C\u0004\u0003\n\u0001!\tEa\u0003\u0002\u0015\u001d,G/\u00117mK2,\u0017\u0007F\u0001!\u0011\u001d\u0011y\u0001\u0001C!\u0005\u0017\t!bZ3u\u00032dW\r\\31\u0001")
public class BeeMutation implements IBeeMutation
{
    private final IAlleleBeeSpecies parent1;
    private final IAlleleBeeSpecies parent2;
    private final float chance;
    private Option<EnumTemperature> reqTemperature;
    private Option<EnumHumidity> reqHumidity;
    private Option<Block> reqBlock;
    private Option<Object> reqBlockMeta;
    private Option<Biome> reqBiome;
    private final IBeeRoot getRoot;
    private boolean isSecret;
    private final IAllele[] getTemplate;
    
    public Option<EnumTemperature> reqTemperature() {
        return this.reqTemperature;
    }
    
    public void reqTemperature_$eq(final Option<EnumTemperature> x$1) {
        this.reqTemperature = x$1;
    }
    
    public Option<EnumHumidity> reqHumidity() {
        return this.reqHumidity;
    }
    
    public void reqHumidity_$eq(final Option<EnumHumidity> x$1) {
        this.reqHumidity = x$1;
    }
    
    public Option<Block> reqBlock() {
        return this.reqBlock;
    }
    
    public void reqBlock_$eq(final Option<Block> x$1) {
        this.reqBlock = x$1;
    }
    
    public Option<Object> reqBlockMeta() {
        return this.reqBlockMeta;
    }
    
    public void reqBlockMeta_$eq(final Option<Object> x$1) {
        this.reqBlockMeta = x$1;
    }
    
    public Option<Biome> reqBiome() {
        return this.reqBiome;
    }
    
    public void reqBiome_$eq(final Option<Biome> x$1) {
        this.reqBiome = x$1;
    }
    
    public Option<ResourceLocation> reqBiomeId() {
        return (Option<ResourceLocation>)this.reqBiome().map((Function1)new BeeMutation$$anonfun$reqBiomeId.BeeMutation$$anonfun$reqBiomeId$1(this));
    }
    
    public Block getBlockUnderHousing(final IBeeHousing h) {
        final BlockPos c = h.getCoordinates();
        return (c.func_177956_o() > 0) ? h.getWorldObj().func_180495_p(c.func_177972_a(EnumFacing.DOWN)).func_177230_c() : null;
    }
    
    public int getBlockMetaUnderHousing(final IBeeHousing h) {
        final BlockPos c = h.getCoordinates();
        int func_176201_c;
        if (c.func_177956_o() > 0) {
            final IBlockState state = h.getWorldObj().func_180495_p(c.func_177972_a(EnumFacing.DOWN));
            func_176201_c = state.func_177230_c().func_176201_c(state);
        }
        else {
            func_176201_c = -1;
        }
        return func_176201_c;
    }
    
    public <T> boolean testReq(final Option<T> req, final T v) {
        return req.isEmpty() || BoxesRunTime.equals(req.get(), (Object)v);
    }
    
    public float getChance(final IBeeHousing housing, final IAlleleBeeSpecies allele0, final IAlleleBeeSpecies allele1, final IBeeGenome genome0, final IBeeGenome genome1) {
        final IAlleleBeeSpecies parent1 = this.parent1;
        Label_0112: {
            Label_0056: {
                if (allele0 == null) {
                    if (parent1 != null) {
                        break Label_0056;
                    }
                }
                else if (!allele0.equals(parent1)) {
                    break Label_0056;
                }
                final IAlleleBeeSpecies parent2 = this.parent2;
                if (allele1 == null) {
                    if (parent2 == null) {
                        break Label_0112;
                    }
                }
                else if (allele1.equals(parent2)) {
                    break Label_0112;
                }
            }
            final IAlleleBeeSpecies parent3 = this.parent2;
            if (allele0 == null) {
                if (parent3 != null) {
                    return 0.0f;
                }
            }
            else if (!allele0.equals(parent3)) {
                return 0.0f;
            }
            final IAlleleBeeSpecies parent4 = this.parent1;
            if (allele1 == null) {
                if (parent4 == null) {
                    break Label_0112;
                }
            }
            else if (allele1.equals(parent4)) {
                break Label_0112;
            }
            return 0.0f;
        }
        float n;
        if (this.testReq(this.reqTemperature(), housing.getTemperature())) {
            if (this.testReq(this.reqHumidity(), housing.getHumidity())) {
                if (this.testReq(this.reqBiomeId(), housing.getBiome().getRegistryName())) {
                    if (this.testReq(this.reqBlock(), this.getBlockUnderHousing(housing))) {
                        if (this.testReq(this.reqBlockMeta(), BoxesRunTime.boxToInteger(this.getBlockMetaUnderHousing(housing)))) {
                            final IBeekeepingMode bkm = this.getRoot().getBeekeepingMode(housing.getWorldObj());
                            float processedChance = this.chance;
                            processedChance *= BeeModifiers$.MODULE$.from(housing).getMutationModifier(genome0, genome1, processedChance);
                            processedChance = (n = processedChance * bkm.getBeeModifier().getMutationModifier(genome0, genome1, processedChance));
                        }
                        else {
                            n = 0.0f;
                        }
                    }
                    else {
                        n = 0.0f;
                    }
                }
                else {
                    n = 0.0f;
                }
            }
            else {
                n = 0.0f;
            }
        }
        else {
            n = 0.0f;
        }
        return n;
    }
    
    public IBeeRoot getRoot() {
        return this.getRoot;
    }
    
    public boolean isSecret() {
        return this.isSecret;
    }
    
    public void isSecret_$eq(final boolean x$1) {
        this.isSecret = x$1;
    }
    
    public IAllele getPartner(final IAllele allele) {
        final IAlleleBeeSpecies parent1 = this.parent1;
        Label_0032: {
            if (allele == null) {
                if (parent1 != null) {
                    break Label_0032;
                }
            }
            else if (!allele.equals(parent1)) {
                break Label_0032;
            }
            final IAlleleBeeSpecies alleleBeeSpecies = this.parent2;
            return (IAllele)alleleBeeSpecies;
        }
        final IAlleleBeeSpecies parent2 = this.parent2;
        if (allele == null) {
            if (parent2 != null) {
                return null;
            }
        }
        else if (!allele.equals(parent2)) {
            return null;
        }
        IAlleleBeeSpecies alleleBeeSpecies = this.parent1;
        return (IAllele)alleleBeeSpecies;
        alleleBeeSpecies = null;
        return (IAllele)alleleBeeSpecies;
    }
    
    public boolean isPartner(final IAllele allele) {
        final IAlleleBeeSpecies parent1 = this.parent1;
        if (allele == null) {
            if (parent1 == null) {
                return true;
            }
        }
        else if (allele.equals(parent1)) {
            return true;
        }
        final IAlleleBeeSpecies parent2 = this.parent2;
        if (allele == null) {
            if (parent2 == null) {
                return true;
            }
        }
        else if (allele.equals(parent2)) {
            return true;
        }
        return false;
        b = true;
        return b;
    }
    
    public Collection<String> getSpecialConditions() {
        return JavaConversions$.MODULE$.asJavaCollection((Iterable)((TraversableLike)((TraversableLike)Option$.MODULE$.option2Iterable(this.reqTemperature().map((Function1)new BeeMutation$$anonfun$getSpecialConditions.BeeMutation$$anonfun$getSpecialConditions$1(this))).$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable(this.reqHumidity().map((Function1)new BeeMutation$$anonfun$getSpecialConditions.BeeMutation$$anonfun$getSpecialConditions$2(this))), Iterable$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable(this.reqBiome().map((Function1)new BeeMutation$$anonfun$getSpecialConditions.BeeMutation$$anonfun$getSpecialConditions$3(this))), Iterable$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable(this.reqBlock().map((Function1)new BeeMutation$$anonfun$getSpecialConditions.BeeMutation$$anonfun$getSpecialConditions$4(this))), Iterable$.MODULE$.canBuildFrom()));
    }
    
    public float getBaseChance() {
        return this.chance;
    }
    
    public IAllele[] getTemplate() {
        return this.getTemplate;
    }
    
    public IAlleleBeeSpecies getAllele1() {
        return this.parent1;
    }
    
    public IAlleleBeeSpecies getAllele0() {
        return this.parent2;
    }
    
    public BeeMutation(final IAlleleBeeSpecies parent1, final IAlleleBeeSpecies parent2, final IAlleleBeeSpecies result, final float chance) {
        this.parent1 = parent1;
        this.parent2 = parent2;
        this.chance = chance;
        this.reqTemperature = (Option<EnumTemperature>)Option$.MODULE$.apply((Object)null);
        this.reqHumidity = (Option<EnumHumidity>)Option$.MODULE$.apply((Object)null);
        this.reqBlock = (Option<Block>)Option$.MODULE$.apply((Object)null);
        this.reqBlockMeta = (Option<Object>)None$.MODULE$;
        this.reqBiome = (Option<Biome>)Option$.MODULE$.apply((Object)null);
        this.getRoot = (IBeeRoot)AlleleManager.alleleRegistry.getSpeciesRoot("rootBees");
        this.isSecret = false;
        this.getTemplate = this.getRoot().getTemplate(result.getUID());
    }
}
