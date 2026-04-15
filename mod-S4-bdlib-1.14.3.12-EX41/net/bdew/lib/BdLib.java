// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import org.apache.logging.log4j.Logger;
import java.io.File;
import scala.collection.Seq;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import scala.reflect.ScalaSignature;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "bdlib", name = "BD lib", version = "1.14.3.12", modLanguage = "scala", acceptedMinecraftVersions = "[1.12,1.12.2]")
@ScalaSignature(bytes = "\u0006\u0001\u0005Ev!B\u0001\u0003\u0011\u0003I\u0011!\u0002\"e\u0019&\u0014'BA\u0002\u0005\u0003\ra\u0017N\u0019\u0006\u0003\u000b\u0019\tAA\u00193fo*\tq!A\u0002oKR\u001c\u0001\u0001\u0005\u0002\u000b\u00175\t!AB\u0003\r\u0005!\u0005QBA\u0003CI2K'm\u0005\u0002\f\u001dA\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001aDQ!F\u0006\u0005\u0002Y\ta\u0001P5oSRtD#A\u0005\t\u0013aY\u0001\u0019!a\u0001\n\u0003I\u0012a\u00017pOV\t!\u0004\u0005\u0002\u001cI5\tAD\u0003\u0002\u001e=\u0005)An\\45U*\u0011q\u0004I\u0001\bY><w-\u001b8h\u0015\t\t#%\u0001\u0004ba\u0006\u001c\u0007.\u001a\u0006\u0002G\u0005\u0019qN]4\n\u0005\u0015b\"A\u0002'pO\u001e,'\u000fC\u0005(\u0017\u0001\u0007\t\u0019!C\u0001Q\u00059An\\4`I\u0015\fHCA\u0015-!\ty!&\u0003\u0002,!\t!QK\\5u\u0011\u001dic%!AA\u0002i\t1\u0001\u001f\u00132\u0011\u0019y3\u0002)Q\u00055\u0005!An\\4!\u0011\u001d\t4\u00021A\u0005\u0002I\n\u0011bY8oM&<G)\u001b:\u0016\u0003M\u0002\"\u0001N\u001d\u000e\u0003UR!AN\u001c\u0002\u0005%|'\"\u0001\u001d\u0002\t)\fg/Y\u0005\u0003uU\u0012AAR5mK\"9Ah\u0003a\u0001\n\u0003i\u0014!D2p]\u001aLw\rR5s?\u0012*\u0017\u000f\u0006\u0002*}!9QfOA\u0001\u0002\u0004\u0019\u0004B\u0002!\fA\u0003&1'\u0001\u0006d_:4\u0017n\u001a#je\u0002BQAQ\u0006\u0005\u0002\r\u000b\u0001\u0002\\8h\t\u0016\u0014Wo\u001a\u000b\u0004S\u0011k\u0005\"B#B\u0001\u00041\u0015aA7tOB\u0011qI\u0013\b\u0003\u001f!K!!\u0013\t\u0002\rA\u0013X\rZ3g\u0013\tYEJ\u0001\u0004TiJLgn\u001a\u0006\u0003\u0013BAQAT!A\u0002=\u000bA!\u0019:hgB\u0019q\u0002\u0015*\n\u0005E\u0003\"A\u0003\u001fsKB,\u0017\r^3e}A\u0011qbU\u0005\u0003)B\u00111!\u00118z\u0011\u001516\u0002\"\u0001X\u0003\u001dawnZ%oM>$2!\u000b-Z\u0011\u0015)U\u000b1\u0001G\u0011\u0015qU\u000b1\u0001P\u0011\u0015Y6\u0002\"\u0001]\u0003\u001dawnZ,be:$2!K/_\u0011\u0015)%\f1\u0001G\u0011\u0015q%\f1\u0001P\u0011\u0015\u00017\u0002\"\u0001b\u0003!awnZ#se>\u0014HcA\u0015cG\")Qi\u0018a\u0001\r\")aj\u0018a\u0001\u001f\")Qm\u0003C\u0001M\u0006\u0001Bn\\4XCJtW\t_2faRLwN\u001c\u000b\u0005S\u001dDg\u000fC\u0003FI\u0002\u0007a\tC\u0003jI\u0002\u0007!.A\u0001u!\tY7O\u0004\u0002mc:\u0011Q\u000e]\u0007\u0002]*\u0011q\u000eC\u0001\u0007yI|w\u000e\u001e \n\u0003EI!A\u001d\t\u0002\u000fA\f7m[1hK&\u0011A/\u001e\u0002\n)\"\u0014xn^1cY\u0016T!A\u001d\t\t\u000b9#\u0007\u0019A(\t\u000ba\\A\u0011A=\u0002#1|w-\u0012:s_J,\u0005pY3qi&|g\u000e\u0006\u0003*und\b\"B#x\u0001\u00041\u0005\"B5x\u0001\u0004Q\u0007\"\u0002(x\u0001\u0004y\u0005b\u0002@\f\u0005\u0004%\ta`\u0001\u0011_:\u001cVM\u001d<feN#\u0018M\u001d;j]\u001e,\"!!\u0001\u0011\u000b)\t\u0019!a\u0002\n\u0007\u0005\u0015!A\u0001\u0004Fm\u0016tG/\r\t\u0005\u0003\u0013\tY\"\u0004\u0002\u0002\f)!\u0011QBA\b\u0003\u0015)g/\u001a8u\u0015\u0011\t\t\"a\u0005\u0002\r\r|W.\\8o\u0015\u0011\t)\"a\u0006\u0002\u0007\u0019lGNC\u0002\u0002\u001a\u0019\ta\"\\5oK\u000e\u0014\u0018M\u001a;g_J<W-\u0003\u0003\u0002\u001e\u0005-!A\u0006$N\u0019N+'O^3s'R\f'\u000f^5oO\u00163XM\u001c;\t\u0011\u0005\u00052\u0002)A\u0005\u0003\u0003\t\u0011c\u001c8TKJ4XM]*uCJ$\u0018N\\4!\u0011%\t)c\u0003b\u0001\n\u0003\t9#\u0001\tp]N+'O^3s'R|\u0007\u000f]5oOV\u0011\u0011\u0011\u0006\t\u0006\u0015\u0005\r\u00111\u0006\t\u0005\u0003\u0013\ti#\u0003\u0003\u00020\u0005-!A\u0006$N\u0019N+'O^3s'R|\u0007\u000f]5oO\u00163XM\u001c;\t\u0011\u0005M2\u0002)A\u0005\u0003S\t\u0011c\u001c8TKJ4XM]*u_B\u0004\u0018N\\4!\u0011\u001d\t9d\u0003C\u0001\u0003s\tq\u0001\u001d:f\u0013:LG\u000fF\u0002*\u0003wA\u0001\"!\u0010\u00026\u0001\u0007\u0011qH\u0001\u0003KZ\u0004B!!\u0003\u0002B%!\u00111IA\u0006\u0005e1U\n\u0014)sK&s\u0017\u000e^5bY&T\u0018\r^5p]\u00163XM\u001c;)\t\u0005U\u0012q\t\t\u0005\u0003\u0013\nyF\u0004\u0003\u0002L\u0005mc\u0002BA'\u00033rA!a\u0014\u0002X9!\u0011\u0011KA+\u001d\ri\u00171K\u0005\u0002\u000f%\u0019\u0011\u0011\u0004\u0004\n\t\u0005U\u0011qC\u0005\u0005\u0003#\t\u0019\"\u0003\u0003\u0002^\u0005=\u0011aA'pI&!\u0011\u0011MA2\u00051)e/\u001a8u\u0011\u0006tG\r\\3s\u0015\u0011\ti&a\u0004\t\u000f\u0005\u001d4\u0002\"\u0001\u0002j\u0005!\u0011N\\5u)\rI\u00131\u000e\u0005\t\u0003{\t)\u00071\u0001\u0002nA!\u0011\u0011BA8\u0013\u0011\t\t(a\u0003\u0003-\u0019kE*\u00138ji&\fG.\u001b>bi&|g.\u0012<f]RDC!!\u001a\u0002H!9\u0011qO\u0006\u0005\u0002\u0005e\u0014AD:feZ,'o\u0015;beRLgn\u001a\u000b\u0004S\u0005m\u0004\u0002CA\u0007\u0003k\u0002\r!a\u0002)\t\u0005U\u0014q\t\u0005\b\u0003\u0003[A\u0011AAB\u00039\u0019XM\u001d<feN#x\u000e\u001d9j]\u001e$2!KAC\u0011!\ti!a A\u0002\u0005-\u0002\u0006BA@\u0003\u000fBscCAF\u0003'\u000b)*!'\u0002\u001c\u0006}\u0015\u0011UAS\u0003O\u000bI+a+\u0011\t\u00055\u0015qR\u0007\u0003\u0003\u001fIA!!%\u0002\u0010\t\u0019Qj\u001c3\u0002\u000b5|G-\u001b3\"\u0005\u0005]\u0015!\u00022eY&\u0014\u0017\u0001\u00028b[\u0016\f#!!(\u0002\r\t#\u0005\u0005\\5c\u0003\u001d1XM]:j_:\f#!a)\u0002\u0013Er\u0013\u0007\u000e\u00184]E\u0012\u0014aC7pI2\u000bgnZ;bO\u0016\f\u0013!E\u0001\u001aC\u000e\u001cW\r\u001d;fI6Kg.Z2sC\u001a$h+\u001a:tS>t7/\t\u0002\u0002.\u0006i1,\r\u00182e1\nd&\r\u001a/euCs\u0003AAF\u0003'\u000b)*!'\u0002\u001c\u0006}\u0015\u0011UAS\u0003O\u000bI+a+")
public final class BdLib
{
    @Mod.EventHandler
    public static void serverStopping(final FMLServerStoppingEvent event) {
        BdLib$.MODULE$.serverStopping(event);
    }
    
