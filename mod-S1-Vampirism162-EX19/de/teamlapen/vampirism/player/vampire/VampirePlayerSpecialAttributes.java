// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire;

import de.teamlapen.vampirism.api.entity.factions.IFaction;

public class VampirePlayerSpecialAttributes
{
    public boolean disguised;
    public IFaction disguisedAs;
    public boolean avoided_by_creepers;
    public boolean bat;
    public boolean blood_vision;
    public boolean half_invulnerable;
    public boolean increasedVampireFogDistance;
    public boolean waterResistance;
    public boolean advanced_biter;
    private int jump_boost;
    public boolean garlic_blood_vision;
    
    public VampirePlayerSpecialAttributes() {
        this.disguised = false;
        this.disguisedAs = null;
        this.avoided_by_creepers = false;
        this.bat = false;
        this.blood_vision = false;
        this.half_invulnerable = false;
        this.advanced_biter = false;
        this.jump_boost = 0;
    }
    
    public int getJumpBoost() {
        return this.jump_boost;
    }
    
    public void setJumpBoost(final int jump_boost) {
        this.jump_boost = ((jump_boost >= 0 && jump_boost < 10) ? jump_boost : 0);
    }
}
