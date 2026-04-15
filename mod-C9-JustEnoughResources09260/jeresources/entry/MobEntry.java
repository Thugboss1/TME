// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.entry;

import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Iterator;
import jeresources.util.TranslationHelper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.function.Function;
import net.minecraft.item.ItemStack;
import jeresources.util.LootTableHelper;
import net.minecraft.world.storage.loot.LootTable;
import jeresources.util.MobHelper;
import java.util.TreeSet;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import jeresources.api.conditionals.LightLevel;
import jeresources.api.drop.LootDrop;
import java.util.Set;
import net.minecraft.entity.EntityLivingBase;

public class MobEntry
{
    private EntityLivingBase entity;
    private Set<LootDrop> drops;
    private LightLevel lightLevel;
    private List<String> biomes;
    private int minExp;
    private int maxExp;
    
    public MobEntry(final EntityLivingBase entity, final LightLevel lightLevel, final int minExp, final int maxExp, final String[] biomes, final LootDrop... drops) {
        this.entity = entity;
        this.lightLevel = lightLevel;
        (this.biomes = new ArrayList<String>()).addAll(Arrays.asList(biomes));
        (this.drops = new TreeSet<LootDrop>()).addAll(Arrays.asList(drops));
        this.maxExp = maxExp;
        this.minExp = minExp;
    }
    
    public MobEntry(final EntityLivingBase entity, final LightLevel lightLevel, final String[] biomes, final LootDrop... drops) {
        this(entity, lightLevel, 0, 0, biomes, drops);
        final int expDrop = MobHelper.getExpDrop(this);
        this.minExp = expDrop;
        this.maxExp = expDrop;
    }
    
    public MobEntry(final EntityLivingBase entity, final LightLevel lightLevel, final int exp, final String[] biomes, final LootDrop... drops) {
        this(entity, lightLevel, exp, exp, biomes, drops);
    }
    
    public MobEntry(final EntityLivingBase entity, final LightLevel lightLevel, final int exp, final LootDrop... drops) {
        this(entity, lightLevel, exp, exp, drops);
    }
    
    public MobEntry(final EntityLivingBase entity, final LightLevel lightLevel, final int minExp, final int maxExp, final LootDrop... drops) {
        this.entity = entity;
        this.lightLevel = lightLevel;
        (this.biomes = new ArrayList<String>()).add("jer.any");
        (this.drops = new TreeSet<LootDrop>()).addAll(Arrays.asList(drops));
        this.maxExp = maxExp;
        this.minExp = minExp;
    }
    
    public MobEntry(final EntityLivingBase entity, final LightLevel lightLevel, final LootDrop... drops) {
        this(entity, lightLevel, 0, 0, drops);
        final int expDrop = MobHelper.getExpDrop(this);
        this.minExp = expDrop;
        this.maxExp = expDrop;
    }
    
    public MobEntry(final EntityLivingBase entity, final LootDrop... drops) {
        this(entity, LightLevel.any, drops);
    }
    
    public MobEntry(final EntityLivingBase entity, final LootTable lootTable) {
        this(entity, LightLevel.any, new LootDrop[0]);
        this.drops.addAll(LootTableHelper.toDrops(lootTable));
    }
    
    public MobEntry(final EntityLivingBase entity) {
        this(entity, LightLevel.any, new LootDrop[0]);
    }
    
    public EntityLivingBase getEntity() {
        return this.entity;
    }
    
    public String getMobName() {
        return MobHelper.getExpandedName(this);
    }
    
    public LootDrop[] getDrops() {
        return this.drops.toArray(new LootDrop[this.drops.size()]);
    }
    
    public List<ItemStack> getDropsItemStacks() {
        return this.drops.stream().map((Function<? super Object, ?>)LootDrop::getDrops).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
    }
    
    public String[] getBiomes() {
        final String[] translatedBiomes = new String[this.biomes.size()];
        for (int i = 0; i < this.biomes.size(); ++i) {
            translatedBiomes[i] = TranslationHelper.translateToLocal(this.biomes.get(i));
        }
        return translatedBiomes;
    }
    
    public boolean addDrop(final LootDrop item) {
        for (final LootDrop drop : this.drops) {
            if (drop.item.func_77969_a(item.item)) {
                return false;
            }
        }
        this.drops.add(item);
        return true;
    }
    
    public void addDrops(final LootDrop... drops) {
        for (final LootDrop drop : drops) {
            this.addDrop(drop);
        }
    }
    
    public void addDrops(final Collection<LootDrop> drops) {
        drops.stream().filter(Objects::nonNull).forEach(this::addDrop);
    }
    
    public LightLevel getLightLevel() {
        return this.lightLevel;
    }
    
    public String getExp() {
        return this.minExp + ((this.maxExp == this.minExp) ? "" : (" - " + this.maxExp));
    }
}
