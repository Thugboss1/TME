// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api;

import net.minecraft.world.biome.Biome;

public class ApiaryModifiers
{
    public float territory;
    public float mutation;
    public float lifespan;
    public float production;
    public float flowering;
    public float geneticDecay;
    public boolean isSealed;
    public boolean isSelfLighted;
    public boolean isSunlightSimulated;
    public boolean isAutomated;
    public boolean isCollectingPollen;
    public Biome biomeOverride;
    public float energy;
    public float temperature;
    public float humidity;
    
    public ApiaryModifiers() {
        this.territory = 1.0f;
        this.mutation = 1.0f;
        this.lifespan = 1.0f;
        this.production = 1.0f;
        this.flowering = 0.0f;
        this.geneticDecay = 1.0f;
        this.isSealed = false;
        this.isSelfLighted = false;
        this.isSunlightSimulated = false;
        this.isAutomated = false;
        this.isCollectingPollen = false;
        this.biomeOverride = null;
        this.energy = 3.0f;
        this.temperature = 0.0f;
        this.humidity = 0.0f;
    }
}
