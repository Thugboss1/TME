// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import java.util.HashMap;
import net.minecraft.item.ItemStack;

public interface IFloatingFlower
{
    ItemStack getDisplayStack();
    
    IslandType getIslandType();
    
    void setIslandType(final IslandType p0);
    
    public static class IslandType
    {
        private static final HashMap<String, IslandType> registry;
        public static final IslandType GRASS;
        public static final IslandType PODZOL;
        public static final IslandType MYCEL;
        public static final IslandType SNOW;
        public static final IslandType DRY;
        public static final IslandType GOLDEN;
        public static final IslandType VIVID;
        public static final IslandType SCORCHED;
        public static final IslandType INFUSED;
        public static final IslandType MUTATED;
        private final String typeName;
        
        public IslandType(final String name) {
            if (IslandType.registry.containsKey(name)) {
                throw new IllegalArgumentException(name + " already registered!");
            }
            this.typeName = name;
            IslandType.registry.put(name, this);
        }
        
        public static IslandType ofType(final String typeStr) {
            final IslandType type = IslandType.registry.get(typeStr);
            return (type == null) ? IslandType.GRASS : type;
        }
        
        @Override
        public String toString() {
            return this.typeName;
        }
        
        static {
            registry = new HashMap<String, IslandType>();
            GRASS = new IslandType("GRASS");
            PODZOL = new IslandType("PODZOL");
            MYCEL = new IslandType("MYCEL");
            SNOW = new IslandType("SNOW");
            DRY = new IslandType("DRY");
            GOLDEN = new IslandType("GOLDEN");
            VIVID = new IslandType("VIVID");
            SCORCHED = new IslandType("SCORCHED");
            INFUSED = new IslandType("INFUSED");
            MUTATED = new IslandType("MUTATED");
        }
    }
}
