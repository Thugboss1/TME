// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.items;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import cpw.mods.ironchest.common.items.shulker.ItemShulkerBoxChanger;
import cpw.mods.ironchest.common.blocks.shulker.IronShulkerBoxType;

public enum ShulkerBoxChangerType
{
    IRON_GOLD(IronShulkerBoxType.IRON, IronShulkerBoxType.GOLD, "iron_gold_shulker_upgrade"), 
    GOLD_DIAMOND(IronShulkerBoxType.GOLD, IronShulkerBoxType.DIAMOND, "gold_diamond_shulker_upgrade"), 
    COPPER_SILVER(IronShulkerBoxType.COPPER, IronShulkerBoxType.SILVER, "copper_silver_shulker_upgrade"), 
    SILVER_GOLD(IronShulkerBoxType.SILVER, IronShulkerBoxType.GOLD, "silver_gold_shulker_upgrade"), 
    COPPER_IRON(IronShulkerBoxType.COPPER, IronShulkerBoxType.IRON, "copper_iron_shulker_upgrade"), 
    DIAMOND_CRYSTAL(IronShulkerBoxType.DIAMOND, IronShulkerBoxType.CRYSTAL, "diamond_crystal_shulker_upgrade"), 
    VANILLA_IRON(IronShulkerBoxType.VANILLA, IronShulkerBoxType.IRON, "vanilla_iron_shulker_upgrade"), 
    VANILLA_COPPER(IronShulkerBoxType.VANILLA, IronShulkerBoxType.COPPER, "vanilla_copper_shulker_upgrade"), 
    DIAMOND_OBSIDIAN(IronShulkerBoxType.DIAMOND, IronShulkerBoxType.OBSIDIAN, "diamond_obsidian_shulker_upgrade");
    
    public static final ShulkerBoxChangerType[] VALUES;
    public final IronShulkerBoxType source;
    public final IronShulkerBoxType target;
    public final String itemName;
    public ItemShulkerBoxChanger item;
    
    private ShulkerBoxChangerType(final IronShulkerBoxType source, final IronShulkerBoxType target, final String itemName) {
        this.source = source;
        this.target = target;
        this.itemName = itemName;
    }
    
    public boolean canUpgrade(final IronShulkerBoxType from) {
        return from == this.source;
    }
    
    public ItemShulkerBoxChanger buildItem(final IForgeRegistry<Item> itemRegistry) {
        (this.item = new ItemShulkerBoxChanger(this)).setRegistryName(this.itemName);
        itemRegistry.register((IForgeRegistryEntry)this.item);
        return this.item;
    }
    
    public static void buildItems(final IForgeRegistry<Item> itemRegistry) {
        for (final ShulkerBoxChangerType type : ShulkerBoxChangerType.VALUES) {
            type.buildItem(itemRegistry);
        }
    }
    
    static {
        VALUES = values();
    }
}
