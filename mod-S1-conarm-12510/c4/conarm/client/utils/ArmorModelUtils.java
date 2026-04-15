// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.utils;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;
import c4.conarm.ConstructsArmory;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import c4.conarm.lib.armor.ArmorCore;

public class ArmorModelUtils
{
    public static ResourceLocation registerArmorModel(final ArmorCore armor) {
        if (armor == null || armor.getRegistryName() == null) {
            return null;
        }
        final ResourceLocation itemLocation = armor.getRegistryName();
        final String path = "armor/" + itemLocation.func_110623_a() + ArmorModelLoader.EXTENSION;
        final ResourceLocation location = new ResourceLocation(itemLocation.func_110624_b(), path);
        ArmorModelLoader.addPartMapping(location, armor);
        return registerArmorModel((Item)armor, location);
    }
    
    public static ResourceLocation registerArmorModel(final Item item, final ResourceLocation location) {
        if (!location.func_110623_a().endsWith(ArmorModelLoader.EXTENSION)) {
            ConstructsArmory.logger.error("The material-model " + location.toString() + " does not end with '" + ArmorModelLoader.EXTENSION + "' and will therefore not be loaded by the custom model loader!");
        }
        return registerItem(item, location);
    }
    
    private static ResourceLocation registerItem(final Item item, final ResourceLocation location) {
        ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)new ItemMeshDefinition() {
            @Nonnull
            public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
                return new ModelResourceLocation(location, "inventory");
            }
        });
        ModelLoader.registerItemVariants(item, new ResourceLocation[] { location });
        return location;
    }
}
