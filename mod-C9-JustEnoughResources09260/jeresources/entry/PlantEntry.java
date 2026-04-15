// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.entry;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.item.Item;
import jeresources.util.MapKeys;
import java.util.LinkedHashMap;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import jeresources.util.SeedHelper;
import net.minecraft.block.state.IBlockState;
import jeresources.api.drop.PlantDrop;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.IPlantable;

public class PlantEntry
{
    private IPlantable plant;
    private ItemStack plantStack;
    private Map<String, PlantDrop> drops;
    private int totalWeight;
    private IBlockState soil;
    
    public static PlantEntry registerGrass() {
        final List<PlantDrop> seeds = SeedHelper.getSeeds();
        final PlantEntry plantEntry;
        final PlantEntry grass = plantEntry = new PlantEntry(new ItemStack((Block)Blocks.field_150329_H, 1, 1), (PlantDrop[])seeds.toArray(new PlantDrop[seeds.size()]));
        plantEntry.totalWeight *= 8;
        return grass;
    }
    
    public IBlockState getSoil() {
        return this.soil;
    }
    
    public void setSoil(final IBlockState soil) {
        this.soil = soil;
    }
    
    public PlantEntry(final ItemStack itemStack, final IPlantable plant, final PlantDrop... drops) {
        this.drops = new LinkedHashMap<String, PlantDrop>();
        this.totalWeight = 0;
        this.soil = null;
        this.plantStack = itemStack;
        this.plant = plant;
        for (final PlantDrop entry : drops) {
            this.totalWeight += entry.getWeight();
            final String key = MapKeys.getKey(entry.getDrop());
            if (key != null) {
                this.drops.put(key, entry);
            }
        }
    }
    
    public PlantEntry(final ItemStack itemStack, final PlantDrop... drops) {
        this(itemStack, (IPlantable)null, drops);
    }
    
    public <T extends Item & IPlantable> PlantEntry(final T plant, final PlantDrop... drops) {
        this(new ItemStack((Item)plant), plant, drops);
    }
    
    public void add(final PlantDrop entry) {
        final String key = MapKeys.getKey(entry.getDrop());
        if (!this.drops.containsKey(key)) {
            return;
        }
        this.drops.put(key, new PlantDrop(entry.getDrop(), this.totalWeight + entry.getWeight()));
    }
    
    public IPlantable getPlant() {
        return this.plant;
    }
    
    public ItemStack getPlantItemStack() {
        return this.plantStack;
    }
    
    public List<PlantDrop> getDrops() {
        return new ArrayList<PlantDrop>(this.drops.values());
    }
    
    public List<ItemStack> getLootDropStacks() {
        return this.getDrops().stream().map((Function<? super Object, ?>)PlantDrop::getDrop).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
    }
    
    public PlantDrop getDrop(final ItemStack itemStack) {
        return this.drops.get(MapKeys.getKey(itemStack));
    }
    
    public int getTotalWeight() {
        return this.totalWeight;
    }
}
