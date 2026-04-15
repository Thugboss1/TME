// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget.dumps;

import java.util.LinkedList;

public abstract class ArrayDumper<T> extends DataDumper
{
    public ArrayDumper(final String name) {
        super(name);
    }
    
    @Override
    public Iterable<String[]> dump(final int mode) {
        final LinkedList<String[]> list = new LinkedList<String[]>();
        final T[] array = this.array();
        for (int i = 0; i < array.length; ++i) {
            final T obj = array[i];
            if (obj == null) {
                if (mode == 1 || mode == 2) {
                    list.add(new String[] { Integer.toString(i), null, null, null, null });
                }
            }
            else if (mode == 0 || mode == 2) {
                list.add(this.dump(obj, i));
            }
        }
        return list;
    }
    
    public abstract T[] array();
    
    public abstract String[] dump(final T p0, final int p1);
}
