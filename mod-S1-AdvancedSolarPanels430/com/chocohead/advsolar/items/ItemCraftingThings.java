// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.items;

import java.util.Locale;
import ic2.core.block.state.IIdProvider;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import ic2.core.init.BlocksItems;
import net.minecraft.util.ResourceLocation;
import ic2.core.ref.ItemName;
import ic2.core.item.ItemMulti;

public class ItemCraftingThings extends ItemMulti<CraftingTypes>
{
    protected static final String NAME = "crafting";
    
    public ItemCraftingThings() {
        super((ItemName)null, (Class)CraftingTypes.class);
        ((ItemCraftingThings)BlocksItems.registerItem((Item)this, new ResourceLocation("advanced_solar_panels", "crafting"))).func_77655_b("crafting");
    }
    
    @SideOnly(Side.CLIENT)
    protected void registerModel(final int meta, final ItemName name, final String extraName) {
        ModelLoader.setCustomModelResourceLocation((Item)this, meta, new ModelResourceLocation("advanced_solar_panels:crafting/" + CraftingTypes.getFromID(meta).getName(), (String)null));
    }
    
    public String func_77658_a() {
        return "advanced_solar_panels." + super.func_77658_a().substring(4);
    }
    
    public enum CraftingTypes implements IIdProvider
    {
        SUNNARIUM(0), 
        SUNNARIUM_PART(1), 
        SUNNARIUM_ALLOY(2), 
        IRRADIANT_URANIUM(3), 
        ENRICHED_SUNNARIUM(4), 
        ENRICHED_SUNNARIUM_ALLOY(5), 
        IRRADIANT_GLASS_PANE(6), 
        IRIDIUM_IRON_PLATE(7), 
        REINFORCED_IRIDIUM_IRON_PLATE(8), 
        IRRADIANT_REINFORCED_PLATE(9), 
        IRIDIUM_INGOT(10), 
        URANIUM_INGOT(11), 
        MT_CORE(12), 
        QUANTUM_CORE(13);
        
        private final String name;
        private final int ID;
        private static final CraftingTypes[] VALUES;
        
        private CraftingTypes(final int ID) {
            this.name = this.name().toLowerCase(Locale.ENGLISH);
            this.ID = ID;
        }
        
        public String getName() {
            return this.name;
        }
        
        public int getId() {
            return this.ID;
        }
        
        public static CraftingTypes getFromID(final int ID) {
            return CraftingTypes.VALUES[ID % CraftingTypes.VALUES.length];
        }
        
        static {
            VALUES = values();
        }
    }
}
