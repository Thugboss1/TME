// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import java.lang.reflect.Method;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public class MysticalAgricultureHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
        final Item itemEssence = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("mysticalagriculture", "crafting"));
        if (itemEssence != null) {
            for (int i = 1; i <= 5; ++i) {
                final Item itemSeeds = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("mysticalagriculture", "tier" + i + "_inferium_seeds"));
                final Block blockCrop = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("mysticalagriculture", "tier" + i + "_inferium_crop"));
                if (itemSeeds != null && blockCrop != null) {
                    BelljarHandler.cropHandler.register(new ItemStack(itemSeeds), new ItemStack[] { new ItemStack(itemEssence, i) }, new ItemStack(Blocks.field_150346_d), blockCrop.func_176223_P());
                }
            }
        }
        try {
            final Class c_Types = Class.forName("com.blakebr0.mysticalagriculture.lib.CropType$Type");
            final Method m_isEnabled = c_Types.getMethod("isEnabled", (Class[])new Class[0]);
            if (c_Types != null && m_isEnabled != null) {
                for (final Object type : c_Types.getEnumConstants()) {
                    if (m_isEnabled.invoke(type, new Object[0])) {
                        addType(((IStringSerializable)type).func_176610_l());
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static void addType(final String type) {
        final Item itemSeeds = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("mysticalagriculture:" + type + "_seeds"));
        final Item itemEssence = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("mysticalagriculture:" + type + "_essence"));
        final Block blockCrop = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("mysticalagriculture:" + type + "_crop"));
        if (itemSeeds != null && itemEssence != null && blockCrop != null) {
            BelljarHandler.cropHandler.register(new ItemStack(itemSeeds), new ItemStack[] { new ItemStack(itemEssence) }, new ItemStack(Blocks.field_150346_d), blockCrop.func_176223_P());
        }
    }
}
