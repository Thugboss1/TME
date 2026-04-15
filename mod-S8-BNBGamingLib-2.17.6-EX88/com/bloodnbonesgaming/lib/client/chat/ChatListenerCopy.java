// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.client.chat;

import com.bloodnbonesgaming.lib.util.ClipboardHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.ChatType;
import net.minecraft.client.gui.chat.IChatListener;

public class ChatListenerCopy implements IChatListener
{
    public void func_192576_a(final ChatType type, final ITextComponent component) {
        if (component.func_150256_b() != null && component.func_150256_b().func_150235_h() != null && component.func_150256_b().func_150235_h().func_150668_b() != null && component.func_150256_b().func_150235_h().func_150668_b().startsWith("/clipboard")) {
            ClipboardHelper.copyToClipboard(component.func_150260_c());
        }
    }
}
