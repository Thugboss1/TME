// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import scala.Enumeration;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001A:Q!\u0001\u0002\t\u00025\t!\"\u00169eCR,7*\u001b8e\u0015\t\u0019A!\u0001\u0003cCN,'BA\u0003\u0007\u0003\u0011!\u0017\r^1\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001!\tqq\"D\u0001\u0003\r\u0015\u0001\"\u0001#\u0001\u0012\u0005))\u0006\u000fZ1uK.Kg\u000eZ\n\u0003\u001fI\u0001\"a\u0005\f\u000e\u0003QQ\u0011!F\u0001\u0006g\u000e\fG.Y\u0005\u0003/Q\u00111\"\u00128v[\u0016\u0014\u0018\r^5p]\")\u0011d\u0004C\u00015\u00051A(\u001b8jiz\"\u0012!\u0004\u0005\b9=\u0011\r\u0011\"\u0001\u001e\u0003\u00159vJ\u0015'E+\u0005q\u0002CA\u0010!\u001b\u0005y\u0011BA\u0011\u0017\u0005\u00151\u0016\r\\;f\u0011\u0019\u0019s\u0002)A\u0005=\u00051qk\u0014*M\t\u0002Bq!J\bC\u0002\u0013\u0005Q$A\u0002H+&CaaJ\b!\u0002\u0013q\u0012\u0001B$V\u0013\u0002Bq!K\bC\u0002\u0013\u0005Q$\u0001\u0003T\u0003Z+\u0005BB\u0016\u0010A\u0003%a$A\u0003T\u0003Z+\u0005\u0005C\u0004.\u001f\t\u0007I\u0011A\u000f\u0002\rI+e\nR#S\u0011\u0019ys\u0002)A\u0005=\u00059!+\u0012(E\u000bJ\u0003\u0003")
public final class UpdateKind
{
    public static Enumeration.Value RENDER() {
        return UpdateKind$.MODULE$.RENDER();
    }
    
    public static Enumeration.Value SAVE() {
        return UpdateKind$.MODULE$.SAVE();
    }
    
    public static Enumeration.Value GUI() {
        return UpdateKind$.MODULE$.GUI();
    }
    
    public static Enumeration.Value WORLD() {
        return UpdateKind$.MODULE$.WORLD();
    }
    
    public static Enumeration.Value withName(final String s) {
        return UpdateKind$.MODULE$.withName(s);
    }
    
    public static Enumeration.Value apply(final int n) {
        return UpdateKind$.MODULE$.apply(n);
    }
    
    public static int maxId() {
        return UpdateKind$.MODULE$.maxId();
    }
    
    public static Enumeration.ValueSet values() {
        return UpdateKind$.MODULE$.values();
    }
    
    public static String toString() {
        return UpdateKind$.MODULE$.toString();
    }
}
