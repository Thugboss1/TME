// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.guiconstruction;

import java.util.HashMap;
import de.keksuccino.fancymenu.menu.guiconstruction.instance.GuiInstance;
import java.util.List;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.multiplayer.ClientAdvancementManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import java.util.Map;

public class GuiConstructor
{
    private static Map<Class<?>, Object> parameters;
    
    public static void init() {
        GuiConstructor.parameters.put(Minecraft.class, Minecraft.func_71410_x());
        GuiConstructor.parameters.put(GuiScreen.class, null);
        GuiConstructor.parameters.put(GameSettings.class, Minecraft.func_71410_x().field_71474_y);
        GuiConstructor.parameters.put(LanguageManager.class, Minecraft.func_71410_x().func_135016_M());
        GuiConstructor.parameters.put(Boolean.class, true);
        GuiConstructor.parameters.put(EntityPlayer.class, null);
        GuiConstructor.parameters.put(String.class, "");
        GuiConstructor.parameters.put(ClientAdvancementManager.class, null);
        GuiConstructor.parameters.put(ITextComponent.class, new TextComponentString(""));
        GuiConstructor.parameters.put(Boolean.TYPE, true);
        GuiConstructor.parameters.put(Integer.TYPE, 0);
        GuiConstructor.parameters.put(Long.TYPE, 0L);
        GuiConstructor.parameters.put(Double.TYPE, 0.0);
        GuiConstructor.parameters.put(Float.TYPE, 0.0f);
    }
    
    public static GuiScreen tryToConstruct(final String identifier) {
        try {
            if (MenuCustomization.isBlacklistedMenu(identifier)) {
                return null;
            }
            GuiConstructor.parameters.put(GuiScreen.class, Minecraft.func_71410_x().field_71462_r);
            GuiConstructor.parameters.put(EntityPlayer.class, Minecraft.func_71410_x().field_71439_g);
            if (Minecraft.func_71410_x().field_71439_g != null && Minecraft.func_71410_x().field_71439_g.field_71174_a != null) {
                GuiConstructor.parameters.put(ClientAdvancementManager.class, Minecraft.func_71410_x().field_71439_g.field_71174_a.func_191982_f());
            }
            final Class<?> gui = Class.forName(identifier, false, GuiConstructor.class.getClassLoader());
            if (gui != null && GuiScreen.class.isAssignableFrom(gui)) {
                final Constructor<?>[] constructors = gui.getConstructors();
                if (constructors != null && constructors.length > 0) {
                    Constructor<?> con = null;
                    for (final Constructor<?> constructor : constructors) {
                        if (constructor.getParameterTypes().length == 0) {
                            con = constructor;
                            break;
                        }
                    }
                    if (con == null) {
                        for (final Constructor<?> constructor : constructors) {
                            if (supportsAllParameters(constructor.getParameterTypes())) {
                                con = constructor;
                                break;
                            }
                        }
                    }
                    if (con != null) {
                        final Class<?>[] params = con.getParameterTypes();
                        final List<Object> paramInstances = new ArrayList<Object>();
                        for (final Class<?> p : params) {
                            paramInstances.add(GuiConstructor.parameters.get(p));
                        }
                        return createNewInstance(con, paramInstances, gui);
                    }
                    return null;
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private static boolean supportsAllParameters(final Class<?>[] params) {
        for (final Class<?> par : params) {
            if (!GuiConstructor.parameters.containsKey(par)) {
                return false;
            }
        }
        return true;
    }
    
    private static GuiScreen createNewInstance(final Constructor<?> con, final List<Object> paras, final Class<?> gui) {
        try {
            return new GuiInstance(con, paras, gui).getInstance();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Object findParameterOfType(final Class<?> type) {
        if (GuiConstructor.parameters.containsKey(type)) {
            return GuiConstructor.parameters.get(type);
        }
        return null;
    }
    
    static {
        GuiConstructor.parameters = new HashMap<Class<?>, Object>();
    }
}
