// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library;

import com.google.common.collect.Maps;
import slimeknights.tconstruct.library.client.texture.AbstractColoredTexture;
import slimeknights.tconstruct.library.client.ToolBuildGuiInfo;
import net.minecraft.item.Item;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class TinkerRegistryClient
{
    public static final Logger log;
    private static final Map<Item, ToolBuildGuiInfo> toolBuildInfo;
    private static final Map<String, AbstractColoredTexture> textureProcessors;
    
    private TinkerRegistryClient() {
    }
    
    public static void addToolBuilding(final ToolBuildGuiInfo info) {
        TinkerRegistryClient.toolBuildInfo.put(info.tool.func_77973_b(), info);
    }
    
    public static ToolBuildGuiInfo getToolBuildInfoForTool(final Item tool) {
        return TinkerRegistryClient.toolBuildInfo.get(tool);
    }
    
    public static void clear() {
        TinkerRegistryClient.toolBuildInfo.clear();
    }
    
    static {
        log = Util.getLogger("API-Client");
        toolBuildInfo = Maps.newLinkedHashMap();
        textureProcessors = Maps.newHashMap();
    }
}
