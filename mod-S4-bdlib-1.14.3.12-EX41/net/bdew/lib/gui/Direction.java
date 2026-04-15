// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.Enumeration;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001=:Q!\u0001\u0002\t\u0002-\t\u0011\u0002R5sK\u000e$\u0018n\u001c8\u000b\u0005\r!\u0011aA4vS*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0001\"\u0001D\u0007\u000e\u0003\t1QA\u0004\u0002\t\u0002=\u0011\u0011\u0002R5sK\u000e$\u0018n\u001c8\u0014\u00055\u0001\u0002CA\t\u0015\u001b\u0005\u0011\"\"A\n\u0002\u000bM\u001c\u0017\r\\1\n\u0005U\u0011\"aC#ok6,'/\u0019;j_:DQaF\u0007\u0005\u0002a\ta\u0001P5oSRtD#A\u0006\u0006\t9i\u0001A\u0007\t\u00037qi\u0011!D\u0005\u0003;Q\u0011QAV1mk\u0016DqaH\u0007C\u0002\u0013\u0005\u0001%\u0001\u0002V!V\t!\u0004\u0003\u0004#\u001b\u0001\u0006IAG\u0001\u0004+B\u0003\u0003b\u0002\u0013\u000e\u0005\u0004%\t\u0001I\u0001\u0005\t>;f\n\u0003\u0004'\u001b\u0001\u0006IAG\u0001\u0006\t>;f\n\t\u0005\bQ5\u0011\r\u0011\"\u0001!\u0003\u0011aUI\u0012+\t\r)j\u0001\u0015!\u0003\u001b\u0003\u0015aUI\u0012+!\u0011\u001daSB1A\u0005\u0002\u0001\nQAU%H\u0011RCaAL\u0007!\u0002\u0013Q\u0012A\u0002*J\u000f\"#\u0006\u0005")
public final class Direction
{
    public static Enumeration.Value RIGHT() {
        return Direction$.MODULE$.RIGHT();
    }
    
    public static Enumeration.Value LEFT() {
        return Direction$.MODULE$.LEFT();
    }
    
    public static Enumeration.Value DOWN() {
        return Direction$.MODULE$.DOWN();
    }
    
    public static Enumeration.Value UP() {
        return Direction$.MODULE$.UP();
    }
    
    public static Enumeration.Value withName(final String s) {
        return Direction$.MODULE$.withName(s);
    }
    
    public static Enumeration.Value apply(final int n) {
        return Direction$.MODULE$.apply(n);
    }
    
    public static int maxId() {
        return Direction$.MODULE$.maxId();
    }
    
    public static Enumeration.ValueSet values() {
        return Direction$.MODULE$.values();
    }
    
    public static String toString() {
        return Direction$.MODULE$.toString();
    }
}
