// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.forestry;

import java.util.Random;
import scala.collection.Seq;
import forestry.api.apiculture.IBeeHousing;
import net.minecraft.world.World;
import com.mojang.authlib.GameProfile;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IChromosomeType;
import scala.collection.immutable.Map;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.arboriculture.ITree;
import scala.Option;
import net.minecraft.block.state.IBlockState;
import scala.collection.immutable.List;
import forestry.api.genetics.IMutation;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\t%q!B\u0001\u0003\u0011\u0003Y\u0011AD$f]\u0016$\u0018nY:IK2\u0004XM\u001d\u0006\u0003\u0007\u0011\t\u0001BZ8sKN$(/\u001f\u0006\u0003\u000b\u0019\t\u0011bZ3oIV\u001cHO]=\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u00195i\u0011A\u0001\u0004\u0006\u001d\tA\ta\u0004\u0002\u000f\u000f\u0016tW\r^5dg\"+G\u000e]3s'\ti\u0001\u0003\u0005\u0002\u0012)5\t!CC\u0001\u0014\u0003\u0015\u00198-\u00197b\u0013\t)\"C\u0001\u0004B]f\u0014VM\u001a\u0005\u0006/5!\t\u0001G\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003-AqAG\u0007C\u0002\u0013\u00051$\u0001\u0004sC:$w.\\\u000b\u00029A\u0011QDI\u0007\u0002=)\u0011q\u0004I\u0001\u0005kRLGNC\u0001\"\u0003\u0011Q\u0017M^1\n\u0005\rr\"A\u0002*b]\u0012|W\u000e\u0003\u0004&\u001b\u0001\u0006I\u0001H\u0001\be\u0006tGm\\7!\u0011\u00159S\u0002\"\u0001)\u0003M\u0019\u0007.Z2l\u0013:$\u0017N^5ek\u0006dG+\u001f9f)\u0011ICfN!\u0011\u0005EQ\u0013BA\u0016\u0013\u0005\u001d\u0011un\u001c7fC:DQ!\f\u0014A\u00029\nAA]8piB\u0011q&N\u0007\u0002a)\u0011\u0011GM\u0001\tO\u0016tW\r^5dg*\u00111\u0007N\u0001\u0004CBL'\"A\u0002\n\u0005Y\u0002$\u0001D%Ta\u0016\u001c\u0017.Z:S_>$\b\"\u0002\u001d'\u0001\u0004I\u0014!B:uC\u000e\\\u0007C\u0001\u001e@\u001b\u0005Y$B\u0001\u001f>\u0003\u0011IG/Z7\u000b\u0005yB\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u00015HA\u0005Ji\u0016l7\u000b^1dW\")!I\na\u0001\u0007\u0006!1\u000f\\8u!\t\tB)\u0003\u0002F%\t\u0019\u0011J\u001c;\t\u000b\u001dkA\u0011\u0001%\u0002%%\u001ch+\u00197jI&#X-\u001c$peNcw\u000e\u001e\u000b\u0004S%S\u0005\"\u0002\u001dG\u0001\u0004I\u0004\"\u0002\"G\u0001\u0004\u0019\u0005\"\u0002'\u000e\t\u0003i\u0015!D2iK\u000e\\W*\u001e;bi&|g\u000e\u0006\u0003*\u001dNC\u0006\"B(L\u0001\u0004\u0001\u0016!A7\u0011\u0005=\n\u0016B\u0001*1\u0005%IU*\u001e;bi&|g\u000eC\u0003U\u0017\u0002\u0007Q+\u0001\u0002tcA\u0011qFV\u0005\u0003/B\u0012a\"S!mY\u0016dWm\u00159fG&,7\u000fC\u0003Z\u0017\u0002\u0007Q+\u0001\u0002te!)1,\u0004C\u00019\u0006\tr-\u001a;WC2LG-T;uCRLwN\\:\u0015\tuK7.\u001c\t\u0004=\u001a\u0004fBA0e\u001d\t\u00017-D\u0001b\u0015\t\u0011'\"\u0001\u0004=e>|GOP\u0005\u0002'%\u0011QME\u0001\ba\u0006\u001c7.Y4f\u0013\t9\u0007NA\u0002TKFT!!\u001a\n\t\u000b)T\u0006\u0019A\u001d\u0002\u0013\u0019\u0014x.\\*uC\u000e\\\u0007\"\u00027[\u0001\u0004I\u0014a\u0002;p'R\f7m\u001b\u0005\u0006]j\u0003\ra\\\u0001\u000bE\u0016,\u0007j\\;tS:<\u0007C\u00019t\u001b\u0005\t(B\u0001:3\u0003)\t\u0007/[2vYR,(/Z\u0005\u0003iF\u00141\"\u0013\"fK\"{Wo]5oO\")a/\u0004C\u0001o\u00069\u0012n\u001d)pi\u0016tG/[1m\u001bV$\u0018\r^5p]B\u000b\u0017N\u001d\u000b\u0005SaL(\u0010C\u0003kk\u0002\u0007\u0011\bC\u0003mk\u0002\u0007\u0011\bC\u0003ok\u0002\u0007q\u000eC\u0003}\u001b\u0011\u0005Q0A\thKRlU\u000f^1uS>t'+Z:vYR$R!\u000f@\u0000\u0003\u0003AQA[>A\u0002eBQ\u0001\\>A\u0002eBQA\\>A\u0002=Dq!!\u0002\u000e\t\u0003\t9!\u0001\fhKR4\u0015N\\1m\u001bV$\u0018\r^5p]J+7/\u001e7u)\u001dI\u0014\u0011BA\u0007\u0003\u001fAq!a\u0003\u0002\u0004\u0001\u0007\u0001+\u0001\u0005tK2,7\r^3e\u0011\u0019Q\u00171\u0001a\u0001s!9\u0011\u0011CA\u0002\u0001\u0004I\u0013AC1qa2LH)Z2bs\"9\u0011QC\u0007\u0005\u0002\u0005]\u0011\u0001G1qa2LX*\u001e;bi&|g\u000eR3dCf\u001c\u0005.\u00198dKR)\u0011(!\u0007\u0002\u001e!9\u00111DA\n\u0001\u0004I\u0014A\u0002:fgVdG\u000fC\u0004\u0002 \u0005M\u0001\u0019A\u001d\u0002\u0011=\u0014\u0018nZ5oC2Dq!a\t\u000e\t\u0003\t)#\u0001\u000bbI\u0012lU\u000f^1uS>tGk\u001c+sC\u000e\\WM\u001d\u000b\r\u0003O\ti#!\r\u00026\u0005e\u0012\u0011\u000b\t\u0004#\u0005%\u0012bAA\u0016%\t!QK\\5u\u0011\u001d\ty#!\tA\u0002e\n1!\u001b82\u0011\u001d\t\u0019$!\tA\u0002e\n1!\u001b83\u0011\u001d\t9$!\tA\u0002e\n1a\\;u\u0011!\tY$!\tA\u0002\u0005u\u0012A\u00029mCf,'\u000f\u0005\u0003\u0002@\u00055SBAA!\u0015\u0011\t\u0019%!\u0012\u0002\u000f\u0005,H\u000f\u001b7jE*!\u0011qIA%\u0003\u0019iwN[1oO*\u0011\u00111J\u0001\u0004G>l\u0017\u0002BA(\u0003\u0003\u00121bR1nKB\u0013xNZ5mK\"A\u00111KA\u0011\u0001\u0004\t)&A\u0003x_JdG\r\u0005\u0003\u0002X\u0005mSBAA-\u0015\r\t\u0019&P\u0005\u0005\u0003;\nIFA\u0003X_JdG\rC\u0004\u0002b5!\t!a\u0019\u0002-%tG-\u001b<jIV\fGN\u0012:p[R+W\u000e\u001d7bi\u0016$R!OA3\u0003SBq!a\u001a\u0002`\u0001\u0007\u0011(A\u0002ua2D\u0011\"a\u001b\u0002`A\u0005\t\u0019A\u0015\u0002\u0011A\u0014\u0018n\u001d;j]\u0016Dq!a\u001c\u000e\t\u0003\t\t(\u0001\fuK6\u0004H.\u0019;f\rJ|Wn\u00159fG&,7/V%E)\rI\u00141\u000f\u0005\t\u0003k\ni\u00071\u0001\u0002x\u0005\u0019Q/\u001b3\u0011\t\u0005e\u0014q\u0010\b\u0004#\u0005m\u0014bAA?%\u00051\u0001K]3eK\u001aLA!!!\u0002\u0004\n11\u000b\u001e:j]\u001eT1!! \u0013\u0011\u001d\t9)\u0004C\u0001\u0003\u0013\u000b\u0011cZ3u\u00072,\u0017M\\&bef|G/\u001f9f)\u0011\tY)!)\u0011\u000f\u00055\u0015qS\"\u0002\u001c6\u0011\u0011q\u0012\u0006\u0005\u0003#\u000b\u0019*A\u0005j[6,H/\u00192mK*\u0019\u0011Q\u0013\n\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u0002\u001a\u0006=%aA'baB\u0019q&!(\n\u0007\u0005}\u0005GA\bJ\u0007\"\u0014x.\\8t_6,G+\u001f9f\u0011\u0019i\u0013Q\u0011a\u0001]!9\u0011QU\u0007\u0005\u0002\u0005\u001d\u0016AE4fi6+H/\u0019;j_:\u001c\u0006/Z2jKN$2!VAU\u0011\u0019y\u00151\u0015a\u0001!\"9\u0011QV\u0007\u0005\u0002\u0005=\u0016\u0001F4fiZ\u000bg.\u001b7mC2+\u0017M\u001a)pY2,g\u000e\u0006\u0003\u00022\u0006\r\u0007#B\t\u00024\u0006]\u0016bAA[%\t1q\n\u001d;j_:\u0004B!!/\u0002@6\u0011\u00111\u0018\u0006\u0004\u0003{\u0013\u0014!D1sE>\u0014\u0018nY;miV\u0014X-\u0003\u0003\u0002B\u0006m&!B%Ue\u0016,\u0007\u0002CAc\u0003W\u0003\r!a2\u0002\u000bM$\u0018\r^3\u0011\t\u0005%\u0017\u0011[\u0007\u0003\u0003\u0017TA!!2\u0002N*\u0019\u0011qZ\u001f\u0002\u000b\tdwnY6\n\t\u0005M\u00171\u001a\u0002\f\u0013\ncwnY6Ti\u0006$X\rC\u0004\u0002X6!\t!!7\u0002-M\fg-Z'vi\u0006$\u0018n\u001c8D_:$\u0017\u000e^5p]N$B!a7\u0002nB1\u0011Q\\Ap\u0003Gt!!\u00053\n\u0007\u0005\u0005\bN\u0001\u0003MSN$\b\u0003BAs\u0003Wl!!a:\u000b\u0007\u0005%\b%\u0001\u0003mC:<\u0017\u0002BAA\u0003ODaaTAk\u0001\u0004\u0001\u0006\"CAy\u001bE\u0005I\u0011AAz\u0003\u0001Jg\u000eZ5wS\u0012,\u0018\r\u001c$s_6$V-\u001c9mCR,G\u0005Z3gCVdG\u000f\n\u001a\u0016\u0005\u0005U(fA\u0015\u0002x.\u0012\u0011\u0011 \t\u0005\u0003w\u0014)!\u0004\u0002\u0002~*!\u0011q B\u0001\u0003%)hn\u00195fG.,GMC\u0002\u0003\u0004I\t!\"\u00198o_R\fG/[8o\u0013\u0011\u00119!!@\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\r")
public final class GeneticsHelper
{
    public static boolean individualFromTemplate$default$2() {
        return GeneticsHelper$.MODULE$.individualFromTemplate$default$2();
    }
    
