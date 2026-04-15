// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator.init;

import net.minecraftforge.common.config.Config;

@Config(modid = "elevatorid")
public class ModConfig
{
    @Config.Name("general")
    public static final Options serverConfig;
    private static final Options clientConfig;
    
    public static Options getClientConfig() {
        return ModConfig.clientConfig;
    }
    
    public static void setClientConfig(final boolean sameColor, final int range) {
        ModConfig.clientConfig.sameColor = sameColor;
        ModConfig.clientConfig.range = range;
    }
    
    static {
        serverConfig = new Options();
        clientConfig = new Options();
    }
    
    public static class Options
    {
        @Config.Comment({ "Can mobs spawn in elevators ?" })
        public boolean mobSpawn;
        @Config.Comment({ "Realign players after teleporting to the center of elevator ?" })
        public boolean precisionTarget;
        @Config.Comment({ "Should elevators have the same color to teleport ?" })
        public boolean sameColor;
        @Config.Comment({ "Maximum elevator range" })
        @Config.RangeInt(min = 3)
        public int range;
        
        public Options() {
            this.mobSpawn = false;
            this.precisionTarget = true;
            this.sameColor = false;
            this.range = 256;
        }
    }
}
