// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.misc;

import scala.Enumeration;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.ISpeciesRoot;
import scala.collection.immutable.List;
import net.minecraft.item.ItemStack;
import scala.collection.immutable.Map;
import scala.Tuple2;
import forestry.api.genetics.IAlleleSpecies;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00055s!B\u0001\u0003\u0011\u0003Y\u0011AD$f]\u0016$\u0018nY:IK2\u0004XM\u001d\u0006\u0003\u0007\u0011\tA!\\5tG*\u0011QAB\u0001\bU\u0016L'-Z3t\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0011\u00051iQ\"\u0001\u0002\u0007\u000b9\u0011\u0001\u0012A\b\u0003\u001d\u001d+g.\u001a;jGNDU\r\u001c9feN\u0011Q\u0002\u0005\t\u0003#Qi\u0011A\u0005\u0006\u0002'\u0005)1oY1mC&\u0011QC\u0005\u0002\u0007\u0003:L(+\u001a4\t\u000b]iA\u0011\u0001\r\u0002\rqJg.\u001b;?)\u0005Yq!\u0002\u000e\u000e\u0011\u0003Y\u0012\u0001\u0003)pg&$\u0018n\u001c8\u0011\u0005qiR\"A\u0007\u0007\u000byi\u0001\u0012A\u0010\u0003\u0011A{7/\u001b;j_:\u001c\"!\b\u0011\u0011\u0005E\t\u0013B\u0001\u0012\u0013\u0005-)e.^7fe\u0006$\u0018n\u001c8\t\u000b]iB\u0011\u0001\u0013\u0015\u0003mAqAJ\u000fC\u0002\u0013\u0005q%\u0001\u0002QcU\t\u0001\u0006\u0005\u0002*U5\tQ$\u0003\u0002,C\t)a+\u00197vK\"1Q&\bQ\u0001\n!\n1\u0001U\u0019!\u0011\u001dySD1A\u0005\u0002\u001d\n!\u0001\u0015\u001a\t\rEj\u0002\u0015!\u0003)\u0003\r\u0001&\u0007\t\u0005\bgu\u0011\r\u0011\"\u0001(\u0003\r\u0011Vi\u0015\u0005\u0007ku\u0001\u000b\u0011\u0002\u0015\u0002\tI+5\u000b\t\u0005\u0006o5!\t\u0001O\u0001\u001aO\u0016$8\u000b]3dS\u0016\u001cH+\u001f9f\r>\u0014\bk\\:ji&|g\u000eF\u0002:\u0007\"\u0003\"AO!\u000e\u0003mR!\u0001P\u001f\u0002\u0011\u001d,g.\u001a;jGNT!AP \u0002\u0007\u0005\u0004\u0018NC\u0001A\u0003!1wN]3tiJL\u0018B\u0001\"<\u00051I5\u000b]3dS\u0016\u001cH+\u001f9f\u0011\u0015!e\u00071\u0001F\u0003\u0011\u0011xn\u001c;\u0011\u0005i2\u0015BA$<\u00051I5\u000b]3dS\u0016\u001c(k\\8u\u0011\u0015Ie\u00071\u0001K\u0003!\u0001xn]5uS>t\u0007CA&+\u001d\ta\u0012\u0004C\u0003N\u001b\u0011\u0005a*A\nhKRLE/Z7Ge>lG+Z7qY\u0006$X\r\u0006\u0003P/b\u0003\u0007C\u0001)V\u001b\u0005\t&B\u0001*T\u0003\u0011IG/Z7\u000b\u0005QC\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t1\u0016KA\u0005Ji\u0016l7\u000b^1dW\")A\t\u0014a\u0001\u000b\")\u0011\f\u0014a\u00015\u0006\u0019A\u000f\u001d7\u0011\u0007EYV,\u0003\u0002]%\t)\u0011I\u001d:bsB\u0011!HX\u0005\u0003?n\u0012q!S!mY\u0016dW\rC\u0003J\u0019\u0002\u0007!\nC\u0003c\u001b\u0011\u00051-\u0001\nhKRLE/Z7Ge>l7\u000b]3dS\u0016\u001cHcA(eS\")Q-\u0019a\u0001M\u000691\u000f]3dS\u0016\u001c\bC\u0001\u001eh\u0013\tA7H\u0001\bJ\u00032dW\r\\3Ta\u0016\u001c\u0017.Z:\t\u000b%\u000b\u0007\u0019\u0001&\t\u000b-lA\u0011\u00017\u0002%\u001d,G/\u00117m'B,7-[3t)f\u0004Xm\u001d\u000b\u0003[f\u00042A\u001c<:\u001d\tyGO\u0004\u0002qg6\t\u0011O\u0003\u0002s\u0015\u00051AH]8pizJ\u0011aE\u0005\u0003kJ\tq\u0001]1dW\u0006<W-\u0003\u0002xq\n!A*[:u\u0015\t)(\u0003C\u0003EU\u0002\u0007Q\tC\u0003|\u001b\u0011\u0005A0A\fhKR\fE\u000e\\%uK6\u001chI]8n)\u0016l\u0007\u000f\\1uKR\u0019QP`@\u0011\u000794x\nC\u0003Eu\u0002\u0007Q\tC\u0003Zu\u0002\u0007!\fC\u0004\u0002\u00045!\t!!\u0002\u0002-\u001d,G/\u00117m\u0013R,Wn\u001d$s_6\u001c\u0006/Z2jKN$2!`A\u0004\u0011\u0019)\u0017\u0011\u0001a\u0001M\"9\u00111B\u0007\u0005\u0002\u00055\u0011A\u00024jq6\u000b\u0007\u000f\u0006\u0003\u0002\u0010\u0005\r\u0002cBA\t\u0003/y\u0015Q\u0004\b\u0004#\u0005M\u0011bAA\u000b%\u00051\u0001K]3eK\u001aLA!!\u0007\u0002\u001c\t\u0019Q*\u00199\u000b\u0007\u0005U!\u0003E\u0002\u0012\u0003?I1!!\t\u0013\u0005\u00151En\\1u\u0011!\t)#!\u0003A\u0002\u0005\u001d\u0012!\u00016\u0011\u000f\u0005%\u00121G(\u000265\u0011\u00111\u0006\u0006\u0005\u0003[\ty#\u0001\u0003vi&d'BAA\u0019\u0003\u0011Q\u0017M^1\n\t\u0005e\u00111\u0006\t\u0005\u0003o\ti$\u0004\u0002\u0002:)!\u00111HA\u0018\u0003\u0011a\u0017M\\4\n\t\u0005\u0005\u0012\u0011\b\u0005\b\u0003\u0003jA\u0011AA\"\u0003Y9W\r\u001e)s_\u0012,8-Z!oIN\u0003XmY5bYRLH\u0003BA#\u0003\u0017\u0002r!EA$\u0003\u001f\ty!C\u0002\u0002JI\u0011a\u0001V;qY\u0016\u0014\u0004BB3\u0002@\u0001\u0007a\r")
public final class GeneticsHelper
{
    public static Tuple2<Map<ItemStack, Object>, Map<ItemStack, Object>> getProduceAndSpecialty(final IAlleleSpecies species) {
        return GeneticsHelper$.MODULE$.getProduceAndSpecialty(species);
    }
    
