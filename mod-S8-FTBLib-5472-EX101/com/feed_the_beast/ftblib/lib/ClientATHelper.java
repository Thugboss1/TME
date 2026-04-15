// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.chat.IChatListener;
import java.util.List;
import net.minecraft.util.text.ChatType;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ResourceLocation;

public final class ClientATHelper
{
    @Nullable
    public static ResourceLocation getFontUnicodePage(final int page) {
        return FontRenderer.field_111274_c[page];
    }
    
    public static Map<ChatType, List<IChatListener>> getChatListeners() {
        return Minecraft.func_71410_x().field_71456_v.field_191743_I;
    }
    
    public static Map<String, TextureAtlasSprite> getRegisteredSpritesMap() {
        return Minecraft.func_71410_x().func_147117_R().field_110574_e;
    }
}
