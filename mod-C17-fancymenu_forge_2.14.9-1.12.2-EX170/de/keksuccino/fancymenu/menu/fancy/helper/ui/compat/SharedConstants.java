// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.compat;

import net.minecraft.util.ChatAllowedCharacters;

public class SharedConstants
{
    public static boolean isAllowedChatCharacter(final char character) {
        return ChatAllowedCharacters.func_71566_a(character);
    }
    
    public static String filterText(final String text) {
        return ChatAllowedCharacters.func_71565_a(text);
    }
}
