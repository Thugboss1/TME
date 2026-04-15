// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import forestry.api.genetics.IMutation;
import forestry.api.genetics.IAlleleSpecies;
import scala.collection.mutable.Map;
import net.bdew.gendustry.forestry.GeneSampleInfo;
import scala.collection.immutable.SortedSet;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015s!B\u0001\u0003\u0011\u0003Y\u0011!D$f]\u0016$\u0018nY:DC\u000eDWM\u0003\u0002\u0004\t\u0005!Q.[:d\u0015\t)a!A\u0005hK:$Wo\u001d;ss*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001!\taQ\"D\u0001\u0003\r\u0015q!\u0001#\u0001\u0010\u000559UM\\3uS\u000e\u001c8)Y2iKN\u0011Q\u0002\u0005\t\u0003#Qi\u0011A\u0005\u0006\u0002'\u0005)1oY1mC&\u0011QC\u0005\u0002\u0007\u0003:L(+\u001a4\t\u000b]iA\u0011\u0001\r\u0002\rqJg.\u001b;?)\u0005Yq!\u0002\u000e\u000e\u0011\u0007Y\u0012\u0001E'vi\u0006$\u0018n\u001c8Pe\u0012,'/\u001b8h!\taR$D\u0001\u000e\r\u0015qR\u0002#\u0001 \u0005AiU\u000f^1uS>twJ\u001d3fe&twmE\u0002\u001eA!\u0002\"!\t\u0014\u000e\u0003\tR!a\t\u0013\u0002\t1\fgn\u001a\u0006\u0002K\u0005!!.\u0019<b\u0013\t9#E\u0001\u0004PE*,7\r\u001e\t\u0004SE\"dB\u0001\u00160\u001d\tYc&D\u0001-\u0015\ti#\"\u0001\u0004=e>|GOP\u0005\u0002'%\u0011\u0001GE\u0001\ba\u0006\u001c7.Y4f\u0013\t\u00114G\u0001\u0005Pe\u0012,'/\u001b8h\u0015\t\u0001$\u0003\u0005\u00026y5\taG\u0003\u00028q\u0005Aq-\u001a8fi&\u001c7O\u0003\u0002:u\u0005\u0019\u0011\r]5\u000b\u0003m\n\u0001BZ8sKN$(/_\u0005\u0003{Y\u0012\u0011\"S'vi\u0006$\u0018n\u001c8\t\u000b]iB\u0011A \u0015\u0003mAQ!Q\u000f\u0005\u0002\t\u000bqaY8na\u0006\u0014X\rF\u0002D\r\"\u0003\"!\u0005#\n\u0005\u0015\u0013\"aA%oi\")q\t\u0011a\u0001i\u0005\t\u0001\u0010C\u0003J\u0001\u0002\u0007A'A\u0001z\u0011\u001dYU$!A\u0005\n1\u000b1B]3bIJ+7o\u001c7wKR\t\u0001eB\u0003O\u001b!\rq*A\bTa\u0016\u001c\u0017.Z:Pe\u0012,'/\u001b8h!\ta\u0002KB\u0003R\u001b!\u0005!KA\bTa\u0016\u001c\u0017.Z:Pe\u0012,'/\u001b8h'\r\u0001\u0006e\u0015\t\u0004SE\"\u0006CA\u001bV\u0013\t1fG\u0001\bJ\u00032dW\r\\3Ta\u0016\u001c\u0017.Z:\t\u000b]\u0001F\u0011\u0001-\u0015\u0003=CQ!\u0011)\u0005\u0002i#2aQ.]\u0011\u00159\u0015\f1\u0001U\u0011\u0015I\u0015\f1\u0001U\u0011\u001dY\u0005+!A\u0005\n1;QaX\u0007\t\u0004\u0001\fabU1na2,wJ\u001d3fe&tw\r\u0005\u0002\u001dC\u001a)!-\u0004E\u0001G\nq1+Y7qY\u0016|%\u000fZ3sS:<7cA1!IB\u0019\u0011&M3\u0011\u0005\u0019DW\"A4\u000b\u0005m\"\u0011BA5h\u000599UM\\3TC6\u0004H.Z%oM>DQaF1\u0005\u0002-$\u0012\u0001\u0019\u0005\u0006\u0003\u0006$\t!\u001c\u000b\u0004\u0007:|\u0007\"B$m\u0001\u0004)\u0007\"B%m\u0001\u0004)\u0007bB&b\u0003\u0003%I\u0001\u0014\u0005\be6\u0011\r\u0011\"\u0001t\u0003Y\u0019\b/Z2jKN\u0014Vm];mi6+H/\u0019;j_:\u001cX#\u0001;\u0011\tUTH\u000b`\u0007\u0002m*\u0011q\u000f_\u0001\b[V$\u0018M\u00197f\u0015\tI(#\u0001\u0006d_2dWm\u0019;j_:L!a\u001f<\u0003\u00075\u000b\u0007\u000fE\u0002~}Rj\u0011\u0001_\u0005\u0003\u007fb\u0014\u0011bU8si\u0016$7+\u001a;\t\u000f\u0005\rQ\u0002)A\u0005i\u000692\u000f]3dS\u0016\u001c(+Z:vYRlU\u000f^1uS>t7\u000f\t\u0005\t\u0003\u000fi!\u0019!C\u0001g\u0006!2\u000f]3dS\u0016\u001cXk]3e\u001bV$\u0018\r^5p]NDq!a\u0003\u000eA\u0003%A/A\u000bta\u0016\u001c\u0017.Z:Vg\u0016$W*\u001e;bi&|gn\u001d\u0011\t\u0013\u0005=QB1A\u0005\u0002\u0005E\u0011AE:qK\u000eLWm]\"ie>lwn]8nKN,\"!a\u0005\u0011\u000bUTX-!\u0006\u0011\u0007utH\u000b\u0003\u0005\u0002\u001a5\u0001\u000b\u0011BA\n\u0003M\u0019\b/Z2jKN\u001c\u0005N]8n_N|W.Z:!\u0011%\ti\"\u0004a\u0001\n\u0003\ty\"A\u0006hK:,7+Y7qY\u0016\u001cXCAA\u0011!\u0015\t\u0019#!\u000bf\u001b\t\t)CC\u0002\u0002(a\f\u0011\"[7nkR\f'\r\\3\n\u0007}\f)\u0003C\u0005\u0002.5\u0001\r\u0011\"\u0001\u00020\u0005yq-\u001a8f'\u0006l\u0007\u000f\\3t?\u0012*\u0017\u000f\u0006\u0003\u00022\u0005]\u0002cA\t\u00024%\u0019\u0011Q\u0007\n\u0003\tUs\u0017\u000e\u001e\u0005\u000b\u0003s\tY#!AA\u0002\u0005\u0005\u0012a\u0001=%c!A\u0011QH\u0007!B\u0013\t\t#\u0001\u0007hK:,7+Y7qY\u0016\u001c\b\u0005C\u0004\u0002B5!\t!a\u0011\u0002\t1|\u0017\r\u001a\u000b\u0003\u0003c\u0001")
public final class GeneticsCache
{
    public static void load() {
        GeneticsCache$.MODULE$.load();
    }
    
    public static void geneSamples_$eq(final SortedSet<GeneSampleInfo> x$1) {
        GeneticsCache$.MODULE$.geneSamples_$eq(x$1);
    }
    
    public static SortedSet<GeneSampleInfo> geneSamples() {
        return GeneticsCache$.MODULE$.geneSamples();
    }
    
    public static Map<GeneSampleInfo, scala.collection.SortedSet<IAlleleSpecies>> speciesChromosomes() {
        return GeneticsCache$.MODULE$.speciesChromosomes();
    }
    
    public static Map<IAlleleSpecies, scala.collection.SortedSet<IMutation>> speciesUsedMutations() {
        return GeneticsCache$.MODULE$.speciesUsedMutations();
    }
    
    public static Map<IAlleleSpecies, scala.collection.SortedSet<IMutation>> speciesResultMutations() {
        return GeneticsCache$.MODULE$.speciesResultMutations();
    }
}
