// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.handler;

import net.minecraftforge.common.config.Property;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.ArrayList;
import net.minecraftforge.common.config.Configuration;
import vazkii.botania.api.lexicon.LexiconPage;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.common.lexicon.page.PageShedding;
import java.util.Objects;
import net.minecraft.entity.EntityList;
import java.util.Iterator;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.entity.living.LivingEvent;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botania")
public final class SheddingHandler
{
    private static final List<ShedPattern> patterns;
    private static final List<ShedPattern> defaultPatterns;
    
    private SheddingHandler() {
    }
    
    @SubscribeEvent
    public static void onLivingUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving().field_70170_p.field_72995_K) {
            return;
        }
        final ShedPattern pattern = getShedPattern((Entity)event.getEntityLiving());
        if (pattern != null && event.getEntityLiving().field_70170_p.field_73012_v.nextInt(pattern.getRate()) == 0) {
            event.getEntityLiving().func_70099_a(pattern.getItemStack(), 0.0f);
        }
    }
    
    private static ShedPattern getShedPattern(final Entity entity) {
        for (final ShedPattern pattern : SheddingHandler.patterns) {
            if (pattern.EntityClass.isInstance(entity)) {
                return pattern;
            }
        }
        return null;
    }
    
    public static boolean hasShedding() {
        return SheddingHandler.patterns.size() > 0;
    }
    
    public static void addToLexicon() {
        if (!hasShedding()) {
            return;
        }
        final int i = 1;
        for (final ShedPattern pattern : SheddingHandler.patterns) {
            final PageShedding page = new PageShedding(String.valueOf(i), Objects.toString(EntityList.func_191306_a(pattern.EntityClass)), pattern.lexiconSize, pattern.getItemStack());
            LexiconData.shedding.addPage(page);
        }
    }
    
    public static void loadFromConfig(final Configuration config) {
        final ArrayList<String> defaultNames = new ArrayList<String>();
        for (final ShedPattern pattern : SheddingHandler.defaultPatterns) {
            loadFromConfig(config, pattern.getEntityString(), pattern);
            defaultNames.add(pattern.getEntityString());
        }
        for (final Map.Entry<ResourceLocation, EntityEntry> entry : ForgeRegistries.ENTITIES.getEntries()) {
            if (EntityLiving.class.isAssignableFrom(entry.getValue().getEntityClass())) {
                final String name = entry.getKey().toString();
                if (defaultNames.contains(name)) {
                    continue;
                }
                loadFromConfig(config, name, null);
            }
        }
    }
    
    private static void loadFromConfig(final Configuration config, final String key, final ShedPattern defaultPattern) {
        String itemName = "";
        int metadata = 0;
        int rate = -1;
        int lexiconSize = 40;
        if (defaultPattern != null) {
            itemName = ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)defaultPattern.getItemStack().func_77973_b())).toString();
            metadata = defaultPattern.getItemStack().func_77952_i();
            rate = defaultPattern.rate;
            lexiconSize = defaultPattern.lexiconSize;
        }
        final Property prop = config.get("Shedding", key + ".item", itemName);
        prop.setComment("Configuration of Shedding for " + key);
        itemName = prop.getString();
        rate = config.get("Shedding", key + ".rate", rate).getInt();
        metadata = config.get("Shedding", key + ".metadata", metadata).getInt();
        lexiconSize = config.get("Shedding", key + ".lexiconDisplaySize", lexiconSize).getInt();
        if (itemName != null && Item.field_150901_e.func_82594_a((Object)new ResourceLocation(itemName)) != null && rate != -1) {
            SheddingHandler.patterns.add(new ShedPattern(EntityList.getClass(new ResourceLocation(key)), new ItemStack((Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(itemName)), 1, metadata), rate, lexiconSize));
        }
    }
    
    static {
        patterns = new ArrayList<ShedPattern>();
        defaultPatterns = new ArrayList<ShedPattern>();
    }
    
    private static class ShedPattern
    {
        private final Class EntityClass;
        private final ItemStack itemStack;
        private final int rate;
        private final int lexiconSize;
        
        public ShedPattern(final Class EntityClass, final ItemStack itemStack, final int rate, final int lexiconSize) {
            this.EntityClass = EntityClass;
            this.itemStack = itemStack;
            this.rate = rate;
            this.lexiconSize = lexiconSize;
        }
        
        public ItemStack getItemStack() {
            return this.itemStack.func_77946_l();
        }
        
        public int getRate() {
            return this.rate;
        }
        
        public String getEntityString() {
            return Objects.toString(EntityList.func_191306_a(this.EntityClass));
        }
    }
}