    public static Map<ItemStack, Object> fixMap(final java.util.Map<ItemStack, Float> j) {
        return GeneticsHelper$.MODULE$.fixMap(j);
    }
    
    public static List<ItemStack> getAllItemsFromSpecies(final IAlleleSpecies species) {
        return GeneticsHelper$.MODULE$.getAllItemsFromSpecies(species);
    }
    
    public static List<ItemStack> getAllItemsFromTemplate(final ISpeciesRoot root, final IAllele[] tpl) {
        return GeneticsHelper$.MODULE$.getAllItemsFromTemplate(root, tpl);
    }
    
    public static List<ISpeciesType> getAllSpeciesTypes(final ISpeciesRoot root) {
        return GeneticsHelper$.MODULE$.getAllSpeciesTypes(root);
    }
    
    public static ItemStack getItemFromSpecies(final IAlleleSpecies species, final Enumeration.Value position) {
        return GeneticsHelper$.MODULE$.getItemFromSpecies(species, position);
    }
    
    public static ItemStack getItemFromTemplate(final ISpeciesRoot root, final IAllele[] tpl, final Enumeration.Value position) {
        return GeneticsHelper$.MODULE$.getItemFromTemplate(root, tpl, position);
    }
    
    public static ISpeciesType getSpeciesTypeForPosition(final ISpeciesRoot root, final Enumeration.Value position) {
        return GeneticsHelper$.MODULE$.getSpeciesTypeForPosition(root, position);
    }
}
