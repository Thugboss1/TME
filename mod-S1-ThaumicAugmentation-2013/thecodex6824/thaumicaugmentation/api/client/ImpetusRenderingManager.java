// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.client;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.HashMap;
import com.google.common.collect.ImmutableMap;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import java.util.Map;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;

public final class ImpetusRenderingManager
{
    private static Int2ObjectOpenHashMap<Map<DimensionalBlockPos, IImpetusNode>> nodes;
    private static final ImmutableMap<DimensionalBlockPos, IImpetusNode> EMPTY;
    
    private ImpetusRenderingManager() {
    }
    
    public static void registerRenderableNode(final IImpetusNode node) {
        Map<DimensionalBlockPos, IImpetusNode> map = (Map<DimensionalBlockPos, IImpetusNode>)ImpetusRenderingManager.nodes.get(node.getLocation().getDimension());
        if (map == null) {
            map = new HashMap<DimensionalBlockPos, IImpetusNode>();
            ImpetusRenderingManager.nodes.put(node.getLocation().getDimension(), (Object)map);
        }
        map.put(node.getLocation(), node);
    }
    
    public static boolean deregisterRenderableNode(final IImpetusNode node) {
        return ((Map)ImpetusRenderingManager.nodes.getOrDefault((Object)node.getLocation().getDimension(), (Object)ImpetusRenderingManager.EMPTY)).remove(node.getLocation()) != null;
    }
    
    public static Collection<IImpetusNode> getAllRenderableNodes(final int dim) {
        return ((Map)ImpetusRenderingManager.nodes.getOrDefault((Object)dim, (Object)ImpetusRenderingManager.EMPTY)).values();
    }
    
    @Nullable
    public static IImpetusNode findNodeByPosition(final DimensionalBlockPos pos) {
        return ((Map)ImpetusRenderingManager.nodes.getOrDefault((Object)pos.getDimension(), (Object)ImpetusRenderingManager.EMPTY)).get(pos);
    }
    
    static {
        ImpetusRenderingManager.nodes = (Int2ObjectOpenHashMap<Map<DimensionalBlockPos, IImpetusNode>>)new Int2ObjectOpenHashMap();
        EMPTY = ImmutableMap.of();
    }
}
