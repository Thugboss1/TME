// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base.target;

import java.util.Iterator;
import mekanism.common.base.SplitInfo;
import java.util.EnumMap;
import net.minecraft.util.EnumFacing;
import java.util.Map;

public abstract class Target<HANDLER, TYPE extends Number & Comparable<TYPE>, EXTRA>
{
    protected final Map<EnumFacing, HANDLER> handlers;
    protected final Map<EnumFacing, TYPE> needed;
    protected EXTRA extra;
    
    public Target() {
        this.handlers = new EnumMap<EnumFacing, HANDLER>(EnumFacing.class);
        this.needed = new EnumMap<EnumFacing, TYPE>(EnumFacing.class);
    }
    
    public void addHandler(final EnumFacing side, final HANDLER handler) {
        this.handlers.put(side, handler);
    }
    
    public Map<EnumFacing, HANDLER> getHandlers() {
        return this.handlers;
    }
    
    public void sendRemainingSplit(final SplitInfo<TYPE> splitInfo) {
        for (final EnumFacing side : this.needed.keySet()) {
            this.acceptAmount(side, splitInfo, splitInfo.getAmountPerTarget());
        }
    }
    
    protected abstract void acceptAmount(final EnumFacing p0, final SplitInfo<TYPE> p1, final TYPE p2);
    
    protected abstract TYPE simulate(final HANDLER p0, final EnumFacing p1, final EXTRA p2);
    
    public void sendPossible(final EXTRA toSend, final SplitInfo<TYPE> splitInfo) {
        for (final Map.Entry<EnumFacing, HANDLER> entry : this.handlers.entrySet()) {
            final TYPE amountNeeded = this.simulate(entry.getValue(), entry.getKey(), toSend);
            if (amountNeeded.compareTo(splitInfo.getAmountPerTarget()) <= 0) {
                this.acceptAmount(entry.getKey(), splitInfo, amountNeeded);
            }
            else {
                this.needed.put(entry.getKey(), amountNeeded);
            }
        }
    }
    
    public void shiftNeeded(final SplitInfo<TYPE> splitInfo) {
        final Iterator<Map.Entry<EnumFacing, TYPE>> iterator = this.needed.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<EnumFacing, TYPE> needInfo = iterator.next();
            final TYPE amountNeeded = needInfo.getValue();
            if (amountNeeded.compareTo(splitInfo.getAmountPerTarget()) <= 0) {
                this.acceptAmount(needInfo.getKey(), splitInfo, amountNeeded);
                iterator.remove();
            }
        }
    }
}
