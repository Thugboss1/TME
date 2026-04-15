// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.core;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import cpw.mods.ironchest.common.items.ShulkerBoxChangerType;
import cpw.mods.ironchest.common.items.ChestChangerType;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;

public class IronChestItems
{
    @Mod.EventBusSubscriber(modid = "ironchest")
    public static class Registration
    {
        @SubscribeEvent
        public static void registerItems(final RegistryEvent.Register<Item> event) {
            final IForgeRegistry<Item> itemRegistry = (IForgeRegistry<Item>)event.getRegistry();
            ChestChangerType.buildItems(itemRegistry);
            ShulkerBoxChangerType.buildItems(itemRegistry);
        }
        
        @SubscribeEvent
        public static void registerModels(final ModelRegistryEvent event) {
            for (final ChestChangerType type : ChestChangerType.VALUES) {
                ModelLoader.setCustomModelResourceLocation((Item)type.item, 0, new ModelResourceLocation(new ResourceLocation("ironchest", "iron_chest_upgrades"), "variant=" + type.itemName.toLowerCase()));
            }
            for (final ShulkerBoxChangerType type2 : ShulkerBoxChangerType.VALUES) {
                ModelLoader.setCustomModelResourceLocation((Item)type2.item, 0, new ModelResourceLocation(new ResourceLocation("ironchest", "iron_shulker_box_upgrades"), "variant=" + type2.itemName.toLowerCase()));
            }
        }
    }
}
