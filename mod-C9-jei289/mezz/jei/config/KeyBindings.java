// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.config;

import com.google.common.collect.ImmutableList;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import java.util.List;
import net.minecraft.client.settings.KeyBinding;

public final class KeyBindings
{
    private static final String categoryName = "jei (Just Enough Items)";
    public static final KeyBinding toggleOverlay;
    public static final KeyBinding focusSearch;
    public static final KeyBinding toggleCheatMode;
    public static final KeyBinding toggleEditMode;
    public static final KeyBinding showRecipe;
    public static final KeyBinding showUses;
    public static final KeyBinding recipeBack;
    public static final KeyBinding previousPage;
    public static final KeyBinding nextPage;
    public static final KeyBinding bookmark;
    public static final KeyBinding toggleBookmarkOverlay;
    private static final List<KeyBinding> allBindings;
    
    private KeyBindings() {
    }
    
    public static void init() {
        for (final KeyBinding binding : KeyBindings.allBindings) {
            ClientRegistry.registerKeyBinding(binding);
        }
    }
    
    public static boolean isInventoryToggleKey(final int keyCode) {
        return Minecraft.func_71410_x().field_71474_y.field_151445_Q.isActiveAndMatches(keyCode);
    }
    
    public static boolean isInventoryCloseKey(final int keyCode) {
        return keyCode == 1;
    }
    
    public static boolean isEnterKey(final int keyCode) {
        return keyCode == 28;
    }
    
    static {
        allBindings = (List)ImmutableList.of((Object)(toggleOverlay = new KeyBinding("key.jei.toggleOverlay", (IKeyConflictContext)KeyConflictContext.GUI, KeyModifier.CONTROL, 24, "jei (Just Enough Items)")), (Object)(focusSearch = new KeyBinding("key.jei.focusSearch", (IKeyConflictContext)KeyConflictContext.GUI, KeyModifier.CONTROL, 33, "jei (Just Enough Items)")), (Object)(toggleCheatMode = new KeyBinding("key.jei.toggleCheatMode", (IKeyConflictContext)KeyConflictContext.GUI, 0, "jei (Just Enough Items)")), (Object)(toggleEditMode = new KeyBinding("key.jei.toggleEditMode", (IKeyConflictContext)KeyConflictContext.GUI, 0, "jei (Just Enough Items)")), (Object)(showRecipe = new KeyBinding("key.jei.showRecipe", (IKeyConflictContext)KeyConflictContext.GUI, 19, "jei (Just Enough Items)")), (Object)(showUses = new KeyBinding("key.jei.showUses", (IKeyConflictContext)KeyConflictContext.GUI, 22, "jei (Just Enough Items)")), (Object)(recipeBack = new KeyBinding("key.jei.recipeBack", (IKeyConflictContext)KeyConflictContext.GUI, 14, "jei (Just Enough Items)")), (Object)(previousPage = new KeyBinding("key.jei.previousPage", (IKeyConflictContext)KeyConflictContext.GUI, 201, "jei (Just Enough Items)")), (Object)(nextPage = new KeyBinding("key.jei.nextPage", (IKeyConflictContext)KeyConflictContext.GUI, 209, "jei (Just Enough Items)")), (Object)(bookmark = new KeyBinding("key.jei.bookmark", (IKeyConflictContext)KeyConflictContext.GUI, 30, "jei (Just Enough Items)")), (Object)(toggleBookmarkOverlay = new KeyBinding("key.jei.toggleBookmarkOverlay", (IKeyConflictContext)KeyConflictContext.GUI, 0, "jei (Just Enough Items)")));
    }
}
