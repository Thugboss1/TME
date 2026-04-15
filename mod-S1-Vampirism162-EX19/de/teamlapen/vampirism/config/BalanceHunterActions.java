// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.config;

import de.teamlapen.vampirism.VampirismMod;
import java.io.File;
import de.teamlapen.lib.lib.config.DefaultInt;
import de.teamlapen.lib.lib.config.DefaultBoolean;
import de.teamlapen.lib.lib.config.DefaultDouble;
import de.teamlapen.lib.lib.config.BalanceValues;

public class BalanceHunterActions extends BalanceValues
{
    @DefaultDouble(value = 0.3, minValue = 0.0, comment = "If disguised the detection radius of mobs will be multiplied by this")
    public double DISGUISE_VISIBILITY_MOD;
    @DefaultBoolean(true)
    public boolean DISGUISE_ENABLED;
    @DefaultInt(value = 1024, minValue = 1, comment = "Squared distance as of which a disguised hunter is invisible")
    public int DISGUISE_DISTANCE_INVISIBLE_SQ;
    @DefaultInt(value = 2400, minValue = 1, comment = "Duration of Awareness Action")
    public int AWARENESS_DURATION;
    @DefaultInt(value = 1200, minValue = 1, comment = "Cooldown of Awareness Action")
    public int AWARENESS_COOLDOWN;
    @DefaultBoolean(true)
    public boolean AWARENESS_ENABLED;
    @DefaultInt(value = 24, minValue = 0, maxValue = 50, comment = "Radius in which vampires should be detected")
    public int AWARENESS_RADIUS;
    
    public BalanceHunterActions(final File directory) {
        super("hunter_player_actions", directory);
    }
    
    @Override
    protected boolean shouldUseAlternate() {
        return VampirismMod.isRealism();
    }
}
