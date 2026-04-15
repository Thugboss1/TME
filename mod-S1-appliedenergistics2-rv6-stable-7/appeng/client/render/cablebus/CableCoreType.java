// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import net.minecraft.util.ResourceLocation;
import appeng.api.util.AEColor;
import com.google.common.collect.ImmutableMap;
import java.util.EnumMap;
import appeng.api.util.AECableType;
import java.util.Map;

public enum CableCoreType
{
    GLASS("parts/cable/core/glass"), 
    COVERED("parts/cable/core/covered"), 
    DENSE("parts/cable/core/dense_smart");
    
    private static final Map<AECableType, CableCoreType> cableMapping;
    private final String textureFolder;
    
    private static Map<AECableType, CableCoreType> generateCableMapping() {
        final Map<AECableType, CableCoreType> result = new EnumMap<AECableType, CableCoreType>(AECableType.class);
        result.put(AECableType.GLASS, CableCoreType.GLASS);
        result.put(AECableType.COVERED, CableCoreType.COVERED);
        result.put(AECableType.SMART, CableCoreType.COVERED);
        result.put(AECableType.DENSE_COVERED, CableCoreType.DENSE);
        result.put(AECableType.DENSE_SMART, CableCoreType.DENSE);
        return (Map<AECableType, CableCoreType>)ImmutableMap.copyOf((Map)result);
    }
    
    private CableCoreType(final String textureFolder) {
        this.textureFolder = textureFolder;
    }
    
    public static CableCoreType fromCableType(final AECableType cableType) {
        return CableCoreType.cableMapping.get(cableType);
    }
    
    public ResourceLocation getTexture(final AEColor color) {
        return new ResourceLocation("appliedenergistics2", this.textureFolder + "/" + color.name().toLowerCase());
    }
    
    static {
        cableMapping = generateCableMapping();
    }
}
