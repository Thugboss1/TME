// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.ingredients;

import net.minecraft.client.gui.GuiScreen;
import javax.annotation.Nullable;
import java.util.List;

public class CycleTimer
{
    private static final int cycleTime = 1000;
    private long startTime;
    private long drawTime;
    private long pausedDuration;
    
    public CycleTimer(final int offset) {
        this.pausedDuration = 0L;
        final long time = System.currentTimeMillis();
        this.startTime = time - offset * 1000;
        this.drawTime = time;
    }
    
    @Nullable
    public <T> T getCycledItem(final List<T> list) {
        if (list.isEmpty()) {
            return null;
        }
        final long index = (this.drawTime - this.startTime) / 1000L % list.size();
        return list.get(Math.toIntExact(index));
    }
    
    public void onDraw() {
        if (!GuiScreen.func_146272_n()) {
            if (this.pausedDuration > 0L) {
                this.startTime += this.pausedDuration;
                this.pausedDuration = 0L;
            }
            this.drawTime = System.currentTimeMillis();
        }
        else {
            this.pausedDuration = System.currentTimeMillis() - this.drawTime;
        }
    }
}
