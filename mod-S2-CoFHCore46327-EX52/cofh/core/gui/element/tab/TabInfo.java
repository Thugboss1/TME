// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

import cofh.core.util.helpers.StringHelper;
import cofh.core.init.CoreTextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.gui.GuiContainerCore;

public class TabInfo extends TabScrolledText
{
    public static int defaultSide;
    public static int defaultHeaderColor;
    public static int defaultSubHeaderColor;
    public static int defaultTextColor;
    public static int defaultBackgroundColor;
    
    public TabInfo(final GuiContainerCore gui, final String infoString) {
        this(gui, TabInfo.defaultSide, infoString);
    }
    
    public TabInfo(final GuiContainerCore gui, final int side, final String infoString) {
        super(gui, side, infoString);
        this.headerColor = TabInfo.defaultHeaderColor;
        this.subheaderColor = TabInfo.defaultSubHeaderColor;
        this.textColor = TabInfo.defaultTextColor;
        this.backgroundColor = TabInfo.defaultBackgroundColor;
    }
    
    @Override
    public TextureAtlasSprite getIcon() {
        return CoreTextures.ICON_INFORMATION;
    }
    
    @Override
    public String getTitle() {
        return StringHelper.localize("info.cofh.information");
    }
    
    static {
        TabInfo.defaultSide = 0;
        TabInfo.defaultHeaderColor = 14797103;
        TabInfo.defaultSubHeaderColor = 11186104;
        TabInfo.defaultTextColor = 16777215;
        TabInfo.defaultBackgroundColor = 5592405;
    }
}
