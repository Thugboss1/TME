// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.util;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class ThermalFoundationHelper
{
    private ThermalFoundationHelper() {
    }
    
    public static void addBlacklistEntry(final ItemStack entry) {
        if (entry.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("entry", (NBTBase)new NBTTagCompound());
        entry.func_77955_b(toSend.func_74775_l("entry"));
        FMLInterModComms.sendMessage("thermalfoundation", "AddLexiconBlacklistEntry", toSend);
    }
    
    public static void removeBlacklistEntry(final ItemStack entry) {
        if (entry.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("entry", (NBTBase)new NBTTagCompound());
        entry.func_77955_b(toSend.func_74775_l("entry"));
        FMLInterModComms.sendMessage("thermalfoundation", "RemoveLexiconBlacklistEntry", toSend);
    }
}
