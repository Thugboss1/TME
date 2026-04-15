// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import java.util.HashMap;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import java.util.Set;
import mekanism.api.Coord4D;
import java.util.List;
import java.util.Map;

public class PathfinderCache
{
    private static Map<PathData, List<Coord4D>> cachedPaths;
    
    public static void onChanged(final Coord4D location) {
        reset();
    }
    
    public static void addCachedPath(final PathData data, final List<Coord4D> coords) {
        PathfinderCache.cachedPaths.put(data, coords);
    }
    
    public static List<Coord4D> getCache(final Coord4D start, final Coord4D end, final Set<EnumFacing> sides) {
        List<Coord4D> ret = null;
        for (final EnumFacing side : sides) {
            final List<Coord4D> test = PathfinderCache.cachedPaths.get(new PathData(start, end, side));
            if (ret == null || (test != null && test.size() < ret.size())) {
                ret = test;
            }
        }
        return ret;
    }
    
    public static void reset() {
        PathfinderCache.cachedPaths.clear();
    }
    
    static {
        PathfinderCache.cachedPaths = new HashMap<PathData, List<Coord4D>>();
    }
    
    public static class PathData
    {
        private final Coord4D startTransporter;
        private final Coord4D end;
        private final EnumFacing endSide;
        private final int hash;
        
        public PathData(final Coord4D s, final Coord4D e, final EnumFacing es) {
            this.startTransporter = s;
            this.end = e;
            this.endSide = es;
            int code = 1;
            code = 31 * code + this.startTransporter.hashCode();
            code = 31 * code + this.end.hashCode();
            code = 31 * code + this.endSide.hashCode();
            this.hash = code;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj instanceof PathData) {
                final PathData data = (PathData)obj;
                return data.startTransporter.equals(this.startTransporter) && data.end.equals(this.end) && data.endSide.equals((Object)this.endSide);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return this.hash;
        }
    }
}
