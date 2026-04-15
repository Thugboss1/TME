// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees;

import org.apache.logging.log4j.Logger;
import java.io.File;
import scala.collection.Seq;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import scala.reflect.ScalaSignature;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "jeibees", version = "0.9.0.5", name = "jeibees", dependencies = "required-after:forestry;required-after:jei", modLanguage = "scala", acceptedMinecraftVersions = "[1.12,1.12.2]")
@ScalaSignature(bytes = "\u0006\u0001\u0005=u!B\u0001\u0003\u0011\u0003I\u0011a\u0002&F\u0013\n+Wm\u001d\u0006\u0003\u0007\u0011\tqA[3jE\u0016,7O\u0003\u0002\u0006\r\u0005!!\rZ3x\u0015\u00059\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0006\f\u001b\u0005\u0011a!\u0002\u0007\u0003\u0011\u0003i!a\u0002&F\u0013\n+Wm]\n\u0003\u00179\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007\"B\u000b\f\t\u00031\u0012A\u0002\u001fj]&$h\bF\u0001\n\u0011%A2\u00021AA\u0002\u0013\u0005\u0011$A\u0002m_\u001e,\u0012A\u0007\t\u00037\u0011j\u0011\u0001\b\u0006\u0003;y\tQ\u0001\\8hi)T!a\b\u0011\u0002\u000f1|wmZ5oO*\u0011\u0011EI\u0001\u0007CB\f7\r[3\u000b\u0003\r\n1a\u001c:h\u0013\t)CD\u0001\u0004M_\u001e<WM\u001d\u0005\nO-\u0001\r\u00111A\u0005\u0002!\nq\u0001\\8h?\u0012*\u0017\u000f\u0006\u0002*YA\u0011qBK\u0005\u0003WA\u0011A!\u00168ji\"9QFJA\u0001\u0002\u0004Q\u0012a\u0001=%c!1qf\u0003Q!\ni\tA\u0001\\8hA!I\u0011g\u0003a\u0001\u0002\u0004%\tAM\u0001\nG>tg-[4ESJ,\u0012a\r\t\u0003iej\u0011!\u000e\u0006\u0003m]\n!![8\u000b\u0003a\nAA[1wC&\u0011!(\u000e\u0002\u0005\r&dW\rC\u0005=\u0017\u0001\u0007\t\u0019!C\u0001{\u0005i1m\u001c8gS\u001e$\u0015N]0%KF$\"!\u000b \t\u000f5Z\u0014\u0011!a\u0001g!1\u0001i\u0003Q!\nM\n!bY8oM&<G)\u001b:!\u0011\u001d\u00115B1A\u0005\u0006\r\u000bQ!\\8e\u0013\u0012,\u0012\u0001R\b\u0002\u000b\u0006\n1\u0001\u0003\u0004H\u0017\u0001\u0006i\u0001R\u0001\u0007[>$\u0017\n\u001a\u0011\t\u000b%[A\u0011\u0001&\u0002\u00111|w\rR3ck\u001e$2!K&U\u0011\u0015a\u0005\n1\u0001N\u0003\ri7o\u001a\t\u0003\u001dFs!aD(\n\u0005A\u0003\u0012A\u0002)sK\u0012,g-\u0003\u0002S'\n11\u000b\u001e:j]\u001eT!\u0001\u0015\t\t\u000bUC\u0005\u0019\u0001,\u0002\t\u0005\u0014xm\u001d\t\u0004\u001f]K\u0016B\u0001-\u0011\u0005)a$/\u001a9fCR,GM\u0010\t\u0003\u001fiK!a\u0017\t\u0003\u0007\u0005s\u0017\u0010C\u0003^\u0017\u0011\u0005a,A\u0004m_\u001eLeNZ8\u0015\u0007%z\u0006\rC\u0003M9\u0002\u0007Q\nC\u0003V9\u0002\u0007a\u000bC\u0003c\u0017\u0011\u00051-A\u0004m_\u001e<\u0016M\u001d8\u0015\u0007%\"W\rC\u0003MC\u0002\u0007Q\nC\u0003VC\u0002\u0007a\u000bC\u0003h\u0017\u0011\u0005\u0001.\u0001\u0005m_\u001e,%O]8s)\rI\u0013N\u001b\u0005\u0006\u0019\u001a\u0004\r!\u0014\u0005\u0006+\u001a\u0004\rA\u0016\u0005\u0006Y.!\t!\\\u0001\u0011Y><w+\u0019:o\u000bb\u001cW\r\u001d;j_:$B!\u000b8p{\")Aj\u001ba\u0001\u001b\")\u0001o\u001ba\u0001c\u0006\tA\u000f\u0005\u0002su:\u00111\u000f\u001f\b\u0003i^l\u0011!\u001e\u0006\u0003m\"\ta\u0001\u0010:p_Rt\u0014\"A\t\n\u0005e\u0004\u0012a\u00029bG.\fw-Z\u0005\u0003wr\u0014\u0011\u0002\u00165s_^\f'\r\\3\u000b\u0005e\u0004\u0002\"B+l\u0001\u00041\u0006BB@\f\t\u0003\t\t!A\tm_\u001e,%O]8s\u000bb\u001cW\r\u001d;j_:$r!KA\u0002\u0003\u000b\t9\u0001C\u0003M}\u0002\u0007Q\nC\u0003q}\u0002\u0007\u0011\u000fC\u0003V}\u0002\u0007a\u000bC\u0004\u0002\f-!\t!!\u0004\u0002\u000fA\u0014X-\u00138jiR\u0019\u0011&a\u0004\t\u0011\u0005E\u0011\u0011\u0002a\u0001\u0003'\tQ!\u001a<f]R\u0004B!!\u0006\u0002&5\u0011\u0011q\u0003\u0006\u0005\u0003#\tIB\u0003\u0003\u0002\u001c\u0005u\u0011AB2p[6|gN\u0003\u0003\u0002 \u0005\u0005\u0012a\u00014nY*\u0019\u00111\u0005\u0004\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&!\u0011qEA\f\u0005e1U\n\u0014)sK&s\u0017\u000e^5bY&T\u0018\r^5p]\u00163XM\u001c;)\t\u0005%\u00111\u0006\t\u0005\u0003[\t\u0019E\u0004\u0003\u00020\u0005}b\u0002BA\u0019\u0003{qA!a\r\u0002<9!\u0011QGA\u001d\u001d\r!\u0018qG\u0005\u0002\u000f%\u0019\u00111\u0005\u0004\n\t\u0005}\u0011\u0011E\u0005\u0005\u00037\ti\"\u0003\u0003\u0002B\u0005e\u0011aA'pI&!\u0011QIA$\u00051)e/\u001a8u\u0011\u0006tG\r\\3s\u0015\u0011\t\t%!\u0007\t\u000f\u0005-3\u0002\"\u0001\u0002N\u0005!\u0011N\\5u)\rI\u0013q\n\u0005\t\u0003#\tI\u00051\u0001\u0002RA!\u0011QCA*\u0013\u0011\t)&a\u0006\u0003-\u0019kE*\u00138ji&\fG.\u001b>bi&|g.\u0012<f]RDC!!\u0013\u0002,!9\u00111L\u0006\u0005\u0002\u0005u\u0013\u0001\u00039pgRLe.\u001b;\u0015\u0007%\ny\u0006\u0003\u0005\u0002\u0012\u0005e\u0003\u0019AA1!\u0011\t)\"a\u0019\n\t\u0005\u0015\u0014q\u0003\u0002\u001b\r6c\u0005k\\:u\u0013:LG/[1mSj\fG/[8o\u000bZ,g\u000e\u001e\u0015\u0005\u00033\nY\u0003K\r\f\u0003W\n\u0019(RA;\u0003o\nY(RA?\u0003\u007f\n\u0019)!\"\u0002\b\u0006%\u0005\u0003BA7\u0003_j!!!\u0007\n\t\u0005E\u0014\u0011\u0004\u0002\u0004\u001b>$\u0017!B7pI&$\u0017a\u0002<feNLwN\\\u0011\u0003\u0003s\nq\u0001\r\u0018:]ArS'\u0001\u0003oC6,\u0017\u0001\u00043fa\u0016tG-\u001a8dS\u0016\u001c\u0018EAAA\u0003)\u0012X-];je\u0016$W&\u00194uKJTdm\u001c:fgR\u0014\u0018p\u000f:fcVL'/\u001a3.C\u001a$XM\u001d\u001ekK&\f1\"\\8e\u0019\u0006tw-^1hK\u0006\n\u0011#A\rbG\u000e,\u0007\u000f^3e\u001b&tWm\u0019:bMR4VM]:j_:\u001c\u0018EAAF\u00035Y\u0016GL\u00193YEr\u0013G\r\u00183;\"J\u0002!a\u001b\u0002t\u0015\u000b)(a\u001e\u0002|\u0015\u000bi(a \u0002\u0004\u0006\u0015\u0015qQAE\u0001")
public final class JEIBees
{
    @Mod.EventHandler
    public static void postInit(final FMLPostInitializationEvent event) {
        JEIBees$.MODULE$.postInit(event);
    }
    
