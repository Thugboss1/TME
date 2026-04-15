// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import scala.collection.Seq;
import net.bdew.gendustry.Gendustry$;
import java.util.Locale;
import net.bdew.lib.Misc$;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.core.IModelManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.apiculture.EnumBeeType;
import net.bdew.lib.recipes.gencfg.EntryStr;
import scala.Function0;
import scala.Option$;
import net.bdew.lib.helpers.NonNullHelper$;
import scala.collection.Iterable$;
import scala.collection.GenTraversableOnce;
import forestry.api.genetics.IMutation;
import forestry.api.genetics.AlleleManager;
import net.minecraft.util.NonNullList;
import forestry.api.genetics.IIndividual;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import scala.runtime.NonLocalReturnControl;
import net.bdew.gendustry.forestry.ForestryItems$;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import forestry.api.genetics.IAllele;
import scala.collection.JavaConversions$;
import scala.runtime.IntRef;
import scala.collection.immutable.Map$;
import scala.collection.JavaConverters$;
import scala.Predef$;
import scala.Function1;
import scala.collection.immutable.List$;
import net.bdew.lib.recipes.lootlist.EntryLootList;
import net.bdew.gendustry.config.loader.TuningLoader$;
import scala.collection.TraversableOnce;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxedUnit;
import scala.collection.mutable.Set;
import forestry.api.genetics.IAlleleSpecies;
import scala.collection.mutable.Set$;
import forestry.api.apiculture.IBeeRoot;
import net.minecraft.item.ItemStack;
import scala.collection.immutable.Map;
import forestry.api.genetics.IClassification;
import forestry.api.core.EnumTemperature;
import forestry.api.core.EnumHumidity;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import scala.reflect.ScalaSignature;
import forestry.api.apiculture.IAlleleBeeSpecies;

