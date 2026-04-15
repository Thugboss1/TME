// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.TextFormatting;
import org.spongepowered.asm.mixin.gen.Accessor;
import net.minecraft.util.text.Style;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ Style.class })
public interface IMixinStyle
{
    @Accessor("parentStyle")
    Style getParentStyleFancyMenu();
    
    @Accessor("color")
    TextFormatting getColorFancyMenu();
    
    @Accessor("bold")
    Boolean getBoldFancyMenu();
    
    @Accessor("italic")
    Boolean getItalicFancyMenu();
    
    @Accessor("underlined")
    Boolean getUnderlinedFancyMenu();
    
    @Accessor("strikethrough")
    Boolean getStrikethroughFancyMenu();
    
    @Accessor("obfuscated")
    Boolean getObfuscatedFancyMenu();
    
    @Accessor("clickEvent")
    ClickEvent getClickEventFancyMenu();
    
    @Accessor("hoverEvent")
    HoverEvent getHoverEventFancyMenu();
    
    @Accessor("insertion")
    String getInsertionFancyMenu();
}
