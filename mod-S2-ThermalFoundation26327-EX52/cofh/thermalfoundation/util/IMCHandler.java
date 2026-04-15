// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.util;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.util.List;

public class IMCHandler
{
    public static final IMCHandler INSTANCE;
    
    public void handleIMC(final List<FMLInterModComms.IMCMessage> messages) {
        for (final FMLInterModComms.IMCMessage theMessage : messages) {
            try {
                if (!theMessage.isNBTMessage()) {
                    continue;
                }
                final NBTTagCompound theNBT = theMessage.getNBTValue();
                if (theMessage.key.equalsIgnoreCase("AddLexiconBlacklistEntry")) {
                    LexiconManager.addBlacklistEntry(new ItemStack(theNBT.func_74775_l("entry")));
                }
                else if (theMessage.key.equalsIgnoreCase("RemoveLexiconBlacklistEntry")) {
                    LexiconManager.removeBlacklistEntry(new ItemStack(theNBT.func_74775_l("entry")));
                }
                else {
                    ThermalFoundation.LOG.warn("Thermal Foundation received an invalid IMC from " + theMessage.getSender() + "! Key was " + theMessage.key);
                }
            }
            catch (final Exception e) {
                ThermalFoundation.LOG.error("Thermal Foundation received a broken IMC from " + theMessage.getSender() + "!", (Throwable)e);
            }
        }
    }
    
    static {
        INSTANCE = new IMCHandler();
    }
}
