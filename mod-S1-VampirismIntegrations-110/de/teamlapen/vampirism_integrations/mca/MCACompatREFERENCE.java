// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca;

import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.SoundEvent;

public class MCACompatREFERENCE
{
    @GameRegistry.ObjectHolder("vampirism:player.bite")
    static final SoundEvent player_bite;
    @GameRegistry.ObjectHolder("vampirism:pitchfork")
    static final Item pitchfork;
    static final int REFRESH_GARLIC_TICKS = 40;
    static final int REFRESH_SUNDAMAGE_TICKS = 8;
    
    static {
        player_bite = null;
        pitchfork = null;
    }
}
