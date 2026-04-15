// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.helpers;

import appeng.me.cluster.IAEMultiBlock;
import appeng.me.cluster.IAECluster;
import appeng.util.iterators.ProxyNodeIterator;
import appeng.util.iterators.ChainedIterator;
import appeng.api.networking.IGridNode;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import appeng.api.networking.IGridMultiblock;

public class AENetworkProxyMultiblock extends AENetworkProxy implements IGridMultiblock
{
    public AENetworkProxyMultiblock(final IGridProxyable te, final String nbtName, final ItemStack itemStack, final boolean inWorld) {
        super(te, nbtName, itemStack, inWorld);
    }
    
    @Override
    public Iterator<IGridNode> getMultiblockNodes() {
        if (this.getCluster() == null) {
            return new ChainedIterator<IGridNode>(new IGridNode[0]);
        }
        return new ProxyNodeIterator(this.getCluster().getTiles());
    }
    
    private IAECluster getCluster() {
        return ((IAEMultiBlock)this.getMachine()).getCluster();
    }
}