@ScalaSignature(bytes = "\u0006\u0001\t]f\u0001B\u0001\u0003\u0001-\u0011!BQ3f'B,7-[3t\u0015\t\u0019A!\u0001\u0004dkN$x.\u001c\u0006\u0003\u000b\u0019\t\u0011bZ3oIV\u001cHO]=\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0004\u00011!\u0002CA\u0007\u0013\u001b\u0005q!BA\b\u0011\u0003\u0011a\u0017M\\4\u000b\u0003E\tAA[1wC&\u00111C\u0004\u0002\u0007\u001f\nTWm\u0019;\u0011\u0005UaR\"\u0001\f\u000b\u0005]A\u0012AC1qS\u000e,H\u000e^;sK*\u0011\u0011DG\u0001\u0004CBL'\"A\u000e\u0002\u0011\u0019|'/Z:uefL!!\b\f\u0003#%\u000bE\u000e\\3mK\n+Wm\u00159fG&,7\u000f\u0003\u0005 \u0001\t\u0005\t\u0015!\u0003!\u0003\r\u0019gm\u001a\t\u0003C!j\u0011A\t\u0006\u0003G\u0011\naaZ3oG\u001a<'BA\u0013'\u0003\u001d\u0011XmY5qKNT!a\n\u0004\u0002\u00071L'-\u0003\u0002*E\ti1i\u001c8gS\u001e\u001cVm\u0019;j_:D\u0001b\u000b\u0001\u0003\u0002\u0003\u0006I\u0001L\u0001\u0006S\u0012,g\u000e\u001e\t\u0003[Mr!AL\u0019\u000e\u0003=R\u0011\u0001M\u0001\u0006g\u000e\fG.Y\u0005\u0003e=\na\u0001\u0015:fI\u00164\u0017B\u0001\u001b6\u0005\u0019\u0019FO]5oO*\u0011!g\f\u0005\u0006o\u0001!\t\u0001O\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0007eZD\b\u0005\u0002;\u00015\t!\u0001C\u0003 m\u0001\u0007\u0001\u0005C\u0003,m\u0001\u0007A\u0006C\u0004?\u0001\t\u0007I\u0011I \u0002\u000f\u001d,GOT1nKV\t\u0001\t\u0005\u0002\u000e\u0003&\u0011AG\u0004\u0005\u0007\u0007\u0002\u0001\u000b\u0011\u0002!\u0002\u0011\u001d,GOT1nK\u0002Bq!\u0012\u0001C\u0002\u0013\u0005s(A\u0007hKR\fE\u000e\\3mK:\u000bW.\u001a\u0005\u0007\u000f\u0002\u0001\u000b\u0011\u0002!\u0002\u001d\u001d,G/\u00117mK2,g*Y7fA!9\u0011\n\u0001b\u0001\n\u0003R\u0015AC5t\t>l\u0017N\\1oiV\t1\n\u0005\u0002/\u0019&\u0011Qj\f\u0002\b\u0005>|G.Z1o\u0011\u0019y\u0005\u0001)A\u0005\u0017\u0006Y\u0011n\u001d#p[&t\u0017M\u001c;!\u0011\u001d\t\u0006A1A\u0005B}\naaZ3u+&#\u0005BB*\u0001A\u0003%\u0001)A\u0004hKR,\u0016\n\u0012\u0011\t\u000bU\u0003A\u0011\t,\u0002%\u001d,G/\u00168m_\u000e\fG.\u001b>fI:\u000bW.\u001a\u000b\u0002\u0001\"9\u0001\f\u0001b\u0001\n\u0003R\u0015\u0001C5t'\u0016\u001c'/\u001a;\t\ri\u0003\u0001\u0015!\u0003L\u0003%I7oU3de\u0016$\b\u0005C\u0004]\u0001\t\u0007I\u0011\t&\u0002\u0013%\u001c8i\\;oi\u0016$\u0007B\u00020\u0001A\u0003%1*\u0001\u0006jg\u000e{WO\u001c;fI\u0002Bq\u0001\u0019\u0001C\u0002\u0013\u0005#*A\u0005iCN,eMZ3di\"1!\r\u0001Q\u0001\n-\u000b!\u0002[1t\u000b\u001a4Wm\u0019;!\u0011\u001d!\u0007A1A\u0005B\u0015\f1bZ3u\u0011Vl\u0017\u000eZ5usV\ta\r\u0005\u0002hU6\t\u0001N\u0003\u0002j1\u0005!1m\u001c:f\u0013\tY\u0007N\u0001\u0007F]Vl\u0007*^7jI&$\u0018\u0010\u0003\u0004n\u0001\u0001\u0006IAZ\u0001\rO\u0016$\b*^7jI&$\u0018\u0010\t\u0005\b_\u0002\u0011\r\u0011\"\u0011q\u000399W\r\u001e+f[B,'/\u0019;ve\u0016,\u0012!\u001d\t\u0003OJL!a\u001d5\u0003\u001f\u0015sW/\u001c+f[B,'/\u0019;ve\u0016Da!\u001e\u0001!\u0002\u0013\t\u0018aD4fiR+W\u000e]3sCR,(/\u001a\u0011\t\u000f]\u0004!\u0019!C!q\u0006Iq-\u001a;Ce\u0006t7\r[\u000b\u0002sB\u0011!0`\u0007\u0002w*\u0011A\u0010G\u0001\tO\u0016tW\r^5dg&\u0011ap\u001f\u0002\u0010\u0013\u000ec\u0017m]:jM&\u001c\u0017\r^5p]\"9\u0011\u0011\u0001\u0001!\u0002\u0013I\u0018AC4fi\n\u0013\u0018M\\2iA!I\u0011Q\u0001\u0001C\u0002\u0013\u0005\u0013qA\u0001\rO\u0016$\u0018)\u001e;i_JLG/_\u000b\u0002Y!9\u00111\u0002\u0001!\u0002\u0013a\u0013!D4fi\u0006+H\u000f[8sSRL\b\u0005C\u0005\u0002\u0010\u0001\u0011\r\u0011\"\u0011\u0002\b\u0005Yq-\u001a;CS:|W.[1m\u0011\u001d\t\u0019\u0002\u0001Q\u0001\n1\nAbZ3u\u0005&tw.\\5bY\u0002B\u0001\"a\u0006\u0001\u0005\u0004%\teP\u0001\u000fO\u0016$H)Z:de&\u0004H/[8o\u0011\u001d\tY\u0002\u0001Q\u0001\n\u0001\u000bqbZ3u\t\u0016\u001c8M]5qi&|g\u000e\t\u0005\b\u0003?\u0001A\u0011IA\u0011\u0003)I7OS;cS2\fg\u000e\u001e\u000b\u0006\u0017\u0006\r\u0012Q\u0006\u0005\t\u0003K\ti\u00021\u0001\u0002(\u00051q-\u001a8p[\u0016\u00042!FA\u0015\u0013\r\tYC\u0006\u0002\u000b\u0013\n+WmR3o_6,\u0007\u0002CA\u0018\u0003;\u0001\r!!\r\u0002\u000f!|Wo]5oOB\u0019Q#a\r\n\u0007\u0005UbCA\u0006J\u0005\u0016,\u0007j\\;tS:<\u0007bBA\u001d\u0001\u0011\u0005\u00111H\u0001\u0010aJ,\u0007/\u0019:f\u0019>|G\u000fT5tiR!\u0011QHA-!\u001di\u0013qHA\"\u0003'J1!!\u00116\u0005\ri\u0015\r\u001d\t\u0005\u0003\u000b\ny%\u0004\u0002\u0002H)!\u0011\u0011JA&\u0003\u0011IG/Z7\u000b\u0007\u00055\u0003\"A\u0005nS:,7M]1gi&!\u0011\u0011KA$\u0005%IE/Z7Ti\u0006\u001c7\u000eE\u0002/\u0003+J1!a\u00160\u0005\u00151En\\1u\u0011\u001d\tY&a\u000eA\u00021\nAA\\1nK\"I\u0011q\f\u0001C\u0002\u0013\u0005\u0011\u0011M\u0001\taJ|G-^2ugV\u0011\u0011Q\b\u0005\t\u0003K\u0002\u0001\u0015!\u0003\u0002>\u0005I\u0001O]8ek\u000e$8\u000f\t\u0005\n\u0003S\u0002!\u0019!C\u0001\u0003C\n\u0011b\u001d9fG&\fG\u000e^=\t\u0011\u00055\u0004\u0001)A\u0005\u0003{\t!b\u001d9fG&\fG\u000e^=!\u0011\u001d\t\t\b\u0001C!\u0003g\n\u0011cZ3u!J|G-^2u\u0007\"\fgnY3t)\t\t)\b\u0005\u0005\u0002x\u0005u\u00141IA@\u001b\t\tIHC\u0002\u0002|A\tA!\u001e;jY&!\u0011\u0011IA=!\ri\u0011\u0011Q\u0005\u0004\u0003/r\u0001bBAC\u0001\u0011\u0005\u00131O\u0001\u0014O\u0016$8\u000b]3dS\u0006dG/_\"iC:\u001cWm\u001d\u0005\t\u0003\u0013\u0003!\u0019!C!\u0015\u0006Y\u0011n\u001d(pGR,(O\\1m\u0011\u001d\ti\t\u0001Q\u0001\n-\u000bA\"[:O_\u000e$XO\u001d8bY\u0002B\u0011\"!%\u0001\u0005\u0004%\t%a%\u0002\u000f\u001d,GOU8piV\u0011\u0011Q\u0013\t\u0004+\u0005]\u0015bAAM-\tA\u0011JQ3f%>|G\u000f\u0003\u0005\u0002\u001e\u0002\u0001\u000b\u0011BAK\u0003!9W\r\u001e*p_R\u0004\u0003BCAQ\u0001!\u0015\r\u0011\"\u0011\u0002$\u0006iq-\u001a;D_6\u0004H.\u001a=jif,\"!!*\u0011\u00079\n9+C\u0002\u0002*>\u00121!\u00138u\u0011)\ti\u000b\u0001E\u0001B\u0003&\u0011QU\u0001\u000fO\u0016$8i\\7qY\u0016D\u0018\u000e^=!\u0011\u001d\t\t\f\u0001C\u0005\u0003g\u000bQcZ3u\u001bV$\u0018\r^5p]B\u000bG\u000f\u001b'f]\u001e$\b\u000e\u0006\u0004\u0002&\u0006U\u0016q\u0018\u0005\t\u0003o\u000by\u000b1\u0001\u0002:\u000691\u000f]3dS\u0016\u001c\bc\u0001>\u0002<&\u0019\u0011QX>\u0003\u001d%\u000bE\u000e\\3mKN\u0003XmY5fg\"A\u0011\u0011YAX\u0001\u0004\t\u0019-\u0001\bfq\u000edW\u000fZ3Ta\u0016\u001c\u0017.Z:\u0011\r\u0005\u0015\u0017qZA]\u001b\t\t9M\u0003\u0003\u0002J\u0006-\u0017aB7vi\u0006\u0014G.\u001a\u0006\u0004\u0003\u001b|\u0013AC2pY2,7\r^5p]&!\u0011\u0011[Ad\u0005\r\u0019V\r\u001e\u0005\b\u0003+\u0004A\u0011IAl\u0003Y9W\r\u001e*fg\u0016\f'o\u00195Tk&$\u0018MY5mSRLH\u0003BA*\u00033D\u0001\"a7\u0002T\u0002\u0007\u00111I\u0001\nSR,Wn\u0015;bG.Dq!a8\u0001\t\u0003\n\t/A\thKR\u0014Vm]3be\u000eD'i\\;oif$\"\"a9\u0002n\u0006m(1\u0003B\u000f!\u0019\t)/!;\u0002D5\u0011\u0011q\u001d\u0006\u0005\u0003w\nY%\u0003\u0003\u0002l\u0006\u001d(a\u0003(p]:+H\u000e\u001c'jgRD\u0001\"a<\u0002^\u0002\u0007\u0011\u0011_\u0001\u0006o>\u0014H\u000e\u001a\t\u0005\u0003g\f90\u0004\u0002\u0002v*!\u0011q^A&\u0013\u0011\tI0!>\u0003\u000b]{'\u000f\u001c3\t\u0011\u0005u\u0018Q\u001ca\u0001\u0003\u007f\f!B]3tK\u0006\u00148\r[3s!\u0011\u0011\tAa\u0004\u000e\u0005\t\r!\u0002\u0002B\u0003\u0005\u000f\tq!Y;uQ2L'M\u0003\u0003\u0003\n\t-\u0011AB7pU\u0006twM\u0003\u0002\u0003\u000e\u0005\u00191m\\7\n\t\tE!1\u0001\u0002\f\u000f\u0006lW\r\u0015:pM&dW\r\u0003\u0005\u0003\u0016\u0005u\u0007\u0019\u0001B\f\u0003)Ig\u000eZ5wS\u0012,\u0018\r\u001c\t\u0004u\ne\u0011b\u0001B\u000ew\nY\u0011*\u00138eSZLG-^1m\u0011!\u0011y\"!8A\u0002\u0005\u0015\u0016a\u00032pk:$\u0018\u0010T3wK2DqAa\t\u0001\t\u0003\u0011)#A\u0006hKR$V-\u001c9mCR,WC\u0001B\u0014!\u0015q#\u0011\u0006B\u0017\u0013\r\u0011Yc\f\u0002\u0006\u0003J\u0014\u0018-\u001f\t\u0004u\n=\u0012b\u0001B\u0019w\n9\u0011*\u00117mK2,\u0007b\u0002B\u001b\u0001\u0011\u0005#qG\u0001\tO\u0016$Xj\u001c3fYR!!\u0011\bB)!\u0011\u0011YD!\u0014\u000e\u0005\tu\"\u0002\u0002B \u0005\u0003\nQ!\\8eK2TAAa\u0011\u0003F\u0005)!\r\\8dW*!!q\tB%\u0003!\u0011XM\u001c3fe\u0016\u0014(\u0002\u0002B&\u0003\u0017\naa\u00197jK:$\u0018\u0002\u0002B(\u0005{\u0011Q#T8eK2\u0014Vm]8ve\u000e,Gj\\2bi&|g\u000e\u0003\u0005\u0003T\tM\u0002\u0019\u0001B+\u0003\u0011Y\u0017N\u001c3\u0011\u0007U\u00119&C\u0002\u0003ZY\u00111\"\u00128v[\n+W\rV=qK\"B!1\u0007B/\u0005c\u0012\u0019\b\u0005\u0003\u0003`\t5TB\u0001B1\u0015\u0011\u0011\u0019G!\u001a\u0002\u0015I,G.Y;oG\",'O\u0003\u0003\u0003h\t%\u0014a\u00014nY*\u0019!1\u000e\u0005\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&!!q\u000eB1\u0005!\u0019\u0016\u000eZ3P]2L\u0018!\u0002<bYV,GE\u0001B;\u0013\u0011\u00119H!\u001f\u0002\r\rc\u0015*\u0012(U\u0015\u0011\u0011YH!\u0019\u0002\tMKG-\u001a\u0005\b\u0005\u007f\u0002A\u0011\tBA\u00039\u0011XmZ5ti\u0016\u0014Xj\u001c3fYN$bAa!\u0003\n\nE\u0005c\u0001\u0018\u0003\u0006&\u0019!qQ\u0018\u0003\tUs\u0017\u000e\u001e\u0005\t\u0003\u0013\u0012i\b1\u0001\u0003\fB!\u0011Q\tBG\u0013\u0011\u0011y)a\u0012\u0003\t%#X-\u001c\u0005\t\u0005'\u0013i\b1\u0001\u0003\u0016\u00069Q.\u00198bO\u0016\u0014\bcA4\u0003\u0018&\u0019!\u0011\u00145\u0003\u001b%ku\u000eZ3m\u001b\u0006t\u0017mZ3sQ!\u0011iH!\u0018\u0003r\tM\u0004\"\u0003BP\u0001\t\u0007I\u0011AAR\u00035\u0001(/[7bef\u001cu\u000e\\8ve\"A!1\u0015\u0001!\u0002\u0013\t)+\u0001\bqe&l\u0017M]=D_2|WO\u001d\u0011\t\u0013\t\u001d\u0006A1A\u0005\u0002\u0005\r\u0016aD:fG>tG-\u0019:z\u0007>dw.\u001e:\t\u0011\t-\u0006\u0001)A\u0005\u0003K\u000b\u0001c]3d_:$\u0017M]=D_2|WO\u001d\u0011\t\u000f\t=\u0006\u0001\"\u0011\u00032\u0006yq-\u001a;TaJLG/Z\"pY>,(\u000f\u0006\u0003\u0002&\nM\u0006\u0002\u0003B[\u0005[\u0003\r!!*\u0002\u0015I,g\u000eZ3s!\u0006\u001c8\u000f")
public class BeeSpecies implements IAlleleBeeSpecies
{
    private final ConfigSection cfg;
    private final String ident;
    private final String getName;
    private final String getAlleleName;
    private final boolean isDominant;
    private final String getUID;
    private final boolean isSecret;
    private final boolean isCounted;
    private final boolean hasEffect;
    private final EnumHumidity getHumidity;
    private final EnumTemperature getTemperature;
    private final IClassification getBranch;
    private final String getAuthority;
    private final String getBinomial;
    private final String getDescription;
    private final Map<ItemStack, Object> products;
    private final Map<ItemStack, Object> specialty;
    private final boolean isNocturnal;
    private final IBeeRoot getRoot;
    private int getComplexity;
    private final int primaryColour;
    private final int secondaryColour;
    private volatile boolean bitmap$0;
    
