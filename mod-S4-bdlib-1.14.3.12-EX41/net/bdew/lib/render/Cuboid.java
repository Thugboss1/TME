// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import net.bdew.lib.render.primitive.TQuad;
import net.bdew.lib.render.primitive.Texture;
import net.bdew.lib.render.primitive.Quad;
import net.minecraft.util.EnumFacing;
import net.bdew.lib.render.primitive.Vertex;
import net.minecraftforge.common.model.ITransformation;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005-r!B\u0001\u0003\u0011\u0003Y\u0011AB\"vE>LGM\u0003\u0002\u0004\t\u00051!/\u001a8eKJT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0007\u000e\u001b\u0005\u0011a!\u0002\b\u0003\u0011\u0003y!AB\"vE>LGm\u0005\u0002\u000e!A\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t1\u0011I\\=SK\u001aDQaF\u0007\u0005\u0002a\ta\u0001P5oSRtD#A\u0006\t\u000fii!\u0019!C\u00057\u0005A\u0011\u000eZ3oi&$\u00180F\u0001\u001d!\tiB%D\u0001\u001f\u0015\ty\u0002%A\u0003n_\u0012,GN\u0003\u0002\"E\u000511m\\7n_:T!a\t\u0005\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&\u0011QE\b\u0002\u0013)J\u001b&\u000b\u0016:b]N4wN]7bi&|g\u000e\u0003\u0004(\u001b\u0001\u0006I\u0001H\u0001\nS\u0012,g\u000e^5us\u0002BQ!K\u0007\u0005\u0002)\nAbY;c_&$\u0017i\u001d'jgR$baK\u001fC\t&s\u0005c\u0001\u00175o9\u0011QF\r\b\u0003]Ej\u0011a\f\u0006\u0003a)\ta\u0001\u0010:p_Rt\u0014\"A\n\n\u0005M\u0012\u0012a\u00029bG.\fw-Z\u0005\u0003kY\u0012A\u0001T5ti*\u00111G\u0005\t\u0003qmj\u0011!\u000f\u0006\u0003u\t\t\u0011\u0002\u001d:j[&$\u0018N^3\n\u0005qJ$!\u0002+Rk\u0006$\u0007\"\u0002 )\u0001\u0004y\u0014A\u0001<2!\tA\u0004)\u0003\u0002Bs\t1a+\u001a:uKbDQa\u0011\u0015A\u0002}\n!A\u001e\u001a\t\u000b\u0015C\u0003\u0019\u0001$\u0002\u000fQ,\u0007\u0010^;sKB\u0011\u0001hR\u0005\u0003\u0011f\u0012q\u0001V3yiV\u0014X\rC\u0004KQA\u0005\t\u0019A&\u0002\u000bQ\u0014\u0018M\\:\u0011\u0005ua\u0015BA'\u001f\u0005=IEK]1og\u001a|'/\\1uS>t\u0007bB()!\u0003\u0005\r\u0001U\u0001\u0005i&tG\u000f\u0005\u0002\u0012#&\u0011!K\u0005\u0002\u0004\u0013:$\b\"\u0002+\u000e\t\u0003)\u0016aC2vE>LG-Q:NCB$bAV3gO\"L\u0007\u0003B,[;^r!!\u0005-\n\u0005e\u0013\u0012A\u0002)sK\u0012,g-\u0003\u0002\\9\n\u0019Q*\u00199\u000b\u0005e\u0013\u0002C\u00010d\u001b\u0005y&B\u00011b\u0003\u0011)H/\u001b7\u000b\u0005\tD\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t!wL\u0001\u0006F]Vlg)Y2j]\u001eDQAP*A\u0002}BQaQ*A\u0002}BQ!R*A\u0002\u0019CqAS*\u0011\u0002\u0003\u00071\nC\u0004P'B\u0005\t\u0019\u0001)\t\u000b-lA\u0011\u00017\u0002\t\u0019\f7-\u001a\u000b\bo5tw.\u001d:t\u0011\u0015q$\u000e1\u0001@\u0011\u0015\u0019%\u000e1\u0001@\u0011\u0015\u0001(\u000e1\u0001^\u0003\u00051\u0007\"B#k\u0001\u00041\u0005b\u0002&k!\u0003\u0005\ra\u0013\u0005\b\u001f*\u0004\n\u00111\u0001Q\u0011\u0015YW\u0002\"\u0001v)\u00111\u0018P_>\u0011\u0005a:\u0018B\u0001=:\u0005\u0011\tV/\u00193\t\u000by\"\b\u0019A \t\u000b\r#\b\u0019A \t\u000bA$\b\u0019A/\t\u000ful\u0011\u0013!C\u0001}\u0006qa-Y2fI\u0011,g-Y;mi\u0012*T#A@+\u0007-\u000b\ta\u000b\u0002\u0002\u0004A!\u0011QAA\b\u001b\t\t9A\u0003\u0003\u0002\n\u0005-\u0011!C;oG\",7m[3e\u0015\r\tiAE\u0001\u000bC:tw\u000e^1uS>t\u0017\u0002BA\t\u0003\u000f\u0011\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011%\t)\"DI\u0001\n\u0003\t9\"\u0001\bgC\u000e,G\u0005Z3gCVdG\u000f\n\u001c\u0016\u0005\u0005e!f\u0001)\u0002\u0002!A\u0011QD\u0007\u0012\u0002\u0013\u0005a0\u0001\fdk\n|\u0017\u000eZ!t\u0019&\u001cH\u000f\n3fM\u0006,H\u000e\u001e\u00135\u0011%\t\t#DI\u0001\n\u0003\t9\"\u0001\fdk\n|\u0017\u000eZ!t\u0019&\u001cH\u000f\n3fM\u0006,H\u000e\u001e\u00136\u0011!\t)#DI\u0001\n\u0003q\u0018!F2vE>LG-Q:NCB$C-\u001a4bk2$H\u0005\u000e\u0005\n\u0003Si\u0011\u0013!C\u0001\u0003/\tQcY;c_&$\u0017i]'ba\u0012\"WMZ1vYR$S\u0007")
public final class Cuboid
{
    public static int cuboidAsMap$default$5() {
        return Cuboid$.MODULE$.cuboidAsMap$default$5();
    }
    
