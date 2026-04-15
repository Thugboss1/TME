// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.items;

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
        ((ItemCraftingThings)BlocksItems.registerItem((Item)this, new ResourceLocation("gravisuite", "crafting"))).func_77655_b("crafting");
    }
    
    @SideOnly(Side.CLIENT)
    protected void registerModel(final int meta, final ItemName name, final String extraName) {
        ModelLoader.setCustomModelResourceLocation((Item)this, meta, new ModelResourceLocation("gravisuite:crafting/" + CraftingTypes.getFromID(meta).getName(), (String)null));
    }
    
    public String func_77658_a() {
        return "gravisuite." + super.func_77658_a().substring(4);
    }
    
    public enum CraftingTypes implements IIdProvider
    {
        SUPERCONDUCTOR_COVER(0), 
        SUPERCONDUCTOR(1), 
        COOLING_CORE(2), 
        GRAVITATION_ENGINE(3), 
        MAGNETRON(4), 
        VAJRA_CORE(5), 
        ENGINE_BOOSTER(6);
        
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