    private int getComplexity$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.getComplexity = 1 + this.net$bdew$gendustry$custom$BeeSpecies$$getMutationPathLength((IAlleleSpecies)this, (Set<IAlleleSpecies>)Set$.MODULE$.empty());
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.getComplexity;
        }
    }
    
    public String getName() {
        return this.getName;
    }
    
    public String getAlleleName() {
        return this.getAlleleName;
    }
    
    public boolean isDominant() {
        return this.isDominant;
    }
    
    public String getUID() {
        return this.getUID;
    }
    
    public String getUnlocalizedName() {
        return new StringBuilder().append((Object)"gendustry.bees.species.").append((Object)this.ident).toString();
    }
    
    public boolean isSecret() {
        return this.isSecret;
    }
    
    public boolean isCounted() {
        return this.isCounted;
    }
    
    public boolean hasEffect() {
        return this.hasEffect;
    }
    
    public EnumHumidity getHumidity() {
        return this.getHumidity;
    }
    
    public EnumTemperature getTemperature() {
        return this.getTemperature;
    }
    
    public IClassification getBranch() {
        return this.getBranch;
    }
    
    public String getAuthority() {
        return this.getAuthority;
    }
    
    public String getBinomial() {
        return this.getBinomial;
    }
    
    public String getDescription() {
        return this.getDescription;
    }
    
    public boolean isJubilant(final IBeeGenome genome, final IBeeHousing housing) {
        return true;
    }
    
    public Map<ItemStack, Object> prepareLootList(final String name) {
        return (Map<ItemStack, Object>)((TraversableOnce)TuningLoader$.MODULE$.loader().resolveLootList((EntryLootList)this.cfg.getRaw(name, (Class)EntryLootList.class)).map((Function1)new BeeSpecies$$anonfun$prepareLootList.BeeSpecies$$anonfun$prepareLootList$1(this), List$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
    }
    
    public Map<ItemStack, Object> products() {
        return this.products;
    }
    
    public Map<ItemStack, Object> specialty() {
        return this.specialty;
    }
    
    public java.util.Map<ItemStack, Float> getProductChances() {
        return (java.util.Map)JavaConverters$.MODULE$.mapAsJavaMapConverter((scala.collection.Map)this.products().map((Function1)new BeeSpecies$$anonfun$getProductChances.BeeSpecies$$anonfun$getProductChances$1(this), Map$.MODULE$.canBuildFrom())).asJava();
    }
    
    public java.util.Map<ItemStack, Float> getSpecialtyChances() {
        return (java.util.Map)JavaConverters$.MODULE$.mapAsJavaMapConverter((scala.collection.Map)this.specialty().map((Function1)new BeeSpecies$$anonfun$getSpecialtyChances.BeeSpecies$$anonfun$getSpecialtyChances$1(this), Map$.MODULE$.canBuildFrom())).asJava();
    }
    
    public boolean isNocturnal() {
        return this.isNocturnal;
    }
    
    public IBeeRoot getRoot() {
        return this.getRoot;
    }
    
    public int getComplexity() {
        return this.bitmap$0 ? this.getComplexity : this.getComplexity$lzycompute();
    }
    
    public int net$bdew$gendustry$custom$BeeSpecies$$getMutationPathLength(final IAlleleSpecies species, final Set<IAlleleSpecies> excludeSpecies) {
        final IntRef highest = IntRef.create(0);
        excludeSpecies.$plus$eq((Object)species);
        JavaConversions$.MODULE$.collectionAsScalaIterable(this.getRoot().getPaths((IAllele)species, this.getRoot().getSpeciesChromosomeType())).foreach((Function1)new BeeSpecies$$anonfun$net$bdew$gendustry$custom$BeeSpecies$$getMutationPathLength.BeeSpecies$$anonfun$net$bdew$gendustry$custom$BeeSpecies$$getMutationPathLength$1(this, (Set)excludeSpecies, highest));
        return 1 + ((highest.elem > 0) ? highest.elem : 0);
    }
    
    public float getResearchSuitability(final ItemStack itemStack) {
        final Object o = new Object();
        try {
            if (itemStack.func_190926_b()) {
                return 0.0f;
            }
            if (this.products().keys().exists((Function1)new BeeSpecies$$anonfun$getResearchSuitability.BeeSpecies$$anonfun$getResearchSuitability$1(this, itemStack))) {
                return 1.0f;
            }
            if (this.specialty().keys().exists((Function1)new BeeSpecies$$anonfun$getResearchSuitability.BeeSpecies$$anonfun$getResearchSuitability$2(this, itemStack))) {
                return 1.0f;
            }
            if (JavaConversions$.MODULE$.asScalaBuffer((List)OreDictionary.getOres("beeComb")).exists((Function1)new BeeSpecies$$anonfun$getResearchSuitability.BeeSpecies$$anonfun$getResearchSuitability$3(this, itemStack))) {
                return 0.4f;
            }
            if (JavaConversions$.MODULE$.asScalaBuffer((List)OreDictionary.getOres("dropHoney")).exists((Function1)new BeeSpecies$$anonfun$getResearchSuitability.BeeSpecies$$anonfun$getResearchSuitability$4(this, itemStack))) {
                return 0.5f;
            }
            final Item func_77973_b = itemStack.func_77973_b();
            final Item honeydew = ForestryItems$.MODULE$.honeydew();
            Label_0176: {
                if (func_77973_b == null) {
                    if (honeydew != null) {
                        break Label_0176;
                    }
                }
                else if (!func_77973_b.equals(honeydew)) {
                    break Label_0176;
                }
                return 0.7f;
            }
            JavaConversions$.MODULE$.mapAsScalaMap(this.getRoot().getResearchCatalysts()).find((Function1)new BeeSpecies$$anonfun$getResearchSuitability.BeeSpecies$$anonfun$getResearchSuitability$5(this, itemStack)).foreach((Function1)new BeeSpecies$$anonfun$getResearchSuitability.BeeSpecies$$anonfun$getResearchSuitability$6(this, o));
            return 0.0f;
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() == o) {
                return nonLocalReturnControl.value$mcF$sp();
            }
            throw nonLocalReturnControl;
        }
    }
    
    public NonNullList<ItemStack> getResearchBounty(final World world, final GameProfile researcher, final IIndividual individual, final int bountyLevel) {
        scala.collection.immutable.List res = List$.MODULE$.empty();
        if (world.field_73012_v.nextFloat() < 10.0f / bountyLevel) {
            final scala.collection.immutable.List combinations = JavaConversions$.MODULE$.asScalaBuffer(this.getRoot().getCombinations((IAllele)this)).toList();
            if (combinations.nonEmpty()) {
                res = (scala.collection.immutable.List)res.$colon$plus((Object)AlleleManager.alleleRegistry.getMutationNoteStack(researcher, (IMutation)combinations.apply(world.field_73012_v.nextInt(combinations.size()))), List$.MODULE$.canBuildFrom());
            }
        }
        if (bountyLevel > 10) {
            res = (scala.collection.immutable.List)res.$plus$plus((GenTraversableOnce)this.specialty().keys().map((Function1)new BeeSpecies$$anonfun$getResearchBounty.BeeSpecies$$anonfun$getResearchBounty$1(this, world, bountyLevel), Iterable$.MODULE$.canBuildFrom()), List$.MODULE$.canBuildFrom());
        }
        res = (scala.collection.immutable.List)res.$plus$plus((GenTraversableOnce)this.products().keys().map((Function1)new BeeSpecies$$anonfun$getResearchBounty.BeeSpecies$$anonfun$getResearchBounty$2(this, world, bountyLevel), Iterable$.MODULE$.canBuildFrom()), List$.MODULE$.canBuildFrom());
        return (NonNullList<ItemStack>)NonNullHelper$.MODULE$.toNonNullList((TraversableOnce)res);
    }
    
    public IAllele[] getTemplate() {
        final ConfigSection traits = this.cfg.getSection("Traits");
        final IAllele[] tpl = ((IAllele[])(traits.hasValue("Base") ? Option$.MODULE$.apply((Object)this.getRoot().getTemplate(traits.getString("Base"))).getOrElse((Function0)new BeeSpecies$$anonfun.BeeSpecies$$anonfun$3(this, traits)) : this.getRoot().getDefaultTemplate())).clone();
        tpl[0] = (IAllele)this;
        traits.filterType((Class)EntryStr.class).withFilter((Function1)new BeeSpecies$$anonfun$getTemplate.BeeSpecies$$anonfun$getTemplate$1(this)).withFilter((Function1)new BeeSpecies$$anonfun$getTemplate.BeeSpecies$$anonfun$getTemplate$2(this)).foreach((Function1)new BeeSpecies$$anonfun$getTemplate.BeeSpecies$$anonfun$getTemplate$3(this, tpl));
        return tpl;
    }
    
    @SideOnly(Side.CLIENT)
    public ModelResourceLocation getModel(final EnumBeeType kind) {
        return BeeModelProvider$.MODULE$.getModel(kind);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final Item item, final IModelManager manager) {
    }
    
    public int primaryColour() {
        return this.primaryColour;
    }
    
    public int secondaryColour() {
        return this.secondaryColour;
    }
    
    public int getSpriteColour(final int renderPass) {
        return switch (renderPass) {
            default -> 16777215;
            case 1 -> this.secondaryColour();
            case 0 -> this.primaryColour();
        };
    }
    
    public BeeSpecies(final ConfigSection cfg, final String ident) {
        this.cfg = cfg;
        this.ident = ident;
        this.getName = Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"gendustry.bees.species.").append((Object)ident).toString());
        this.getAlleleName = this.getName();
        this.isDominant = cfg.getBoolean("Dominant");
        this.getUID = new StringBuilder().append((Object)"gendustry.bee.").append((Object)ident).toString();
        this.isSecret = cfg.getBoolean("Secret");
        this.isCounted = !this.isSecret();
        this.hasEffect = cfg.getBoolean("Glowing");
        this.getHumidity = EnumHumidity.valueOf(cfg.getString("Humidity").toUpperCase(Locale.US));
        this.getTemperature = EnumTemperature.valueOf(cfg.getString("Temperature").toUpperCase(Locale.US));
        this.getBranch = AlleleManager.alleleRegistry.getClassification(new StringBuilder().append((Object)"genus.").append((Object)cfg.getString("Branch")).toString());
        this.getAuthority = cfg.getString("Authority");
        this.getBinomial = cfg.getString("Binominal");
        this.getDescription = (Misc$.MODULE$.hasLocal(new StringBuilder().append((Object)"gendustry.bees.species.").append((Object)ident).append((Object)".description").toString()) ? Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"gendustry.bees.species.").append((Object)ident).append((Object)".description").toString()) : "");
        Gendustry$.MODULE$.logDebug("Resolving products list for bee '%s'...", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { ident }));
        this.products = this.prepareLootList("Products");
        this.products().foreach((Function1)new BeeSpecies$$anonfun.BeeSpecies$$anonfun$1(this));
        Gendustry$.MODULE$.logDebug("Resolving specialty list for bee '%s'...", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { ident }));
        this.specialty = this.prepareLootList("Specialty");
        this.specialty().foreach((Function1)new BeeSpecies$$anonfun.BeeSpecies$$anonfun$2(this));
        this.isNocturnal = cfg.getBoolean("Nocturnal");
        this.getRoot = (IBeeRoot)AlleleManager.alleleRegistry.getSpeciesRoot("rootBees");
        this.primaryColour = cfg.getColor("PrimaryColor").asRGB();
        this.secondaryColour = cfg.getColor("SecondaryColor").asRGB();
    }
}
