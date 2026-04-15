// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model;

import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import java.util.Map;

public class CachedFormat
{
    public static final Map<VertexFormat, CachedFormat> formatCache;
    public VertexFormat format;
    public boolean hasPosition;
    public boolean hasNormal;
    public boolean hasColor;
    public boolean hasUV;
    public boolean hasLightMap;
    public int positionIndex;
    public int normalIndex;
    public int colorIndex;
    public int uvIndex;
    public int lightMapIndex;
    public int elementCount;
    
    public static CachedFormat lookup(final VertexFormat format) {
        return CachedFormat.formatCache.computeIfAbsent(format, CachedFormat::new);
    }
    
    public CachedFormat(final VertexFormat format) {
        this.positionIndex = -1;
        this.normalIndex = -1;
        this.colorIndex = -1;
        this.uvIndex = -1;
        this.lightMapIndex = -1;
        this.format = format;
        this.elementCount = format.func_177345_h();
        for (int i = 0; i < this.elementCount; ++i) {
            final VertexFormatElement element = format.func_177348_c(i);
            switch (element.func_177375_c()) {
                case POSITION: {
                    if (this.hasPosition) {
                        throw new IllegalStateException("Found 2 position elements..");
                    }
                    this.hasPosition = true;
                    this.positionIndex = i;
                    break;
                }
                case NORMAL: {
                    if (this.hasNormal) {
                        throw new IllegalStateException("Found 2 normal elements..");
                    }
                    this.hasNormal = true;
                    this.normalIndex = i;
                    break;
                }
                case COLOR: {
                    if (this.hasColor) {
                        throw new IllegalStateException("Found 2 color elements..");
                    }
                    this.hasColor = true;
                    this.colorIndex = i;
                    break;
                }
                case UV: {
                    if (element.func_177369_e() == 0) {
                        if (this.hasUV) {
                            throw new IllegalStateException("Found 2 UV elements..");
                        }
                        this.hasUV = true;
                        this.uvIndex = i;
                        break;
                    }
                    else {
                        if (element.func_177369_e() != 1) {
                            break;
                        }
                        if (this.hasLightMap) {
                            throw new IllegalStateException("Found 2 LightMap elements..");
                        }
                        this.hasLightMap = true;
                        this.lightMapIndex = i;
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CachedFormat)) {
            return false;
        }
        final CachedFormat other = (CachedFormat)obj;
        return other.elementCount == this.elementCount && other.positionIndex == this.positionIndex && other.normalIndex == this.normalIndex && other.colorIndex == this.colorIndex && other.uvIndex == this.uvIndex && other.lightMapIndex == this.lightMapIndex;
    }
    
    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + this.elementCount;
        result = 31 * result + this.positionIndex;
        result = 31 * result + this.normalIndex;
        result = 31 * result + this.colorIndex;
        result = 31 * result + this.uvIndex;
        result = 31 * result + this.lightMapIndex;
        return result;
    }
    
    static {
        formatCache = new ConcurrentHashMap<VertexFormat, CachedFormat>();
    }
}
