// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry;

import org.apache.logging.log4j.Logger;
import java.io.File;
import scala.collection.Seq;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import scala.reflect.ScalaSignature;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "gendustry", version = "1.6.5.8", name = "Gendustry", dependencies = "required-after:forestry;after:ic2;after:redstoneflux;after:tesla;required-after:bdlib@[1.14.3.9,)", modLanguage = "scala", acceptedMinecraftVersions = "[1.12,1.12.2]")
@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015w!B\u0001\u0003\u0011\u0003I\u0011!C$f]\u0012,8\u000f\u001e:z\u0015\t\u0019A!A\u0005hK:$Wo\u001d;ss*\u0011QAB\u0001\u0005E\u0012,wOC\u0001\b\u0003\rqW\r^\u0002\u0001!\tQ1\"D\u0001\u0003\r\u0015a!\u0001#\u0001\u000e\u0005%9UM\u001c3vgR\u0014\u0018p\u0005\u0002\f\u001dA\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001aDQ!F\u0006\u0005\u0002Y\ta\u0001P5oSRtD#A\u0005\t\u0013aY\u0001\u0019!a\u0001\n\u0003I\u0012a\u00017pOV\t!\u0004\u0005\u0002\u001cI5\tAD\u0003\u0002\u001e=\u0005)An\\45U*\u0011q\u0004I\u0001\bY><w-\u001b8h\u0015\t\t#%\u0001\u0004ba\u0006\u001c\u0007.\u001a\u0006\u0002G\u0005\u0019qN]4\n\u0005\u0015b\"A\u0002'pO\u001e,'\u000fC\u0005(\u0017\u0001\u0007\t\u0019!C\u0001Q\u00059An\\4`I\u0015\fHCA\u0015-!\ty!&\u0003\u0002,!\t!QK\\5u\u0011\u001dic%!AA\u0002i\t1\u0001\u001f\u00132\u0011\u0019y3\u0002)Q\u00055\u0005!An\\4!\u0011\u001d\t4\u00021A\u0005\u0002I\n\u0001\"\u001b8ti\u0006t7-Z\u000b\u0002g9\u0011!\u0002\u0001\u0005\bk-\u0001\r\u0011\"\u00017\u00031Ign\u001d;b]\u000e,w\fJ3r)\tIs\u0007C\u0004.i\u0005\u0005\t\u0019A\u001a\t\reZ\u0001\u0015)\u00034\u0003%Ign\u001d;b]\u000e,\u0007\u0005C\u0004<\u0017\t\u0007IQ\u0001\u001f\u0002\u000b5|G-\u00133\u0016\u0003uz\u0011AP\u0011\u0002\u0007!1\u0001i\u0003Q\u0001\u000eu\na!\\8e\u0013\u0012\u0004\u0003b\u0002\"\f\u0005\u0004%)aQ\u0001\bG\"\fgN\\3m+\u0005!u\"A#\"\u0003\u0019\u000baB\u00193fo::WM\u001c3vgR\u0014\u0018\u0010\u0003\u0004I\u0017\u0001\u0006i\u0001R\u0001\tG\"\fgN\\3mA!I!j\u0003a\u0001\u0002\u0004%\taS\u0001\nG>tg-[4ESJ,\u0012\u0001\u0014\t\u0003\u001bJk\u0011A\u0014\u0006\u0003\u001fB\u000b!![8\u000b\u0003E\u000bAA[1wC&\u00111K\u0014\u0002\u0005\r&dW\rC\u0005V\u0017\u0001\u0007\t\u0019!C\u0001-\u0006i1m\u001c8gS\u001e$\u0015N]0%KF$\"!K,\t\u000f5\"\u0016\u0011!a\u0001\u0019\"1\u0011l\u0003Q!\n1\u000b!bY8oM&<G)\u001b:!\u0011\u0015Y6\u0002\"\u0001]\u0003!awn\u001a#fEV<GcA\u0015^M\")aL\u0017a\u0001?\u0006\u0019Qn]4\u0011\u0005\u0001\u001cgBA\bb\u0013\t\u0011\u0007#\u0001\u0004Qe\u0016$WMZ\u0005\u0003I\u0016\u0014aa\u0015;sS:<'B\u00012\u0011\u0011\u00159'\f1\u0001i\u0003\u0011\t'oZ:\u0011\u0007=I7.\u0003\u0002k!\tQAH]3qK\u0006$X\r\u001a \u0011\u0005=a\u0017BA7\u0011\u0005\r\te.\u001f\u0005\u0006_.!\t\u0001]\u0001\bY><\u0017J\u001c4p)\rI\u0013O\u001d\u0005\u0006=:\u0004\ra\u0018\u0005\u0006O:\u0004\r\u0001\u001b\u0005\u0006i.!\t!^\u0001\bY><w+\u0019:o)\rIco\u001e\u0005\u0006=N\u0004\ra\u0018\u0005\u0006ON\u0004\r\u0001\u001b\u0005\u0006s.!\tA_\u0001\tY><WI\u001d:peR\u0019\u0011f\u001f?\t\u000byC\b\u0019A0\t\u000b\u001dD\b\u0019\u00015\t\u000by\\A\u0011A@\u0002!1|wmV1s]\u0016C8-\u001a9uS>tGcB\u0015\u0002\u0002\u0005\r\u0011q\u0004\u0005\u0006=v\u0004\ra\u0018\u0005\b\u0003\u000bi\b\u0019AA\u0004\u0003\u0005!\b\u0003BA\u0005\u00033qA!a\u0003\u0002\u00169!\u0011QBA\n\u001b\t\tyAC\u0002\u0002\u0012!\ta\u0001\u0010:p_Rt\u0014\"A\t\n\u0007\u0005]\u0001#A\u0004qC\u000e\\\u0017mZ3\n\t\u0005m\u0011Q\u0004\u0002\n)\"\u0014xn^1cY\u0016T1!a\u0006\u0011\u0011\u00159W\u00101\u0001i\u0011\u001d\t\u0019c\u0003C\u0001\u0003K\t\u0011\u0003\\8h\u000bJ\u0014xN]#yG\u0016\u0004H/[8o)\u001dI\u0013qEA\u0015\u0003WAaAXA\u0011\u0001\u0004y\u0006\u0002CA\u0003\u0003C\u0001\r!a\u0002\t\r\u001d\f\t\u00031\u0001i\u0011\u001d\tyc\u0003C\u0001\u0003c\tq\u0001\u001d:f\u0013:LG\u000fF\u0002*\u0003gA\u0001\"!\u000e\u0002.\u0001\u0007\u0011qG\u0001\u0006KZ,g\u000e\u001e\t\u0005\u0003s\tI%\u0004\u0002\u0002<)!\u0011QGA\u001f\u0015\u0011\ty$!\u0011\u0002\r\r|W.\\8o\u0015\u0011\t\u0019%!\u0012\u0002\u0007\u0019lGNC\u0002\u0002H\u0019\ta\"\\5oK\u000e\u0014\u0018M\u001a;g_J<W-\u0003\u0003\u0002L\u0005m\"!\u0007$N\u0019B\u0013X-\u00138ji&\fG.\u001b>bi&|g.\u0012<f]RDC!!\f\u0002PA!\u0011\u0011KA4\u001d\u0011\t\u0019&a\u0019\u000f\t\u0005U\u0013\u0011\r\b\u0005\u0003/\nyF\u0004\u0003\u0002Z\u0005uc\u0002BA\u0007\u00037J\u0011aB\u0005\u0004\u0003\u000f2\u0011\u0002BA\"\u0003\u000bJA!a\u0010\u0002B%!\u0011QMA\u001f\u0003\riu\u000eZ\u0005\u0005\u0003S\nYG\u0001\u0007Fm\u0016tG\u000fS1oI2,'O\u0003\u0003\u0002f\u0005u\u0002bBA8\u0017\u0011\u0005\u0011\u0011O\u0001\u0005S:LG\u000fF\u0002*\u0003gB\u0001\"!\u000e\u0002n\u0001\u0007\u0011Q\u000f\t\u0005\u0003s\t9(\u0003\u0003\u0002z\u0005m\"A\u0006$N\u0019&s\u0017\u000e^5bY&T\u0018\r^5p]\u00163XM\u001c;)\t\u00055\u0014q\n\u0005\b\u0003\u007fZA\u0011AAA\u0003!\u0001xn\u001d;J]&$HcA\u0015\u0002\u0004\"A\u0011QGA?\u0001\u0004\t)\t\u0005\u0003\u0002:\u0005\u001d\u0015\u0002BAE\u0003w\u0011!DR'M!>\u001cH/\u00138ji&\fG.\u001b>bi&|g.\u0012<f]RDC!! \u0002P!9\u0011qR\u0006\u0005\u0002\u0005E\u0015AD:feZ,'o\u0015;beRLgn\u001a\u000b\u0004S\u0005M\u0005\u0002CA\u001b\u0003\u001b\u0003\r!!&\u0011\t\u0005e\u0012qS\u0005\u0005\u00033\u000bYD\u0001\fG\u001b2\u001bVM\u001d<feN#\u0018M\u001d;j]\u001e,e/\u001a8uQ\u0011\ti)a\u0014)5-\ty*a*?\u0003S\u000bY+a,\u00022\u0006M\u0016QWA]\u0003w\u000bi,a0\u0011\t\u0005\u0005\u00161U\u0007\u0003\u0003{IA!!*\u0002>\t\u0019Qj\u001c3\u0002\u000b5|G-\u001b3\u0002\u000fY,'o]5p]\u0006\u0012\u0011QV\u0001\bc92d&\u000e\u00189\u0003\u0011q\u0017-\\3\"\u0003\u0005\tA\u0002Z3qK:$WM\\2jKN\f#!a.\u0002CJ,\u0017/^5sK\u0012l\u0013M\u001a;fej2wN]3tiJL8(\u00194uKJT\u0014n\u0019\u001a<C\u001a$XM\u001d\u001esK\u0012\u001cHo\u001c8fM2,\bpO1gi\u0016\u0014(\b^3tY\u0006\\$/Z9vSJ,G-L1gi\u0016\u0014(H\u00193mS\n\u00045,\r\u00182i9\u001ad&\u000f\u0017*\u0003-iw\u000e\u001a'b]\u001e,\u0018mZ3\"\u0003E\t\u0011$Y2dKB$X\rZ'j]\u0016\u001c'/\u00194u-\u0016\u00148/[8og\u0006\u0012\u0011\u0011Y\u0001\u000e7Fr\u0013G\r\u00172]E\u0012dFM/)5\u0001\ty*a*?\u0003S\u000bY+a,\u00022\u0006M\u0016QWA]\u0003w\u000bi,a0")
public final class Gendustry
{
    @Mod.EventHandler
    public static void serverStarting(final FMLServerStartingEvent event) {
        Gendustry$.MODULE$.serverStarting(event);
    }
    
