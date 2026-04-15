// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Collections;

public class PluginFamiliarFauna extends PluginTEBase
{
    public static final String MOD_ID = "familiarfauna";
    public static final String MOD_NAME = "Familiar Fauna";
    
    public PluginFamiliarFauna() {
        super("familiarfauna", "Familiar Fauna");
    }
    
    @Override
    public void initializeDelegate() {
        CentrifugeManager.addDefaultMobRecipe("familiarfauna:familiarfauna.deer", Collections.singletonList(this.getItemStack("venison_raw", 3)), Collections.singletonList(70), 2);
        CentrifugeManager.addDefaultMobRecipe("familiarfauna:familiarfauna.snail", Collections.singletonList(this.getItemStack("snail_shell")), Collections.singletonList(50), 2);
    }
}
