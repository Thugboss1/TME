// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;

public class KeyUtils
{
    public static void fixKeyConflicts(final bhy[] keys, final bhy[] keysPrio) {
        final Set<Integer> keyPrioCodes = new HashSet<Integer>();
        for (int i = 0; i < keysPrio.length; ++i) {
            final bhy keyPrio = keysPrio[i];
            keyPrioCodes.add(keyPrio.j());
        }
        final Set<bhy> setKeys = new HashSet<bhy>(Arrays.asList(keys));
        setKeys.removeAll(Arrays.asList(keysPrio));
        for (final bhy key : setKeys) {
            final Integer code = key.j();
            if (keyPrioCodes.contains(code)) {
                key.b(0);
            }
        }
    }
}
