// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.helpers;

import net.minecraft.util.NonNullList;
import scala.collection.TraversableOnce;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001a:Q!\u0001\u0002\t\u0002-\tQBT8o\u001dVdG\u000eS3ma\u0016\u0014(BA\u0002\u0005\u0003\u001dAW\r\u001c9feNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0007\u000e\u001b\u0005\u0011a!\u0002\b\u0003\u0011\u0003y!!\u0004(p]:+H\u000e\u001c%fYB,'o\u0005\u0002\u000e!A\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t1\u0011I\\=SK\u001aDQaF\u0007\u0005\u0002a\ta\u0001P5oSRtD#A\u0006\t\u000biiA\u0011A\u000e\u0002\u001bQ|gj\u001c8Ok2dG*[:u+\tar\u0005\u0006\u0002\u001eaA\u0019adI\u0013\u000e\u0003}Q!\u0001I\u0011\u0002\tU$\u0018\u000e\u001c\u0006\u0003E!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005\u0011z\"a\u0003(p]:+H\u000e\u001c'jgR\u0004\"AJ\u0014\r\u0001\u0011)\u0001&\u0007b\u0001S\t\tA+\u0005\u0002+[A\u0011\u0011cK\u0005\u0003YI\u0011qAT8uQ&tw\r\u0005\u0002\u0012]%\u0011qF\u0005\u0002\u0004\u0003:L\b\"B\u0019\u001a\u0001\u0004\u0011\u0014!B5oaV$\bcA\u001a7K5\tAG\u0003\u00026%\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005]\"$a\u0004+sCZ,'o]1cY\u0016|enY3")
public final class NonNullHelper
{
    public static <T> NonNullList<T> toNonNullList(final TraversableOnce<T> input) {
        return NonNullHelper$.MODULE$.toNonNullList(input);
    }
}
