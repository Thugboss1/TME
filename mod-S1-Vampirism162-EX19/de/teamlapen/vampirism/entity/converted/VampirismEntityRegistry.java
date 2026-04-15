// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.converted;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.Set;
import com.google.common.collect.Sets;
import com.google.common.collect.Maps;
import de.teamlapen.vampirism.api.entity.BiteableEntry;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import de.teamlapen.vampirism.api.entity.convertible.IConvertedCreature;
import de.teamlapen.vampirism.api.entity.IExtendedCreatureVampirism;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.HashMap;
import java.util.function.Function;
import de.teamlapen.vampirism.api.entity.convertible.IConvertingHandler;
import net.minecraft.entity.EntityCreature;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.IVampirismEntityRegistry;

public class VampirismEntityRegistry implements IVampirismEntityRegistry
{
    @Nullable
    private static BiteableEntryManager biteableEntryManager;
    private final Map<ResourceLocation, Integer> bloodValues;
    private final Map<ResourceLocation, Integer> overridingValues;
    private final Map<Class<? extends EntityCreature>, IConvertingHandler> convertibles;
    private final Map<Class<? extends EntityCreature>, String> convertibleOverlay;
    private final Map<Class<? extends EntityCreature>, Function> extendedCreatureConstructors;
    private final String TAG = "VampirismEntityRegistry";
    private boolean finished;
    private ICreateDefaultConvertingHandler defaultConvertingHandlerCreator;
    
    public VampirismEntityRegistry() {
        this.bloodValues = new HashMap<ResourceLocation, Integer>();
        this.overridingValues = new HashMap<ResourceLocation, Integer>();
        this.convertibles = new HashMap<Class<? extends EntityCreature>, IConvertingHandler>();
        this.convertibleOverlay = new HashMap<Class<? extends EntityCreature>, String>();
        this.extendedCreatureConstructors = new HashMap<Class<? extends EntityCreature>, Function>();
        this.finished = false;
    }
    
    public static BiteableEntryManager getBiteableEntryManager() {
        return VampirismEntityRegistry.biteableEntryManager;
    }
    
    @Override
    public void addBloodValue(final ResourceLocation entityId, final int value) {
        this.bloodValues.put(entityId, value);
    }
    
    @Override
    public void addBloodValues(final Map<ResourceLocation, Integer> values) {
        this.bloodValues.putAll(values);
    }
    
    @Override
    public void addConvertible(final Class<? extends EntityCreature> clazz, final String overlay_loc) {
        this.addConvertible(clazz, overlay_loc, (IConvertingHandler)null);
    }
    
    @Override
    public void addConvertible(final Class<? extends EntityCreature> clazz, final String overlay_loc, final IConvertingHandler.IDefaultHelper helper) {
        this.addConvertible(clazz, overlay_loc, this.defaultConvertingHandlerCreator.create(helper));
    }
    
    @Override
    public void addConvertible(final Class<? extends EntityCreature> clazz, final String overlay_loc, final IConvertingHandler handler) {
        this.convertibles.put(clazz, handler);
        if (FMLCommonHandler.instance().getSide().isClient() && overlay_loc != null) {
            this.convertibleOverlay.put(clazz, overlay_loc);
        }
    }
    
    @Override
    public <T extends EntityCreature> void addCustomExtendedCreature(final Class<? extends T> clazz, final Function<T, IExtendedCreatureVampirism> constructor) {
        this.extendedCreatureConstructors.put(clazz, constructor);
    }
    
    @Nullable
    @Override
    public IConvertedCreature convert(final EntityCreature entity) {
        final ResourceLocation id = EntityList.func_191301_a((Entity)entity);
        final BiteableEntry b = VampirismEntityRegistry.biteableEntryManager.get(id);
        if (b != null && b.convertingHandler != null) {
            return b.convertingHandler.createFrom(entity);
        }
        VampirismMod.log.w("VampirismEntityRegistry", "Failed to find convertible entry for %s", entity);
        return null;
    }
    
    public void finishRegistration() {
        if (this.finished) {
            return;
        }
        final Map<ResourceLocation, BiteableEntry> biteables = Maps.newHashMap();
        final Set<ResourceLocation> blacklist = Sets.newHashSet();
        this.bloodValues.putAll(this.overridingValues);
        float bloodValueMultiplier = 1.0f;
        final Integer i = this.bloodValues.get(new ResourceLocation("multiplier"));
        if (i != null) {
            bloodValueMultiplier = i / 10.0f;
        }
        final IConvertingHandler defaultHandler = this.defaultConvertingHandlerCreator.create(null);
        for (final Map.Entry<Class<? extends EntityCreature>, IConvertingHandler> entry : this.convertibles.entrySet()) {
            final ResourceLocation id = EntityList.func_191306_a((Class)entry.getKey());
            if (id == null) {
                VampirismMod.log.w("VampirismEntityRegistry", "Cannot register convertible %s since there is no EntityString for it", entry.getKey());
            }
            else {
                Integer blood = this.bloodValues.remove(id);
                if (blood == null) {
                    VampirismMod.log.w("VampirismEntityRegistry", "Missing blood value for convertible creature %s (%s)", entry.getKey().getName(), id);
                }
                else {
                    blood = Math.round(blood * bloodValueMultiplier);
                    VampirismMod.log.i("VampirismEntityRegistry", " Registering convertible %s with blood %d and handler %s", entry.getKey().getName(), blood, entry.getValue());
                    final BiteableEntry biteEntry = new BiteableEntry(blood, (entry.getValue() == null) ? defaultHandler : entry.getValue());
                    biteables.put(id, biteEntry);
                }
            }
        }
        for (final Map.Entry<ResourceLocation, Integer> entry2 : this.bloodValues.entrySet()) {
            final int blood2 = Math.abs(Math.round(entry2.getValue() * bloodValueMultiplier));
            if (blood2 == 0) {
                blacklist.add(entry2.getKey());
            }
            else {
                biteables.put(entry2.getKey(), new BiteableEntry(blood2));
            }
        }
        this.bloodValues.clear();
        this.convertibles.clear();
        VampirismEntityRegistry.biteableEntryManager = new BiteableEntryManager(biteables, blacklist);
        this.finished = true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Map<Class<? extends EntityCreature>, String> getConvertibleOverlay() {
        return this.convertibleOverlay;
    }
    
    @Nullable
    @Override
    public <T extends EntityCreature> Function<T, IExtendedCreatureVampirism> getCustomExtendedCreatureConstructor(final T entity) {
        return this.extendedCreatureConstructors.get(entity.getClass());
    }
    
    @Nullable
    @Override
    public BiteableEntry getEntry(final EntityCreature creature) {
        return this.getEntry(EntityList.func_191301_a((Entity)creature));
    }
    
    @Nullable
    @Override
    public BiteableEntry getEntry(final ResourceLocation entity_id) {
        return (VampirismEntityRegistry.biteableEntryManager == null) ? null : VampirismEntityRegistry.biteableEntryManager.get(entity_id);
    }
    
    @Override
    public void overrideBloodValues(final Map<ResourceLocation, Integer> values) {
        this.overridingValues.putAll(values);
    }
    
    public void setDefaultConvertingHandlerCreator(final ICreateDefaultConvertingHandler creator) {
        this.defaultConvertingHandlerCreator = creator;
    }
}