    @Mod.EventHandler
    public static void serverStarting(final FMLServerStartingEvent event) {
        BdLib$.MODULE$.serverStarting(event);
    }
    
    @Mod.EventHandler
    public static void init(final FMLInitializationEvent ev) {
        BdLib$.MODULE$.init(ev);
    }
    
    @Mod.EventHandler
    public static void preInit(final FMLPreInitializationEvent ev) {
        BdLib$.MODULE$.preInit(ev);
    }
    
    public static Event1<FMLServerStoppingEvent> onServerStopping() {
        return BdLib$.MODULE$.onServerStopping();
    }
    
    public static Event1<FMLServerStartingEvent> onServerStarting() {
        return BdLib$.MODULE$.onServerStarting();
    }
    
    public static void logErrorException(final String msg, final Throwable t, final Seq<Object> args) {
        BdLib$.MODULE$.logErrorException(msg, t, args);
    }
    
    public static void logWarnException(final String msg, final Throwable t, final Seq<Object> args) {
        BdLib$.MODULE$.logWarnException(msg, t, args);
    }
    
    public static void logError(final String msg, final Seq<Object> args) {
        BdLib$.MODULE$.logError(msg, args);
    }
    
    public static void logWarn(final String msg, final Seq<Object> args) {
        BdLib$.MODULE$.logWarn(msg, args);
    }
    
    public static void logInfo(final String msg, final Seq<Object> args) {
        BdLib$.MODULE$.logInfo(msg, args);
    }
    
    public static void logDebug(final String msg, final Seq<Object> args) {
        BdLib$.MODULE$.logDebug(msg, args);
    }
    
    public static void configDir_$eq(final File x$1) {
        BdLib$.MODULE$.configDir_$eq(x$1);
    }
    
    public static File configDir() {
        return BdLib$.MODULE$.configDir();
    }
    
    public static void log_$eq(final Logger x$1) {
        BdLib$.MODULE$.log_$eq(x$1);
    }
    
    public static Logger log() {
        return BdLib$.MODULE$.log();
    }
}
