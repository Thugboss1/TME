// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.Set;
import com.google.common.collect.Sets;
import java.util.Collection;
import WayofTime.bloodmagic.util.BMLog;
import java.util.function.Function;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.minecraftforge.common.config.Configuration;
import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;
import java.util.List;
import java.util.Map;
import net.minecraft.util.DamageSource;

public class RitualManager
{
    public static final DamageSource RITUAL_DAMAGE;
    private final Map<String, Ritual> rituals;
    private final Map<Ritual, String> ritualsReverse;
    private final List<Ritual> sortedRituals;
    private final Map<String, ImperfectRitual> imperfectRituals;
    private final Map<ImperfectRitual, String> imperfectRitualsReverse;
    private final Configuration config;
    
    public RitualManager(final Configuration config) {
        this.rituals = Maps.newTreeMap();
        this.ritualsReverse = Maps.newHashMap();
        this.sortedRituals = Lists.newArrayList();
        this.imperfectRituals = Maps.newTreeMap();
        this.imperfectRitualsReverse = Maps.newHashMap();
        this.config = config;
    }
    
    public void discover(final ASMDataTable dataTable) {
        final Set<ASMDataTable.ASMData> data = dataTable.getAll(RitualRegister.class.getName());
        for (final ASMDataTable.ASMData found : data) {
            try {
                final Class<?> discoveredClass = Class.forName(found.getClassName());
                if (!Ritual.class.isAssignableFrom(discoveredClass)) {
                    throw new BadRitualException("Annotated class " + found.getClassName() + " does not inherit from " + Ritual.class.getName());
                }
                final Class<? extends Ritual> ritualClass = discoveredClass.asSubclass(Ritual.class);
                final RitualRegister ritualRegister = ritualClass.getAnnotation(RitualRegister.class);
                final String id = ritualRegister.value();
                final Ritual ritual = ((Function)ritualRegister.factory().newInstance()).apply(ritualClass);
                if (ritual == null) {
                    BMLog.DEFAULT.error("Error creating ritual instance for {}.", id);
                }
                else {
                    this.rituals.put(id, ritual);
                    this.ritualsReverse.put(ritual, id);
                    BMLog.DEBUG.info("Registered ritual {}", id);
                }
            }
            catch (final ClassNotFoundException | InstantiationException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        final Set<ASMDataTable.ASMData> imperfectData = dataTable.getAll(RitualRegister.Imperfect.class.getName());
        for (final ASMDataTable.ASMData found2 : imperfectData) {
            try {
                final Class<?> discoveredClass2 = Class.forName(found2.getClassName());
                if (!ImperfectRitual.class.isAssignableFrom(discoveredClass2)) {
                    throw new BadRitualException("Annotated class " + found2.getClassName() + " does not inherit from " + ImperfectRitual.class.getName());
                }
                final Class<? extends ImperfectRitual> ritualClass2 = discoveredClass2.asSubclass(ImperfectRitual.class);
                final RitualRegister.Imperfect ritualRegister2 = ritualClass2.getAnnotation(RitualRegister.Imperfect.class);
                final String id2 = ritualRegister2.value();
                final ImperfectRitual ritual2 = ((Function)ritualRegister2.factory().newInstance()).apply(ritualClass2);
                if (ritual2 == null) {
                    BMLog.DEFAULT.error("Error creating imperfect ritual instance for {}.", id2);
                }
                else {
                    this.imperfectRituals.put(id2, ritual2);
                    this.imperfectRitualsReverse.put(ritual2, id2);
                    BMLog.DEBUG.info("Registered imperfect ritual {}", id2);
                }
            }
            catch (final ClassNotFoundException | InstantiationException | IllegalAccessException e2) {
                e2.printStackTrace();
            }
        }
        this.syncConfig();
        this.sortedRituals.addAll(this.rituals.values());
        this.sortedRituals.sort((o1, o2) -> {
            final Set<RitualComponent> components = Sets.newHashSet();
            o1.gatherComponents(components::add);
            final int initialSize = components.size();
            components.clear();
            o2.gatherComponents(components::add);
            return Integer.compare(initialSize, components.size());
        });
    }
    
    public Ritual getRitual(final String id) {
        return this.rituals.get(id);
    }
    
    public String getId(final Ritual ritual) {
        return this.ritualsReverse.get(ritual);
    }
    
    public ImperfectRitual getImperfectRitual(final IBlockState state) {
        for (final ImperfectRitual ritual : this.imperfectRituals.values()) {
            if (ritual.getBlockRequirement().test(state)) {
                return ritual;
            }
        }
        return null;
    }
    
    public String getId(final ImperfectRitual ritual) {
        return this.imperfectRitualsReverse.get(ritual);
    }
    
    public Collection<Ritual> getRituals() {
        return this.rituals.values();
    }
    
    public Collection<ImperfectRitual> getImperfectRituals() {
        return this.imperfectRituals.values();
    }
    
    public List<Ritual> getSortedRituals() {
        return this.sortedRituals;
    }
    
    public void syncConfig() {
        this.config.addCustomCategoryComment("rituals", "Toggles for all rituals");
        this.rituals.forEach((k, v) -> this.config.getBoolean(k, "rituals", true, "Enable the " + k + " ritual."));
        this.imperfectRituals.forEach((k, v) -> this.config.getBoolean(k, "rituals.imperfect", true, "Enable the " + k + " imperfect ritual."));
        this.config.save();
    }
    
    public boolean enabled(final String id, final boolean imperfect) {
        return id != null && this.config.getBoolean(id, "rituals" + (imperfect ? ".imperfect" : ""), true, "");
    }
    
    public Configuration getConfig() {
        return this.config;
    }
    
    static {
        RITUAL_DAMAGE = new DamageSource("ritual_damage").func_76348_h();
    }
    
    public static class BadRitualException extends RuntimeException
    {
        public BadRitualException(final String message) {
            super(message);
        }
    }
}