    @Mod.EventHandler
    public static void postInit(final FMLPostInitializationEvent event) {
        Gendustry$.MODULE$.postInit(event);
    }
    
    @Mod.EventHandler
    public static void init(final FMLInitializationEvent event) {
        Gendustry$.MODULE$.init(event);
    }
    
    @Mod.EventHandler
    public static void preInit(final FMLPreInitializationEvent event) {
        Gendustry$.MODULE$.preInit(event);
    }
    
    public static void logErrorException(final String msg, final Throwable t, final Seq<Object> args) {
        Gendustry$.MODULE$.logErrorException(msg, t, args);
    }
    
    public static void logWarnException(final String msg, final Throwable t, final Seq<Object> args) {
        Gendustry$.MODULE$.logWarnException(msg, t, args);
    }
    
    public static void logError(final String msg, final Seq<Object> args) {
        Gendustry$.MODULE$.logError(msg, args);
    }
    
    public static void logWarn(final String msg, final Seq<Object> args) {
        Gendustry$.MODULE$.logWarn(msg, args);
    }
    
    public static void logInfo(final String msg, final Seq<Object> args) {
        Gendustry$.MODULE$.logInfo(msg, args);
    }
    
    public static void logDebug(final String msg, final Seq<Object> args) {
        Gendustry$.MODULE$.logDebug(msg, args);
    }
    
    public static void configDir_$eq(final File x$1) {
        Gendustry$.MODULE$.configDir_$eq(x$1);
    }
    
    public static File configDir() {
        return Gendustry$.MODULE$.configDir();
    }
    
    public static String channel() {
        return Gendustry$.MODULE$.channel();
    }
    
    public static String modId() {
        return Gendustry$.MODULE$.modId();
    }
    
    public static void instance_$eq(final Gendustry$ x$1) {
        Gendustry$.MODULE$.instance_$eq(x$1);
    }
    
    public static Gendustry$ instance() {
        return Gendustry$.MODULE$.instance();
    }
    
    public static void log_$eq(final Logger x$1) {
        Gendustry$.MODULE$.log_$eq(x$1);
    }
    
    public static Logger log() {
        return Gendustry$.MODULE$.log();
    }
}
