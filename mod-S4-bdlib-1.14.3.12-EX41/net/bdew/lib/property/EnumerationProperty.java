// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.property;

import scala.Enumeration$Value;
import scala.Enumeration;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u001d;Q!\u0001\u0002\t\u0002-\t1#\u00128v[\u0016\u0014\u0018\r^5p]B\u0013x\u000e]3sifT!a\u0001\u0003\u0002\u0011A\u0014x\u000e]3sifT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0007\u000e\u001b\u0005\u0011a!\u0002\b\u0003\u0011\u0003y!aE#ok6,'/\u0019;j_:\u0004&o\u001c9feRL8CA\u0007\u0011!\t\tB#D\u0001\u0013\u0015\u0005\u0019\u0012!B:dC2\f\u0017BA\u000b\u0013\u0005\u0019\te.\u001f*fM\")q#\u0004C\u00011\u00051A(\u001b8jiz\"\u0012a\u0003\u0005\u000655!\taG\u0001\u0007GJ,\u0017\r^3\u0016\u0005q1CcA\u000f$cA\u0019AB\b\u0011\n\u0005}\u0011!AD*j[BdW\r\u0015:pa\u0016\u0014H/\u001f\t\u0003C=r!AI\u0012\r\u0001!)A%\u0007a\u0001K\u0005!QM\\;n!\t\u0011c\u0005B\u0003(3\t\u0007\u0001FA\u0001U#\tIC\u0006\u0005\u0002\u0012U%\u00111F\u0005\u0002\b\u001d>$\b.\u001b8h!\t\tR&\u0003\u0002/%\tYQI\\;nKJ\fG/[8o\u0013\t\u0001TFA\u0003WC2,X\rC\u000333\u0001\u00071'\u0001\u0003oC6,\u0007C\u0001\u001b8\u001d\t\tR'\u0003\u00027%\u00051\u0001K]3eK\u001aL!\u0001O\u001d\u0003\rM#(/\u001b8h\u0015\t1$\u0003C\u0003<\u001b\u0011\u0005A(\u0001\bde\u0016\fG/Z+oY&\u001cH/\u001a3\u0016\u0005u*Ec\u0001 D\rB\u0019AbP!\n\u0005\u0001\u0013!AF*j[BdW-\u00168mSN$X\r\u001a)s_B,'\u000f^=\u0011\u0005\t{cB\u0001\u0012D\u0011\u0015!#\b1\u0001E!\t\u0011S\tB\u0003(u\t\u0007\u0001\u0006C\u00033u\u0001\u00071\u0007")
public final class EnumerationProperty
{
    public static <T extends Enumeration> SimpleUnlistedProperty<Enumeration$Value> createUnlisted(final T enum1, final String name) {
        return EnumerationProperty$.MODULE$.createUnlisted(enum1, name);
    }
    
    public static <T extends Enumeration> SimpleProperty<Enumeration$Value> create(final T enum1, final String name) {
        return EnumerationProperty$.MODULE$.create(enum1, name);
    }
}
