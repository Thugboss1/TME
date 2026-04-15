// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.text.translation.I18n;
import com.rwtema.extrautils2.villagers.XUVillagerCareer;
import java.util.List;
import net.minecraftforge.fml.common.registry.VillagerRegistry;

public abstract class VillagerEntry<T extends VillagerRegistry.VillagerProfession> extends Entry<T>
{
    public List<XUVillagerCareer> careers;
    
    public VillagerEntry(final String name) {
        super(name);
    }
    
    @Override
    public String getDisplayName(final int meta) {
        return I18n.func_74838_a("entity.Villager." + this.careers.get(meta % this.careers.size()).getName());
    }
    
    @Override
    public void postInit() {
        CompatHelper112.register((IForgeRegistryEntry)this.value);
        this.careers = this.getCareers();
    }
    
    public abstract List<XUVillagerCareer> getCareers();
    
    public XUVillagerCareer newCareer(final String name) {
        return new XUVillagerCareer(this.value, name);
    }
}
