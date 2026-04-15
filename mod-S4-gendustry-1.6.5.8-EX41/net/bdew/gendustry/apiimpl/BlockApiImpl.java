// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.apiimpl;

import net.bdew.gendustry.api.blocks.IWorkerMachine;
import net.bdew.gendustry.api.blocks.IMutatron;
import net.bdew.gendustry.api.blocks.IAdvancedMutatron;
import net.bdew.gendustry.api.blocks.IIndustrialApiary;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005eq!B\u0001\u0003\u0011\u0003Y\u0011\u0001\u0004\"m_\u000e\\\u0017\t]5J[Bd'BA\u0002\u0005\u0003\u001d\t\u0007/[5na2T!!\u0002\u0004\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0001\"\u0001D\u0007\u000e\u0003\t1QA\u0004\u0002\t\u0002=\u0011AB\u00117pG.\f\u0005/[%na2\u001c2!\u0004\t\u0019!\t\tb#D\u0001\u0013\u0015\t\u0019B#\u0001\u0003mC:<'\"A\u000b\u0002\t)\fg/Y\u0005\u0003/I\u0011aa\u00142kK\u000e$\bCA\r\u001f\u001b\u0005Q\"BA\u000e\u001d\u0003\u0019\u0011Gn\\2lg*\u0011Q\u0004B\u0001\u0004CBL\u0017BA\u0010\u001b\u0005%I%\t\\8dW\u0006\u0003\u0016\nC\u0003\"\u001b\u0011\u0005!%\u0001\u0004=S:LGO\u0010\u000b\u0002\u0017!)A%\u0004C\u0005K\u0005\u0011r-\u001a;UsB,G\rV5mK\u0016sG/\u001b;z+\t1s\u0006\u0006\u0003(q\tc\u0005c\u0001\u0015,[5\t\u0011FC\u0001+\u0003\u0015\u00198-\u00197b\u0013\ta\u0013F\u0001\u0004PaRLwN\u001c\t\u0003]=b\u0001\u0001B\u00031G\t\u0007\u0011GA\u0001U#\t\u0011T\u0007\u0005\u0002)g%\u0011A'\u000b\u0002\b\u001d>$\b.\u001b8h!\tAc'\u0003\u00028S\t\u0019\u0011I\\=\t\u000be\u001a\u0003\u0019\u0001\u001e\u0002\u0003]\u0004\"a\u000f!\u000e\u0003qR!!\u0010 \u0002\u000b]|'\u000f\u001c3\u000b\u0005}B\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\tEHA\u0003X_JdG\rC\u0003DG\u0001\u0007A)A\u0002q_N\u0004\"!\u0012&\u000e\u0003\u0019S!a\u0012%\u0002\t5\fG\u000f\u001b\u0006\u0003\u0013z\nA!\u001e;jY&\u00111J\u0012\u0002\t\u00052|7m\u001b)pg\")Qj\ta\u0001\u001d\u0006\u00191\r\\:\u0011\u0007=\u0013VF\u0004\u0002)!&\u0011\u0011+K\u0001\u0007!J,G-\u001a4\n\u0005M#&!B\"mCN\u001c(BA)*\u0011\u00151V\u0002\"\u0011X\u0003=I7oV8sW\u0016\u0014X*Y2iS:,Gc\u0001-\\9B\u0011\u0001&W\u0005\u00035&\u0012qAQ8pY\u0016\fg\u000eC\u0003:+\u0002\u0007!\bC\u0003D+\u0002\u0007A\tC\u0003_\u001b\u0011\u0005s,\u0001\thKR<vN]6fe6\u000b7\r[5oKR\u0019\u0001m\u00193\u0011\u0005e\t\u0017B\u00012\u001b\u00059Iuk\u001c:lKJl\u0015m\u00195j]\u0016DQ!O/A\u0002iBQaQ/A\u0002\u0011CQAZ\u0007\u0005B\u001d\f!\"[:NkR\fGO]8o)\rA\u0006.\u001b\u0005\u0006s\u0015\u0004\rA\u000f\u0005\u0006\u0007\u0016\u0004\r\u0001\u0012\u0005\u0006W6!\t\u0005\\\u0001\fO\u0016$X*\u001e;biJ|g\u000eF\u0002naF\u0004\"!\u00078\n\u0005=T\"!C%NkR\fGO]8o\u0011\u0015I$\u000e1\u0001;\u0011\u0015\u0019%\u000e1\u0001E\u0011\u0015\u0019X\u0002\"\u0011u\u0003II7/\u00113wC:\u001cW\rZ'vi\u0006$(o\u001c8\u0015\u0007a+h\u000fC\u0003:e\u0002\u0007!\bC\u0003De\u0002\u0007A\tC\u0003y\u001b\u0011\u0005\u00130A\nhKR\fEM^1oG\u0016$W*\u001e;biJ|g\u000eF\u0002{{z\u0004\"!G>\n\u0005qT\"!E%BIZ\fgnY3e\u001bV$\u0018\r\u001e:p]\")\u0011h\u001ea\u0001u!)1i\u001ea\u0001\t\"9\u0011\u0011A\u0007\u0005B\u0005\r\u0011AE5t\u0013:$Wo\u001d;sS\u0006d\u0017\t]5bef$R\u0001WA\u0003\u0003\u000fAQ!O@A\u0002iBQaQ@A\u0002\u0011Cq!a\u0003\u000e\t\u0003\ni!A\nhKRLe\u000eZ;tiJL\u0017\r\\!qS\u0006\u0014\u0018\u0010\u0006\u0004\u0002\u0010\u0005U\u0011q\u0003\t\u00043\u0005E\u0011bAA\n5\t\t\u0012*\u00138ekN$(/[1m\u0003BL\u0017M]=\t\re\nI\u00011\u0001;\u0011\u0019\u0019\u0015\u0011\u0002a\u0001\t\u0002")
public final class BlockApiImpl
{
    public static IIndustrialApiary getIndustrialApiary(final World w, final BlockPos pos) {
        return BlockApiImpl$.MODULE$.getIndustrialApiary(w, pos);
    }
    
    public static boolean isIndustrialApiary(final World w, final BlockPos pos) {
        return BlockApiImpl$.MODULE$.isIndustrialApiary(w, pos);
    }
    
    public static IAdvancedMutatron getAdvancedMutatron(final World w, final BlockPos pos) {
        return BlockApiImpl$.MODULE$.getAdvancedMutatron(w, pos);
    }
    
    public static boolean isAdvancedMutatron(final World w, final BlockPos pos) {
        return BlockApiImpl$.MODULE$.isAdvancedMutatron(w, pos);
    }
    
    public static IMutatron getMutatron(final World w, final BlockPos pos) {
        return BlockApiImpl$.MODULE$.getMutatron(w, pos);
    }
    
    public static boolean isMutatron(final World w, final BlockPos pos) {
        return BlockApiImpl$.MODULE$.isMutatron(w, pos);
    }
    
    public static IWorkerMachine getWorkerMachine(final World w, final BlockPos pos) {
        return BlockApiImpl$.MODULE$.getWorkerMachine(w, pos);
    }
    
    public static boolean isWorkerMachine(final World w, final BlockPos pos) {
        return BlockApiImpl$.MODULE$.isWorkerMachine(w, pos);
    }
}
