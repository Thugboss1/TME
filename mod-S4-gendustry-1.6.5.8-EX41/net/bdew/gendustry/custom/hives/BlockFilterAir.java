// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005;Q!\u0001\u0002\t\u00025\taB\u00117pG.4\u0015\u000e\u001c;fe\u0006K'O\u0003\u0002\u0004\t\u0005)\u0001.\u001b<fg*\u0011QAB\u0001\u0007GV\u001cHo\\7\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0011\u00059yQ\"\u0001\u0002\u0007\u000bA\u0011\u0001\u0012A\t\u0003\u001d\tcwnY6GS2$XM]!jeN\u0019qB\u0005\r\u0011\u0005M1R\"\u0001\u000b\u000b\u0003U\tQa]2bY\u0006L!a\u0006\u000b\u0003\r\u0005s\u0017PU3g!\tq\u0011$\u0003\u0002\u001b\u0005\tY!\t\\8dW\u001aKG\u000e^3s\u0011\u0015ar\u0002\"\u0001\u001e\u0003\u0019a\u0014N\\5u}Q\tQ\u0002C\u0003 \u001f\u0011\u0005\u0003%A\u0004nCR\u001c\u0007.Z:\u0015\u0007\u0005\"S\u0006\u0005\u0002\u0014E%\u00111\u0005\u0006\u0002\b\u0005>|G.Z1o\u0011\u0015)c\u00041\u0001'\u0003\u00159xN\u001d7e!\t93&D\u0001)\u0015\t)\u0013F\u0003\u0002+\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003Y!\u0012QaV8sY\u0012DQA\f\u0010A\u0002=\n1\u0001]8t!\t\u0001T'D\u00012\u0015\t\u00114'\u0001\u0003nCRD'B\u0001\u001b*\u0003\u0011)H/\u001b7\n\u0005Y\n$\u0001\u0003\"m_\u000e\\\u0007k\\:\t\u000bazA\u0011I\u001d\u0002\u001d\u001d,G\u000fR3tGJL\u0007\u000f^5p]V\t!\b\u0005\u0002<}9\u00111\u0003P\u0005\u0003{Q\ta\u0001\u0015:fI\u00164\u0017BA A\u0005\u0019\u0019FO]5oO*\u0011Q\b\u0006")
public final class BlockFilterAir
{
    public static String getDescription() {
        return BlockFilterAir$.MODULE$.getDescription();
    }
    
    public static boolean matches(final World world, final BlockPos pos) {
        return BlockFilterAir$.MODULE$.matches(world, pos);
    }
}
