// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.handler;

import com.google.common.collect.UnmodifiableIterator;
import vazkii.botania.common.item.equipment.bauble.ItemMagnetRing;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import com.google.common.collect.ImmutableList;

public final class IMCHandler
{
    public static void processMessages(final ImmutableList<FMLInterModComms.IMCMessage> messageList) {
        for (final FMLInterModComms.IMCMessage message : messageList) {
            if (message != null && message.key != null && message.key.equals("blackListItem") && message.isStringMessage()) {
                final String value = message.getStringValue();
                ItemMagnetRing.addItemToBlackList(value);
            }
        }
    }
}
