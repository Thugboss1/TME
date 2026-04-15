// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.client.renderer.vertex.VertexFormat;

public final class VertexFormats
{
    private static final VertexFormat itemFormatWithLightMap;
    
    private VertexFormats() {
    }
    
    public static VertexFormat getFormatWithLightMap(final VertexFormat format) {
        if (FMLClientHandler.instance().hasOptifine() || !ForgeModContainer.forgeLightPipelineEnabled) {
            return format;
        }
        VertexFormat result;
        if (format == DefaultVertexFormats.field_176600_a) {
            result = DefaultVertexFormats.field_176600_a;
        }
        else if (format == DefaultVertexFormats.field_176599_b) {
            result = VertexFormats.itemFormatWithLightMap;
        }
        else if (!format.func_177347_a(1)) {
            result = new VertexFormat(format);
            result.func_181721_a(DefaultVertexFormats.field_181716_p);
        }
        else {
            result = format;
        }
        return result;
    }
    
    static {
        itemFormatWithLightMap = new VertexFormat(DefaultVertexFormats.field_176599_b).func_181721_a(DefaultVertexFormats.field_181716_p);
    }
}