    @Mod.EventHandler
    public static void init(final FMLInitializationEvent event) {
        JEIBees$.MODULE$.init(event);
    }
    
    @Mod.EventHandler
    public static void preInit(final FMLPreInitializationEvent event) {
        JEIBees$.MODULE$.preInit(event);
    }
    
    public static void logErrorException(final String msg, final Throwable t, final Seq<Object> args) {
        JEIBees$.MODULE$.logErrorException(msg, t, args);
    }
    
    public static void logWarnException(final String msg, final Throwable t, final Seq<Object> args) {
        JEIBees$.MODULE$.logWarnException(msg, t, args);
    }
    
    public static void logError(final String msg, final Seq<Object> args) {
        JEIBees$.MODULE$.logError(msg, args);
    }
    
    public static void logWarn(final String msg, final Seq<Object> args) {
        JEIBees$.MODULE$.logWarn(msg, args);
    }
    
    public static void logInfo(final String msg, final Seq<Object> args) {
        JEIBees$.MODULE$.logInfo(msg, args);
    }
    
    public static void logDebug(final String msg, final Seq<Object> args) {
        JEIBees$.MODULE$.logDebug(msg, args);
    }
    
    public static String modId() {
        return JEIBees$.MODULE$.modId();
    }
    
    public static void configDir_$eq(final File x$1) {
        JEIBees$.MODULE$.configDir_$eq(x$1);
    }
    
    public static File configDir() {
        return JEIBees$.MODULE$.configDir();
    }
    
    public static void log_$eq(final Logger x$1) {
        JEIBees$.MODULE$.log_$eq(x$1);
    }
    
    public static Logger log() {
        return JEIBees$.MODULE$.log();
    }
}
