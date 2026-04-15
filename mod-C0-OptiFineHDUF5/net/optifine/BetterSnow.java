// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

public class BetterSnow
{
    private static cfy modelSnowLayer;
    
    public static void update() {
        BetterSnow.modelSnowLayer = Config.getMinecraft().ab().a().b(aox.aH.t());
    }
    
    public static cfy getModelSnowLayer() {
        return BetterSnow.modelSnowLayer;
    }
    
    public static awt getStateSnowLayer() {
        return aox.aH.t();
    }
    
    public static boolean shouldRender(final amy blockAccess, final awt blockState, final et blockPos) {
        final aow block = blockState.u();
        return checkBlock(block, blockState) && hasSnowNeighbours(blockAccess, blockPos);
    }
    
    private static boolean hasSnowNeighbours(final amy blockAccess, final et pos) {
        final aow blockSnow = aox.aH;
        return (blockAccess.o(pos.c()).u() == blockSnow || blockAccess.o(pos.d()).u() == blockSnow || blockAccess.o(pos.e()).u() == blockSnow || blockAccess.o(pos.f()).u() == blockSnow) && blockAccess.o(pos.b()).p();
    }
    
    private static boolean checkBlock(final aow block, final awt blockState) {
        if (blockState.g()) {
            return false;
        }
        if (blockState.p()) {
            return false;
        }
        if (block instanceof atw) {
            return false;
        }
        if (block instanceof apc && (block instanceof aqb || block instanceof aqr || block instanceof asb || block instanceof atp || block instanceof aun)) {
            return true;
        }
        if (block instanceof aqo || block instanceof aqp || block instanceof aqs || block instanceof auo || block instanceof ati || block instanceof auv) {
            return true;
        }
        if (block instanceof ath && blockState.c((axj)auq.a) == fa.b) {
            return true;
        }
        if (block instanceof art) {
            final Object orient = blockState.c((axj)art.a);
            if (orient == art.a.g || orient == art.a.f) {
                return true;
            }
        }
        return false;
    }
    
    static {
        BetterSnow.modelSnowLayer = null;
    }
}
