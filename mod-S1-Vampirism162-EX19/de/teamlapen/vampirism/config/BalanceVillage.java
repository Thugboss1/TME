// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.config;

import de.teamlapen.vampirism.VampirismMod;
import java.io.File;
import de.teamlapen.lib.lib.config.DefaultBoolean;
import de.teamlapen.lib.lib.config.BalanceValues;

public class BalanceVillage extends BalanceValues
{
    @DefaultBoolean(value = true, comment = "If grass should slowly be replaced by cursed earths if vampire village")
    public boolean REPLACE_BLOCKS;
    
    public BalanceVillage(final File directory) {
        super("village", directory);
    }
    
    @Override
    protected boolean shouldUseAlternate() {
        return VampirismMod.isRealism();
    }
}
