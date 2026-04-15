// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.resource.stylesheet;

import binnie.core.gui.resource.textures.Texture;
import java.util.Iterator;
import net.minecraft.client.resources.IResourceManager;
import binnie.core.gui.CraftGUI;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.IResourceManagerReloadListener;

@SideOnly(Side.CLIENT)
public class StyleSheetManager implements IResourceManagerReloadListener
{
    public static final String DEFAULT_SHEET = "default";
    public static final String PUNNETT_SHEET = "punnett";
    private static Map<String, StyleSheet> sheets;
    private static Map<String, ResourceLocation> sheetLocations;
    
    public StyleSheetManager() {
        StyleSheetManager.sheets = new HashMap<String, StyleSheet>();
        StyleSheetManager.sheetLocations = new HashMap<String, ResourceLocation>();
        CraftGUI.styleSheetManager = this;
        registerLocation("default", new ResourceLocation("binniecore", "gui/stylesheet.json"));
        registerLocation("punnett", new ResourceLocation("binniecore", "gui/punnett_stylesheet.json"));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_110549_a(final IResourceManager manager) {
        StyleSheetManager.sheets.clear();
        try {
            for (final Map.Entry<String, ResourceLocation> entry : StyleSheetManager.sheetLocations.entrySet()) {
                final ResourceLocation location = entry.getValue();
                final StyleSheet styleSheet = StyleSheetParser.parseSheet(manager, location);
                StyleSheetManager.sheets.put(entry.getKey(), styleSheet);
            }
        }
        catch (final Exception e) {
            throw new RuntimeException("Failed to load default stylesheet for Binnie's Mods.", e);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static Texture getDefaultTexture(final Object key) {
        final StyleSheet styleSheet = getDefaultSheet();
        return styleSheet.getTexture(key);
    }
    
    public static StyleSheet getDefaultSheet() {
        return getSheet("default");
    }
    
    public static StyleSheet getSheet(final String name) {
        return StyleSheetManager.sheets.get(name);
    }
    
    public static void registerLocation(final String name, final ResourceLocation location) {
        StyleSheetManager.sheetLocations.put(name, location);
    }
}
