// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage;

import java.util.function.Predicate;
import forestry.api.storage.IBackpackFilterConfigurable;
import forestry.storage.items.ItemBackpackNaturalist;
import forestry.api.genetics.ISpeciesRoot;
import forestry.core.proxy.Proxies;
import forestry.storage.items.ItemBackpack;
import net.minecraft.item.Item;
import forestry.api.storage.EnumBackpackType;
import javax.annotation.Nullable;
import net.minecraft.util.NonNullList;
import forestry.core.utils.ItemStackUtil;
import com.google.common.base.Preconditions;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import java.util.List;
import forestry.api.storage.IBackpackDefinition;
import java.util.Map;
import forestry.api.storage.IBackpackInterface;

public class BackpackInterface implements IBackpackInterface
{
    private final Map<String, IBackpackDefinition> definitions;
    private final Map<String, List<String>> backpackAcceptedItems;
    
    public BackpackInterface() {
        this.definitions = new HashMap<String, IBackpackDefinition>();
        this.backpackAcceptedItems = new HashMap<String, List<String>>();
    }
    
    public Map<String, List<String>> getBackpackAcceptedItems() {
        return this.backpackAcceptedItems;
    }
    
    @Override
    public void addItemToForestryBackpack(final String backpackUid, final ItemStack itemStack) {
        Preconditions.checkNotNull((Object)backpackUid, (Object)"backpackUid must not be null");
        Preconditions.checkNotNull((Object)itemStack, (Object)"itemStack must not be null");
        Preconditions.checkArgument(!itemStack.func_190926_b(), (Object)"itemStack must not be empty");
        final String stringForItemStack = ItemStackUtil.getStringForItemStack(itemStack);
        if (stringForItemStack != null) {
            final List<String> acceptedItems = this.backpackAcceptedItems.computeIfAbsent(backpackUid, k -> NonNullList.func_191196_a());
            acceptedItems.add(stringForItemStack);
        }
    }
    
    @Override
    public void registerBackpackDefinition(final String backpackUid, final IBackpackDefinition definition) {
        Preconditions.checkNotNull((Object)backpackUid, (Object)"backpackUid must not be null");
        Preconditions.checkNotNull((Object)definition, (Object)"definition must not be null");
        this.definitions.put(backpackUid, definition);
    }
    
    @Nullable
    @Override
    public IBackpackDefinition getBackpackDefinition(final String backpackUid) {
        Preconditions.checkNotNull((Object)backpackUid, (Object)"backpackUid must not be null");
        return this.definitions.get(backpackUid);
    }
    
    @Override
    public Item createBackpack(final String backpackUid, final EnumBackpackType type) {
        Preconditions.checkNotNull((Object)backpackUid, (Object)"backpackUid must not be null");
        Preconditions.checkNotNull((Object)type, (Object)"type must not be null");
        Preconditions.checkArgument(type != EnumBackpackType.NATURALIST, (Object)"type must not be NATURALIST. Use createNaturalistBackpack instead.");
        final IBackpackDefinition definition = this.definitions.get(backpackUid);
        if (definition == null) {
            throw new IllegalArgumentException("No backpack definition was registered for UID: " + backpackUid);
        }
        final ItemBackpack backpack = new ItemBackpack(definition, type);
        Proxies.common.registerItem(backpack);
        return backpack;
    }
    
    @Override
    public Item createNaturalistBackpack(final String backpackUid, final ISpeciesRoot speciesRoot) {
        Preconditions.checkNotNull((Object)backpackUid, (Object)"backpackUid must not be null");
        Preconditions.checkNotNull((Object)speciesRoot, (Object)"speciesRoot must not be null");
        final IBackpackDefinition definition = this.definitions.get(backpackUid);
        if (definition == null) {
            throw new IllegalArgumentException("No backpack definition was registered for UID: " + backpackUid);
        }
        final ItemBackpack backpack = new ItemBackpackNaturalist(speciesRoot, definition);
        Proxies.common.registerItem(backpack);
        return backpack;
    }
    
    @Override
    public IBackpackFilterConfigurable createBackpackFilter() {
        return new BackpackFilter();
    }
    
    @Override
    public Predicate<ItemStack> createNaturalistBackpackFilter(final String speciesRootUid) {
        return new BackpackFilterNaturalist(speciesRootUid);
    }
}
