// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.transformation;

import java.util.Comparator;

class NodePathComparator implements Comparator<Object[]>
{
    @Override
    public int compare(final Object[] a, final Object[] b) {
        for (int i = 0; i < Math.min(a.length, b.length); ++i) {
            if (a[i] == ConfigurationTransformation.WILDCARD_OBJECT || b[i] == ConfigurationTransformation.WILDCARD_OBJECT) {
                if (a[i] != ConfigurationTransformation.WILDCARD_OBJECT || b[i] != ConfigurationTransformation.WILDCARD_OBJECT) {
                    return (a[i] == ConfigurationTransformation.WILDCARD_OBJECT) ? 1 : -1;
                }
            }
            else {
                if (!(a[i] instanceof Comparable)) {
                    return a[i].equals(b[i]) ? 0 : Integer.valueOf(a[i].hashCode()).compareTo(b[i].hashCode());
                }
                final int comp = ((Comparable)a[i]).compareTo(b[i]);
                switch (comp) {
                    case 0: {
                        break;
                    }
                    default: {
                        return comp;
                    }
                }
            }
        }
        if (a.length > b.length) {
            return -1;
        }
        if (b.length > a.length) {
            return 1;
        }
        return 0;
    }
}
