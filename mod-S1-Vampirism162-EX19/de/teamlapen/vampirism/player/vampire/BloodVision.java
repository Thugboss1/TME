// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire;

import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampireVision;

public class BloodVision implements IVampireVision
{
    @Override
    public String getUnlocName() {
        return "text.vampirism.skill.blood_vision";
    }
    
    @Override
    public void onActivated(final IVampirePlayer player) {
        ((VampirePlayer)player).getSpecialAttributes().blood_vision = true;
    }
    
    @Override
    public void onDeactivated(final IVampirePlayer player) {
        ((VampirePlayer)player).getSpecialAttributes().blood_vision = false;
    }
    
    @Override
    public void onUpdate(final IVampirePlayer player) {
    }
}