    public static ITransformation cuboidAsMap$default$4() {
        return Cuboid$.MODULE$.cuboidAsMap$default$4();
    }
    
    public static int cuboidAsList$default$5() {
        return Cuboid$.MODULE$.cuboidAsList$default$5();
    }
    
    public static ITransformation cuboidAsList$default$4() {
        return Cuboid$.MODULE$.cuboidAsList$default$4();
    }
    
    public static int face$default$6() {
        return Cuboid$.MODULE$.face$default$6();
    }
    
    public static ITransformation face$default$5() {
        return Cuboid$.MODULE$.face$default$5();
    }
    
    public static Quad face(final Vertex v1, final Vertex v2, final EnumFacing f) {
        return Cuboid$.MODULE$.face(v1, v2, f);
    }
    
    public static TQuad face(final Vertex v1, final Vertex v2, final EnumFacing f, final Texture texture, final ITransformation trans, final int tint) {
        return Cuboid$.MODULE$.face(v1, v2, f, texture, trans, tint);
    }
    
    public static Map<EnumFacing, TQuad> cuboidAsMap(final Vertex v1, final Vertex v2, final Texture texture, final ITransformation trans, final int tint) {
        return Cuboid$.MODULE$.cuboidAsMap(v1, v2, texture, trans, tint);
    }
    
    public static List<TQuad> cuboidAsList(final Vertex v1, final Vertex v2, final Texture texture, final ITransformation trans, final int tint) {
        return Cuboid$.MODULE$.cuboidAsList(v1, v2, texture, trans, tint);
    }
}
