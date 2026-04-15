// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.effect;

import net.minecraft.potion.Potion;

public class Effects
{
    public static final Potion NO_MINIMAP;
    public static final Potion NO_MINIMAP_HARMFUL;
    public static final Potion NO_MINIMAP_BENEFICIAL;
    public static final Potion NO_RADAR;
    public static final Potion NO_RADAR_HARMFUL;
    public static final Potion NO_RADAR_BENEFICIAL;
    public static final Potion NO_WAYPOINTS;
    public static final Potion NO_WAYPOINTS_HARMFUL;
    public static final Potion NO_WAYPOINTS_BENEFICIAL;
    public static final Potion NO_CAVE_MAPS;
    public static final Potion NO_CAVE_MAPS_HARMFUL;
    public static final Potion NO_CAVE_MAPS_BENEFICIAL;
    
    static {
        NO_MINIMAP = new NoMinimapEffect(MinimapEffect.EffectType.NEUTRAL);
        NO_MINIMAP_HARMFUL = new NoMinimapEffect(MinimapEffect.EffectType.HARMFUL);
        NO_MINIMAP_BENEFICIAL = new NoMinimapEffect(MinimapEffect.EffectType.BENEFICIAL);
        NO_RADAR = new NoRadarEffect(MinimapEffect.EffectType.NEUTRAL);
        NO_RADAR_HARMFUL = new NoRadarEffect(MinimapEffect.EffectType.HARMFUL);
        NO_RADAR_BENEFICIAL = new NoRadarEffect(MinimapEffect.EffectType.BENEFICIAL);
        NO_WAYPOINTS = new NoWaypointsEffect(MinimapEffect.EffectType.NEUTRAL);
        NO_WAYPOINTS_HARMFUL = new NoWaypointsEffect(MinimapEffect.EffectType.HARMFUL);
        NO_WAYPOINTS_BENEFICIAL = new NoWaypointsEffect(MinimapEffect.EffectType.BENEFICIAL);
        NO_CAVE_MAPS = new NoCaveMapsEffect(MinimapEffect.EffectType.NEUTRAL);
        NO_CAVE_MAPS_HARMFUL = new NoCaveMapsEffect(MinimapEffect.EffectType.HARMFUL);
        NO_CAVE_MAPS_BENEFICIAL = new NoCaveMapsEffect(MinimapEffect.EffectType.BENEFICIAL);
    }
}
