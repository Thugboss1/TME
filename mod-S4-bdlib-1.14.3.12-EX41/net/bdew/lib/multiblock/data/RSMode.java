// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.Enumeration;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001A:Q!\u0001\u0002\t\u00025\taAU*N_\u0012,'BA\u0002\u0005\u0003\u0011!\u0017\r^1\u000b\u0005\u00151\u0011AC7vYRL'\r\\8dW*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0001\"AD\b\u000e\u0003\t1Q\u0001\u0005\u0002\t\u0002E\u0011aAU*N_\u0012,7CA\b\u0013!\t\u0019b#D\u0001\u0015\u0015\u0005)\u0012!B:dC2\f\u0017BA\f\u0015\u0005-)e.^7fe\u0006$\u0018n\u001c8\t\u000beyA\u0011\u0001\u000e\u0002\rqJg.\u001b;?)\u0005i\u0001b\u0002\u000f\u0010\u0005\u0004%\t!H\u0001\u0007\u00032;\u0016)W*\u0016\u0003y\u0001\"a\b\u0011\u000e\u0003=I!!\t\f\u0003\u000bY\u000bG.^3\t\r\rz\u0001\u0015!\u0003\u001f\u0003\u001d\tEjV!Z'\u0002Bq!J\bC\u0002\u0013\u0005Q$A\u0003S'~{e\n\u0003\u0004(\u001f\u0001\u0006IAH\u0001\u0007%N{vJ\u0014\u0011\t\u000f%z!\u0019!C\u0001;\u00051!kU0P\r\u001aCaaK\b!\u0002\u0013q\u0012a\u0002*T?>3e\t\t\u0005\b[=\u0011\r\u0011\"\u0001\u001e\u0003\u0015qUIV#S\u0011\u0019ys\u0002)A\u0005=\u00051a*\u0012,F%\u0002\u0002")
public final class RSMode
{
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
