// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.gui;

import com.google.common.base.Objects;
import java.util.TreeMap;
import java.util.Map;

public class ClickCounter<T>
{
    public Map<Integer, ClickCount> buttons;
    
    public ClickCounter() {
        this.buttons = new TreeMap<Integer, ClickCount>();
    }
    
    public ClickCount getCount(final int button) {
        return this.buttons.computeIfAbsent(button, k -> new ClickCount());
    }
    
    public void mouseDown(final T clicked, final int button) {
        final ClickCount c = this.getCount(button);
        c.update(clicked);
    }
    
    public int mouseUp(final T clicked, final int button) {
        final ClickCount c = this.getCount(button);
        if (!c.update(clicked)) {
            return 0;
        }
        final long time = System.currentTimeMillis();
        if (time - c.time < 500L) {
            final ClickCount clickCount = c;
            ++clickCount.count;
        }
        else {
            c.count = 1;
        }
        c.time = time;
        return c.count;
    }
    
    public class ClickCount
    {
        public T clicked;
        public long time;
        public int count;
        
        public boolean update(final T clicked) {
            if (!Objects.equal((Object)this.clicked, (Object)clicked)) {
                this.clicked = clicked;
                this.count = 0;
                this.time = Long.MIN_VALUE;
                return false;
            }
            return true;
        }
    }
}
