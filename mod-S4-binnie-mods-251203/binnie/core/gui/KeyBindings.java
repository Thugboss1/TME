// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui;

import com.google.common.collect.ImmutableList;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.KeyConflictContext;
import java.util.Iterator;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import java.util.List;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class KeyBindings
{
    private static final String categoryName = "Binnie's Mods";
    public static final KeyBinding holdForHelpTooltips;
    private static final List<KeyBinding> allBindings;
    
    private KeyBindings() {
    }
    
    public static void init() {
        for (final KeyBinding binding : KeyBindings.allBindings) {
            ClientRegistry.registerKeyBinding(binding);
        }
    }
    
    static {
        allBindings = (List)ImmutableList.of((Object)(holdForHelpTooltips = new KeyBinding("binniecore.key.hold.for.help.tooltips", (IKeyConflictContext)KeyConflictContext.GUI, KeyModifier.NONE, 15, "Binnie's Mods")));
    }
}
