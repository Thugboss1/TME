// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import java.io.InputStream;
import java.io.IOException;
import forestry.core.utils.Log;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import java.util.Properties;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.IResourceManagerReloadListener;

@SideOnly(Side.CLIENT)
public class ColourProperties implements IResourceManagerReloadListener
{
    public static final ColourProperties INSTANCE;
    private final Properties defaultMappings;
    private final Properties mappings;
    
    private ColourProperties() {
        this.defaultMappings = new Properties();
        this.mappings = new Properties();
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)this);
    }
    
    public synchronized int get(final String key) {
        return Integer.parseInt(this.mappings.getProperty(key, this.defaultMappings.getProperty(key, "d67fff")), 16);
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        try {
            final InputStream defaultFontStream = ColourProperties.class.getResourceAsStream("/config/forestry/colour.properties");
            this.mappings.load(defaultFontStream);
            this.defaultMappings.load(defaultFontStream);
            defaultFontStream.close();
        }
        catch (final IOException e) {
            Log.error("Failed to load colors.properties.", e);
        }
    }
    
    static {
        INSTANCE = new ColourProperties();
    }
}
