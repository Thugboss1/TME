// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.mods;

import xaero.pvp.BetterPVP;
import xaero.minimap.XaeroMinimap;
import xaero.common.IXaeroMinimap;

public class SupportMods
{
    public SupportXaeroWorldmap worldmapSupport;
    private IXaeroMinimap modMain;
    public boolean optifine;
    
    public boolean worldmap() {
        return this.worldmapSupport != null;
    }
    
    public boolean shouldUseWorldMapChunks() {
        return this.worldmap() && this.modMain.getSettings().getUseWorldMap();
    }
    
    public static void checkForMinimapDuplicates() {
        try {
            if (XaeroMinimap.instance != null && BetterPVP.instance != null) {
                throw new RuntimeException("Better PVP contains Xaero's Minimap by default. Do not install Better PVP and Xaero's Minimap together!");
            }
        }
        catch (final NoClassDefFoundError noClassDefFoundError) {}
    }
    
    public SupportMods(final IXaeroMinimap modMain) {
        this.worldmapSupport = null;
        this.modMain = modMain;
        try {
            final Class wmClassTest = Class.forName("xaero.map.WorldMap");
            this.worldmapSupport = new SupportXaeroWorldmap(modMain);
            System.out.println("Xaero's Minimap: World Map found!");
        }
        catch (final ClassNotFoundException ex) {}
        try {
            final Class optifineClassTest = Class.forName("optifine.Patcher");
            this.optifine = true;
            System.out.println("Optifine!");
        }
        catch (final ClassNotFoundException e) {
            this.optifine = false;
            System.out.println("No Optifine!");
        }
    }
}