    public static List<String> safeMutationConditions(final IMutation m) {
        return GeneticsHelper$.MODULE$.safeMutationConditions(m);
    }
    
    public static Option<ITree> getVanillaLeafPollen(final IBlockState state) {
        return GeneticsHelper$.MODULE$.getVanillaLeafPollen(state);
    }
    
    public static IAlleleSpecies getMutationSpecies(final IMutation m) {
        return GeneticsHelper$.MODULE$.getMutationSpecies(m);
    }
    
    public static Map<Object, IChromosomeType> getCleanKaryotype(final ISpeciesRoot root) {
        return GeneticsHelper$.MODULE$.getCleanKaryotype(root);
    }
    
    public static ItemStack templateFromSpeciesUID(final String uid) {
        return GeneticsHelper$.MODULE$.templateFromSpeciesUID(uid);
    }
    
    public static ItemStack individualFromTemplate(final ItemStack tpl, final boolean pristine) {
        return GeneticsHelper$.MODULE$.individualFromTemplate(tpl, pristine);
    }
    
    public static void addMutationToTracker(final ItemStack in1, final ItemStack in2, final ItemStack out, final GameProfile player, final World world) {
        GeneticsHelper$.MODULE$.addMutationToTracker(in1, in2, out, player, world);
    }
    
