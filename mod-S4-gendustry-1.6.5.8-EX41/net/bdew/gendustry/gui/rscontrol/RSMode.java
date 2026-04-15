// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui.rscontrol;

import scala.Enumeration;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0019;Q!\u0001\u0002\t\u00025\taAU*N_\u0012,'BA\u0002\u0005\u0003%\u00118oY8oiJ|GN\u0003\u0002\u0006\r\u0005\u0019q-^5\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0011\u00059yQ\"\u0001\u0002\u0007\u000bA\u0011\u0001\u0012A\t\u0003\rI\u001bVj\u001c3f'\ty!\u0003\u0005\u0002\u0014-5\tACC\u0001\u0016\u0003\u0015\u00198-\u00197b\u0013\t9BCA\u0006F]VlWM]1uS>t\u0007\"B\r\u0010\t\u0003Q\u0012A\u0002\u001fj]&$h\bF\u0001\u000e\u0011\u001darB1A\u0005\u0002u\ta!\u0011'X\u0003f\u001bV#\u0001\u0010\u0011\u0005}\u0001S\"A\b\n\u0005\u00052\"!\u0002,bYV,\u0007BB\u0012\u0010A\u0003%a$A\u0004B\u0019^\u000b\u0015l\u0015\u0011\t\u000f\u0015z!\u0019!C\u0001;\u0005)!kU0P\u001d\"1qe\u0004Q\u0001\ny\taAU*`\u001f:\u0003\u0003bB\u0015\u0010\u0005\u0004%\t!H\u0001\u0007%N{vJ\u0012$\t\r-z\u0001\u0015!\u0003\u001f\u0003\u001d\u00116kX(G\r\u0002Bq!L\bC\u0002\u0013\u0005Q$A\u0003O\u000bZ+%\u000b\u0003\u00040\u001f\u0001\u0006IAH\u0001\u0007\u001d\u00163VI\u0015\u0011\t\u000fEz!\u0019!C\u0003e\u0005y!kU'P\t\u0016{6\u000bT(U?:+V*F\u00014\u001f\u0005!TDA\u0002i\u0012\u00191t\u0002)A\u0007g\u0005\u0001\"kU'P\t\u0016{6\u000bT(U?:+V\n\t\u0005\bq=\u0011\r\u0011\"\u0001:\u0003\u0011qW\r\u001f;\u0016\u0003i\u0002Ba\u000f!C\u00056\tAH\u0003\u0002>}\u0005I\u0011.\\7vi\u0006\u0014G.\u001a\u0006\u0003\u007fQ\t!bY8mY\u0016\u001cG/[8o\u0013\t\tEHA\u0002NCB\u0004\"a\u0011\u0011\u000f\u00059\u0001\u0001BB#\u0010A\u0003%!(A\u0003oKb$\b\u0005")
public final class RSMode
{
    public static Map<Enumeration.Value, Enumeration.Value> next() {
        return RSMode$.MODULE$.next();
    }
    
    public static int RSMODE_SLOT_NUM() {
        return RSMode$.MODULE$.RSMODE_SLOT_NUM();
    }
    
    public static Enumeration.Value NEVER() {
        return RSMode$.MODULE$.NEVER();
    }
    
    public static Enumeration.Value RS_OFF() {
        return RSMode$.MODULE$.RS_OFF();
    }
    
    public static Enumeration.Value RS_ON() {
        return RSMode$.MODULE$.RS_ON();
    }
    
    public static Enumeration.Value ALWAYS() {
        return RSMode$.MODULE$.ALWAYS();
    }
    
    public static Enumeration.Value withName(final String s) {
        return RSMode$.MODULE$.withName(s);
    }
    
    public static Enumeration.Value apply(final int n) {
        return RSMode$.MODULE$.apply(n);
    }
    
    public static int maxId() {
        return RSMode$.MODULE$.maxId();
    }
    
    public static Enumeration.ValueSet values() {
        return RSMode$.MODULE$.values();
    }
    
    public static String toString() {
        return RSMode$.MODULE$.toString();
    }
}
