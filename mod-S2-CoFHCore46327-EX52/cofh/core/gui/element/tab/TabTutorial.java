// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

import cofh.core.util.helpers.StringHelper;
import cofh.core.init.CoreTextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.gui.GuiContainerCore;

public class TabTutorial extends TabScrolledText
{
    public static int defaultSide;
    public static int defaultHeaderColor;
    public static int defaultSubHeaderColor;
    public static int defaultTextColor;
    public static int defaultBackgroundColor;
    
    public TabTutorial(final GuiContainerCore gui, final String infoString) {
        this(gui, TabTutorial.defaultSide, infoString);
    }
    
    public TabTutorial(final GuiContainerCore gui, final int side, final String infoString) {
        super(gui, side, infoString);
        this.headerColor = TabTutorial.defaultHeaderColor;
        this.subheaderColor = TabTutorial.defaultSubHeaderColor;
        this.textColor = TabTutorial.defaultTextColor;
        this.backgroundColor = TabTutorial.defaultBackgroundColor;
    }
    
    @Override
    public TextureAtlasSprite getIcon() {
        return CoreTextures.ICON_TUTORIAL;
    }
    
    @Override
    public String getTitle() {
        return StringHelper.localize("info.cofh.tutorial");
    }
    
    static {
        TabTutorial.defaultSide = 0;
        TabTutorial.defaultHeaderColor = 14797103;
        TabTutorial.defaultSubHeaderColor = 11186104;
        TabTutorial.defaultTextColor = 16777215;
        TabTutorial.defaultBackgroundColor = 5900731;
    }
}
