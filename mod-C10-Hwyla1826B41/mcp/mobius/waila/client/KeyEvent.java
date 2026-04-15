// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.handlers.JEIHandler;
import mcp.mobius.waila.overlay.RayTracing;
import net.minecraftforge.fml.common.Loader;
import mcp.mobius.waila.api.impl.ConfigHandler;
import net.minecraft.client.gui.GuiScreen;
import mcp.mobius.waila.gui.screens.config.ScreenConfig;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "waila", value = { Side.CLIENT })
public class KeyEvent
{
    public static KeyBinding key_cfg;
    public static KeyBinding key_show;
    public static KeyBinding key_liquid;
    public static KeyBinding key_recipe;
    public static KeyBinding key_usage;
    
    public static void init() {
        KeyEvent.key_cfg = new KeyBinding("waila.keybind.wailaconfig", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 82, "Waila");
        KeyEvent.key_show = new KeyBinding("waila.keybind.wailadisplay", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 79, "Waila");
        KeyEvent.key_liquid = new KeyBinding("waila.keybind.liquid", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 80, "Waila");
        KeyEvent.key_recipe = new KeyBinding("waila.keybind.recipe", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 81, "Waila");
        KeyEvent.key_usage = new KeyBinding("waila.keybind.usage", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 75, "Waila");
        ClientRegistry.registerKeyBinding(KeyEvent.key_cfg);
        ClientRegistry.registerKeyBinding(KeyEvent.key_show);
        ClientRegistry.registerKeyBinding(KeyEvent.key_liquid);
        ClientRegistry.registerKeyBinding(KeyEvent.key_recipe);
        ClientRegistry.registerKeyBinding(KeyEvent.key_usage);
    }
    
    @SubscribeEvent
    public static void onKeyEvent(final InputEvent.KeyInputEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (KeyEvent.key_cfg.func_151468_f()) {
            if (mc.field_71462_r == null) {
                mc.func_147108_a((GuiScreen)new ScreenConfig(null));
            }
        }
        else if (KeyEvent.key_show.func_151470_d() && ConfigHandler.instance().getConfig("general", "waila.cfg.showmode", false)) {
            final boolean status = ConfigHandler.instance().getConfig("general", "waila.cfg.show", true);
            ConfigHandler.instance().setConfig("general", "waila.cfg.show", !status);
        }
        else if (KeyEvent.key_show.func_151468_f() && !ConfigHandler.instance().getConfig("general", "waila.cfg.showmode", false)) {
            ConfigHandler.instance().setConfig("general", "waila.cfg.show", true);
        }
        else if (KeyEvent.key_liquid.func_151468_f()) {
            final boolean status = ConfigHandler.instance().getConfig("general", "waila.cfg.liquid", true);
            ConfigHandler.instance().setConfig("general", "waila.cfg.liquid", !status);
        }
        if (Loader.isModLoaded("jei")) {
            if (KeyEvent.key_recipe.func_151468_f()) {
                final ItemStack targetStack = RayTracing.instance().getTargetStack();
                if (!targetStack.func_190926_b()) {
                    JEIHandler.displayRecipes(targetStack);
                }
            }
            else if (KeyEvent.key_usage.func_151468_f()) {
                final ItemStack targetStack = RayTracing.instance().getTargetStack();
                if (!targetStack.func_190926_b()) {
                    JEIHandler.displayUses(targetStack);
                }
            }
        }
    }
}
