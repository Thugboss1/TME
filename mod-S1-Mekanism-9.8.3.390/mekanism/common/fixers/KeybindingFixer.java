// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.fixers;

import org.apache.logging.log4j.LogManager;
import mekanism.common.util.LangUtils;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import org.apache.logging.log4j.Logger;

public class KeybindingFixer
{
    private static final Logger LOGGER;
    
    public static void runFix(final NBTTagCompound compound) {
        remapKey(compound, "key_Mekanism Item Mode Switch", "mekanism.key.mode");
        remapKey(compound, "key_Mekanism Armor Mode Switch", "mekanism.key.armorMode");
        remapKey(compound, "key_Mekanism Feet Mode Switch", "mekanism.key.feetMode");
        remapKey(compound, "key_Mekanism Voice", "mekanism.key.voice");
    }
    
    private static void remapKey(@Nonnull final NBTTagCompound compound, final String oldKey, final String langKey) {
        final String newKey = "key_" + langKey;
        if (compound.func_74764_b(oldKey)) {
            KeybindingFixer.LOGGER.info("Remapping {} to {}", (Object)oldKey, (Object)langKey);
            compound.func_74778_a(newKey, compound.func_74779_i(oldKey));
            compound.func_82580_o(oldKey);
        }
        try {
            final String translated = "key_Mekanism " + LangUtils.localize(langKey);
            if (compound.func_74764_b(translated)) {
                KeybindingFixer.LOGGER.info("Remapping {} to {}", (Object)translated, (Object)langKey);
                compound.func_74778_a(newKey, compound.func_74779_i(translated));
                compound.func_82580_o(translated);
            }
        }
        catch (final Exception e) {
            KeybindingFixer.LOGGER.error("Remap error", (Throwable)e);
        }
    }
    
    static {
        LOGGER = LogManager.getLogger("Mekanism KeybindingFixer");
    }
}