    public static ItemStack applyMutationDecayChance(final ItemStack result, final ItemStack original) {
        return GeneticsHelper$.MODULE$.applyMutationDecayChance(result, original);
    }
    
    public static ItemStack getFinalMutationResult(final IMutation selected, final ItemStack fromStack, final boolean applyDecay) {
        return GeneticsHelper$.MODULE$.getFinalMutationResult(selected, fromStack, applyDecay);
    }
    
    public static ItemStack getMutationResult(final ItemStack fromStack, final ItemStack toStack, final IBeeHousing beeHousing) {
        return GeneticsHelper$.MODULE$.getMutationResult(fromStack, toStack, beeHousing);
    }
    
    public static boolean isPotentialMutationPair(final ItemStack fromStack, final ItemStack toStack, final IBeeHousing beeHousing) {
        return GeneticsHelper$.MODULE$.isPotentialMutationPair(fromStack, toStack, beeHousing);
    }
    
    public static Seq<IMutation> getValidMutations(final ItemStack fromStack, final ItemStack toStack, final IBeeHousing beeHousing) {
        return GeneticsHelper$.MODULE$.getValidMutations(fromStack, toStack, beeHousing);
    }
    
    public static boolean checkMutation(final IMutation m, final IAlleleSpecies s1, final IAlleleSpecies s2) {
        return GeneticsHelper$.MODULE$.checkMutation(m, s1, s2);
    }
    
    public static boolean isValidItemForSlot(final ItemStack stack, final int slot) {
        return GeneticsHelper$.MODULE$.isValidItemForSlot(stack, slot);
    }
    
    public static boolean checkIndividualType(final ISpeciesRoot root, final ItemStack stack, final int slot) {
        return GeneticsHelper$.MODULE$.checkIndividualType(root, stack, slot);
    }
    
    public static Random random() {
        return GeneticsHelper$.MODULE$.random();
    }
}
