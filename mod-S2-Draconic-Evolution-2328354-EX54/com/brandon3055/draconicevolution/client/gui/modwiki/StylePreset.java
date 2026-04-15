// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki;

import java.util.LinkedList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import java.util.List;

public class StylePreset
{
    public static final List<StylePreset> PRESETS;
    private final int NAV_WINDOW;
    private final int CONTENT_WINDOW;
    private final int MENU_BAR;
    private final int NAV_TEXT;
    private final int TEXT_2;
    private final String name;
    
    public StylePreset(final String name, final int nav_window, final int content_window, final int menu_bar, final int nav_text, final int text_2) {
        this.NAV_WINDOW = nav_window;
        this.CONTENT_WINDOW = content_window;
        this.MENU_BAR = menu_bar;
        this.NAV_TEXT = nav_text;
        this.TEXT_2 = text_2;
        this.name = name;
    }
    
    public static void addPreset(final StylePreset preset) {
        StylePreset.PRESETS.add(preset);
    }
    
    public void apply() {
        WikiConfig.NAV_WINDOW = this.NAV_WINDOW;
        WikiConfig.CONTENT_WINDOW = this.CONTENT_WINDOW;
        WikiConfig.MENU_BAR = this.MENU_BAR;
        WikiConfig.NAV_TEXT = this.NAV_TEXT;
        WikiConfig.TEXT_COLOUR = this.TEXT_2;
        WikiConfig.save();
    }
    
    @SideOnly(Side.CLIENT)
    public String getName() {
        return I18n.func_135052_a("modwiki.style.preset." + this.name, new Object[0]);
    }
    
    static {
        PRESETS = new LinkedList<StylePreset>();
        addPreset(new StylePreset("intellij", -12828863, -12828863, -12828863, 13684944, 12632256));
        addPreset(new StylePreset("black&white", -16250872, -16250872, -16250872, 16777215, 16777215));
        addPreset(new StylePreset("white&black", -4144960, -4144960, -4144960, 0, 0));
        addPreset(new StylePreset("purple", -14024595, -14024595, -14024595, 16777215, 16777215));
        addPreset(new StylePreset("draconic", -8905984, -8905984, -8905984, 3735731, 3735731));
        addPreset(new StylePreset("transparent", -2139612416, -2139612416, -2139612416, 16777215, 16777215));
    }
}
