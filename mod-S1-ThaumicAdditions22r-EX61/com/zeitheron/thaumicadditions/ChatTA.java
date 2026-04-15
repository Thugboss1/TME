// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions;

import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.internal.Chat;

public class ChatTA
{
    public static final Chat.ChatFingerprint THAUMIC_FINGERRINT;
    
    public static void sendMessage(final EntityPlayer player, final ITextComponent text) {
        if (player == null) {
            return;
        }
        EntityPlayerMP mp = (EntityPlayerMP)Cast.cast((Object)player, (Class)EntityPlayerMP.class);
        if (mp == null && !player.field_70170_p.field_72995_K && player.func_184102_h() != null) {
            mp = player.func_184102_h().func_184103_al().func_177451_a(player.func_146103_bH().getId());
        }
        if (mp != null) {
            Chat.editMessageFor(mp, text, ChatTA.THAUMIC_FINGERRINT);
        }
    }
    
    static {
        THAUMIC_FINGERRINT = new Chat.ChatFingerprint(72736543930143571L);
    }
}
