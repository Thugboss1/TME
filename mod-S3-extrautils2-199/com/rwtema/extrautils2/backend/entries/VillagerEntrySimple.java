// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraftforge.fml.common.registry.VillagerRegistry;

public abstract class VillagerEntrySimple extends VillagerEntry<VillagerRegistry.VillagerProfession>
{
    private final String villager_name;
    private String texture;
    
    public VillagerEntrySimple(final String name) {
        this(name, name);
    }
    
    public VillagerEntrySimple(final String name, final String texture) {
        super("villager_" + name);
        this.villager_name = name;
        this.texture = texture;
    }
    
    public VillagerRegistry.VillagerProfession initValue() {
        return CompatHelper112.getVillagerProfession(this.villager_name, this.texture);
    }
}
