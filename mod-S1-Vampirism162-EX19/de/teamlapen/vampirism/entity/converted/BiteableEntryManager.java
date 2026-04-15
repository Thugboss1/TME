// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.converted;

import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import net.minecraft.entity.passive.EntityAnimal;
import de.teamlapen.vampirism.config.Configs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityCreature;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.google.common.collect.Maps;
import java.util.Set;
import de.teamlapen.vampirism.api.entity.BiteableEntry;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class BiteableEntryManager
{
    private static final String TAG = "BiteableEntryManager";
    private final Map<ResourceLocation, BiteableEntry> hardcoded;
    private final Map<ResourceLocation, BiteableEntry> dynamic;
    private final Set<ResourceLocation> blacklist;
    private boolean init;
    
    public BiteableEntryManager(final Map<ResourceLocation, BiteableEntry> hardcoded, final Set<ResourceLocation> blacklist) {
        this.dynamic = Maps.newHashMap();
        this.blacklist = Sets.newHashSet();
        this.hardcoded = (Map<ResourceLocation, BiteableEntry>)ImmutableMap.copyOf((Map)hardcoded);
        this.blacklist.addAll(blacklist);
        this.init = false;
    }
    
    public BiteableEntry addDynamic(final ResourceLocation id, final int blood) {
        BiteableEntry existing = this.dynamic.get(id);
        if (existing != null) {
            existing = existing.modifyBloodValue(blood);
        }
        else {
            existing = new BiteableEntry(blood);
        }
        this.dynamic.put(id, existing);
        return existing;
    }
    
    public void addDynamic(final Map<ResourceLocation, Integer> map) {
        for (final Map.Entry<ResourceLocation, Integer> e : map.entrySet()) {
            this.addDynamic(e.getKey(), e.getValue());
        }
    }
    
    @Nullable
    public BiteableEntry calculate(final EntityCreature creature) {
        final ResourceLocation id = EntityList.func_191301_a((Entity)creature);
        if (this.blacklist.contains(id)) {
            return null;
        }
        final BiteableEntry entry = this.get(id);
        if (entry != null) {
            return entry;
        }
        if (!Configs.autoCalculateEntityBlood || !(creature instanceof EntityAnimal) || creature instanceof IVampire) {
            this.blacklist.add(id);
            return null;
        }
        final AxisAlignedBB bb = creature.func_174813_aQ();
        double v = bb.field_72336_d - bb.field_72340_a;
        v *= bb.field_72337_e - bb.field_72338_b;
        v *= bb.field_72334_f - bb.field_72339_c;
        if (creature.func_70631_g_()) {
            v *= 8.0;
        }
        int blood = 0;
        if (v >= 0.3) {
            blood = (int)(v * 10.0);
            blood = Math.min(15, blood);
        }
        if (creature.func_110138_aP() > 50.0f) {
            blood = 0;
        }
        VampirismMod.log.d("BiteableEntryManager", "Calculated size %s and blood value %s for entity %s", Math.round(v * 100.0) / 100.0f, blood, id);
        if (blood == 0) {
            this.blacklist.add(id);
            return null;
        }
        return this.addDynamic(id, blood);
    }
    
    @Nullable
    public BiteableEntry get(final ResourceLocation id) {
        return this.init ? this.dynamic.get(id) : this.hardcoded.get(id);
    }
    
    public Map<ResourceLocation, Integer> getDynamicAll() {
        final Map<ResourceLocation, Integer> map = Maps.newHashMap();
        for (final Map.Entry<ResourceLocation, BiteableEntry> entry : this.dynamic.entrySet()) {
            map.put(entry.getKey(), entry.getValue().blood);
        }
        return map;
    }
    
    public Map<ResourceLocation, Integer> getValuesToSave() {
        final Map<ResourceLocation, Integer> map = Maps.newHashMap();
        for (final Map.Entry<ResourceLocation, BiteableEntry> entry : this.dynamic.entrySet()) {
            if (!this.hardcoded.containsKey(entry.getKey())) {
                map.put(entry.getKey(), entry.getValue().blood);
            }
        }
        return map;
    }
    
    public void initDynamic() {
        this.dynamic.clear();
        this.dynamic.putAll(this.hardcoded);
        this.init = true;
    }
    
    public void resetDynamic() {
        this.init = false;
        this.dynamic.clear();
    }
}
