// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.wiki;

import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import java.util.Map;

public class WikiHooks
{
    private static final IWikiProvider FALLBACK_PROVIDER;
    private static final Map<String, IWikiProvider> modWikis;
    
    public static IWikiProvider getWikiFor(final Block block) {
        final ResourceLocation mod = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)block);
        return getWikiFor((mod == null) ? "" : mod.func_110624_b().toLowerCase());
    }
    
    public static IWikiProvider getWikiFor(final String mod) {
        if (!WikiHooks.modWikis.containsKey(mod)) {
            WikiHooks.modWikis.put(mod, WikiHooks.FALLBACK_PROVIDER);
        }
        return WikiHooks.modWikis.get(mod);
    }
    
    public static void registerModWiki(final String mod, final IWikiProvider provider) {
        WikiHooks.modWikis.put(mod.toLowerCase(), provider);
    }
    
    static {
        FALLBACK_PROVIDER = new SimpleWikiProvider("FTB Wiki", "https://ftb.gamepedia.com/%s");
        modWikis = new HashMap<String, IWikiProvider>();
    }
}
