// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget;

import java.util.Comparator;

public class WidgetZOrder implements Comparator<Widget>
{
    boolean topFirst;
    
    public WidgetZOrder(final boolean topFirst) {
        this.topFirst = topFirst;
    }
    
    @Override
    public int compare(final Widget w1, final Widget w2) {
        return (w1.z != w2.z) ? ((this.topFirst ? (w1.z > w2.z) : (w1.z < w2.z)) ? 1 : -1) : 1;
    }
}
