// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.asm.plugin;

import org.objectweb.asm.Type;
import net.minecraftforge.fml.common.ModContainerFactory;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.Name("wings")
@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.SortingIndex(1002)
@IFMLLoadingPlugin.TransformerExclusions({ "me.paulf.wings.server.asm.plugin." })
public final class WingsLoadingPlugin implements IFMLLoadingPlugin
{
    public String[] getASMTransformerClass() {
        return new String[] { "me.paulf.wings.server.asm.WingsRuntimePatcher", "me.paulf.wings.server.asm.mobends.WingsMoBendsRuntimePatcher" };
    }
    
    public String getModContainerClass() {
        return null;
    }
    
    @Nullable
    public String getSetupClass() {
        return null;
    }
    
    public void injectData(final Map<String, Object> data) {
        ModContainerFactory.instance().registerContainerType(Type.getType((Class)Integration.class), (Class)IntegrationContainer.class);
    }
    
    public String getAccessTransformerClass() {
        return null;
    }
}
