// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture.hives;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import java.util.List;
import forestry.api.apiculture.IHiveDrop;

public interface IHiveRegistry
{
    void registerHive(final String p0, final IHiveDescription p1);
    
    void addDrops(final String p0, final IHiveDrop... p1);
    
    void addDrops(final String p0, final List<IHiveDrop> p1);
    
    public enum HiveType implements IStringSerializable
    {
        FOREST("forestry:forest", "forestry.speciesForest"), 
        MEADOWS("forestry:meadows", "forestry.speciesMeadows"), 
        DESERT("forestry:desert", "forestry.speciesModest"), 
        JUNGLE("forestry:jungle", "forestry.speciesTropical"), 
        END("forestry:end", "forestry.speciesEnded"), 
        SNOW("forestry:snow", "forestry.speciesWintry"), 
        SWAMP("forestry:swamp", "forestry.speciesMarshy"), 
        SWARM("forestry:swarm", "forestry.speciesForest");
        
        public static final HiveType[] VALUES;
        private final String hiveUid;
        private final String speciesUid;
        
        private HiveType(final String hiveUid, final String speciesUid) {
            this.hiveUid = hiveUid;
            this.speciesUid = speciesUid;
        }
        
        public String getHiveUid() {
            return this.hiveUid;
        }
        
        public String getSpeciesUid() {
            return this.speciesUid;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        public int getMeta() {
            return this.ordinal();
        }
        
        static {
            VALUES = values();
        }
    }
}
