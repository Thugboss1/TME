// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.critereon.DamageSourcePredicate;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/dataObjects/DamageSourceData", classExplaination = "These are the functions which can be called on a DamageSourceData object.")
public class DamageSourceData
{
    private Boolean isProjectile;
    private Boolean isExplosion;
    private Boolean bypassesArmor;
    private Boolean bypassesInvulnerability;
    private Boolean bypassesMagic;
    private Boolean isFire;
    private Boolean isMagic;
    private final EntityData immediateSourceData;
    private final EntityData sourceData;
    private String damageType;
    
    public DamageSourceData() {
        this.immediateSourceData = new EntityData();
        this.sourceData = new EntityData();
    }
    
    public DamageSourcePredicate buildPredicate() throws Exception {
        return new DamageSourcePredicateExtended(this.isProjectile, this.isExplosion, this.bypassesArmor, this.bypassesInvulnerability, this.bypassesMagic, this.isFire, this.isMagic, this.immediateSourceData.buildPredicate(), this.sourceData.buildPredicate(), this.damageType);
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the EntityData object for the immediate source entity (This would be for things like projectiles.) so functions can be called on it.")
    public EntityData getImmediateSourceData() {
        return this.immediateSourceData;
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the EntityData object for the source entity (This would be for the player/skeleton/etc.) so functions can be called on it.")
    public EntityData getSourceData() {
        return this.sourceData;
    }
    
    @ScriptMethodDocumentation(args = "boolean", usage = "true/false", notes = "Sets if the damage source is a projectile.")
    public void isProjectile(final boolean bool) {
        this.isProjectile = bool;
    }
    
    @ScriptMethodDocumentation(args = "boolean", usage = "true/false", notes = "Sets if the damage source is an explosion.")
    public void isExplosion(final boolean bool) {
        this.isExplosion = bool;
    }
    
    @ScriptMethodDocumentation(args = "boolean", usage = "true/false", notes = "Sets if the damage source bypasses armor.")
    public void bypassesArmor(final boolean bool) {
        this.bypassesArmor = true;
    }
    
    @ScriptMethodDocumentation(args = "boolean", usage = "true/false", notes = "Sets if the damage source bypasses invulerability.")
    public void bypassesInvulnerability(final boolean bool) {
        this.bypassesInvulnerability = bool;
    }
    
    @ScriptMethodDocumentation(args = "boolean", usage = "true/false", notes = "Sets if the damage source bypasses magic.")
    public void bypassesMagic(final boolean bool) {
        this.bypassesMagic = bool;
    }
    
    @ScriptMethodDocumentation(args = "boolean", usage = "true/false", notes = "Sets if the damage source is fire.")
    public void isFire(final boolean bool) {
        this.isFire = bool;
    }
    
    @ScriptMethodDocumentation(args = "boolean", usage = "true/false", notes = "Sets if the damage source is magic.")
    public void isMagic(final boolean bool) {
        this.isMagic = bool;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "damage type", notes = "Sets the damage type string used to construct the DamageSource. Vanilla examples include \"inFire\", \"outOfWorld\", \"cactus\", \"drown\", \"starve\"")
    public void damageType(final String type) {
        this.damageType = type;
    }
}
