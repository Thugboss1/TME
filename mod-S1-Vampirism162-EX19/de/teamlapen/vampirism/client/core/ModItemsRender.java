// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.core;

import de.teamlapen.vampirism.items.ItemCrossbowArrow;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.items.ItemVampireCloak;
import net.minecraft.item.ItemArmor;
import net.minecraft.util.IStringSerializable;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.items.ItemHunterIntel;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import de.teamlapen.vampirism.player.hunter.HunterLevelingConf;
import de.teamlapen.lib.lib.util.InventoryRenderHelper;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.item.Item;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModItemsRender
{
    public static void register() {
        registerRenderers();
    }
    
    static void registerColors() {
        Minecraft.func_71410_x().getItemColors().func_186730_a((stack, tintIndex) -> {
            if (tintIndex == 0) {
                return ((ItemArmor)stack.func_77973_b()).func_82814_b(stack);
            }
            switch (ModItems.armor_of_swiftness_feet.getTier(stack)) {
                case ENHANCED: {
                    return 31999;
                }
                case ULTIMATE: {
                    return 522495;
                }
                default: {
                    return 16773376;
                }
            }
        }, new Item[] { (Item)ModItems.armor_of_swiftness_feet, (Item)ModItems.armor_of_swiftness_chest, (Item)ModItems.armor_of_swiftness_head, (Item)ModItems.armor_of_swiftness_legs });
        Minecraft.func_71410_x().getItemColors().func_186730_a((stack, tintIndex) -> {
            if (tintIndex == 1) {
                return ItemCrossbowArrow.getType(stack).color;
            }
            return 16777215;
        }, new Item[] { ModItems.crossbow_arrow });
    }
    
    private static void registerRenderers() {
        VampirismMod.log.d("ModItemsRender", "Registering renderer", new Object[0]);
        final InventoryRenderHelper renderHelper = new InventoryRenderHelper("vampirism");
        renderHelper.registerRender(ModItems.vampire_fang, "normal");
        renderHelper.registerRender((Item)ModItems.human_heart, "normal");
        renderHelper.registerRender((Item)ModItems.weak_human_heart, "normal");
        renderHelper.registerRender(ModItems.item_tent, "normal");
        renderHelper.registerRenderAllMeta(ModItems.blood_bottle, 10);
        renderHelper.registerRender(ModItems.item_coffin, "normal");
        renderHelper.registerRenderAllMeta(ModItems.pure_blood, 6);
        final InventoryRenderHelper inventoryRenderHelper = renderHelper;
        final ItemHunterIntel hunter_intel = ModItems.hunter_intel;
        HunterLevelingConf.instance().getClass();
        inventoryRenderHelper.registerRenderAllMeta(hunter_intel, 11, "normal");
        renderHelper.registerRender(ModItems.item_garlic, "normal");
        renderHelper.registerRenderAllMeta(ModItems.injection, 3);
        renderHelper.registerRender(ModItems.item_med_chair, "normal");
        renderHelper.registerRender(ModItems.pitchfork, "normal");
        renderHelper.registerRender(ModItems.basic_crossbow, "normal");
        renderHelper.registerRender(ModItems.crossbow_arrow, "normal");
        renderHelper.registerRender(ModItems.basic_double_crossbow, "normal");
        renderHelper.registerRender(ModItems.enhanced_crossbow, "normal");
        renderHelper.registerRender(ModItems.enhanced_double_crossbow, "normal");
        renderHelper.registerRender(ModItems.stake, "normal");
        renderHelper.registerRender(ModItems.vampire_blood_bottle, "normal");
        renderHelper.registerRender(ModItems.blood_potion, "normal");
        renderHelper.registerRender(ModItems.basic_tech_crossbow, "normal");
        renderHelper.registerRender(ModItems.enhanced_tech_crossbow, "normal");
        renderHelper.registerRender(ModItems.tech_crossbow_ammo_package, "normal");
        renderHelper.registerRender(ModItems.vampire_book, "normal");
        renderHelper.registerRender((Item)ModItems.hunter_hat0_head, "normal");
        renderHelper.registerRender((Item)ModItems.hunter_hat1_head, "normal");
        registerSimpleItemWithTier(ModItems.holy_water_bottle);
        renderHelper.registerRender(ModItems.holy_salt, "normal");
        renderHelper.registerRender(ModItems.pure_salt, "normal");
        renderHelper.registerRender(ModItems.holy_salt_water, "normal");
        renderHelper.registerRender(ModItems.item_alchemical_fire, "normal");
        renderHelper.registerRender(ModItems.garlic_beacon_core, "normal");
        renderHelper.registerRender(ModItems.garlic_beacon_core_improved, "normal");
        renderHelper.registerRender(ModItems.purified_garlic, "normal");
        registerSimpleItemWithTier(ModItems.holy_water_bottle);
        registerSimpleItemWithTier(ModItems.holy_water_splash_bottle);
        registerSimpleItemWithTier(ModItems.hunter_axe);
        registerArmorItemWithTier(ModItems.armor_of_swiftness_head, "swiftness_armor");
        registerArmorItemWithTier(ModItems.armor_of_swiftness_chest, "swiftness_armor");
        registerArmorItemWithTier(ModItems.armor_of_swiftness_legs, "swiftness_armor");
        registerArmorItemWithTier(ModItems.armor_of_swiftness_feet, "swiftness_armor");
        registerArmorItemWithTier(ModItems.hunter_coat_head, "hunter_coat");
        registerArmorItemWithTier(ModItems.hunter_coat_chest, "hunter_coat");
        registerArmorItemWithTier(ModItems.hunter_coat_legs, "hunter_coat");
        registerArmorItemWithTier(ModItems.hunter_coat_feet, "hunter_coat");
        registerArmorItemWithTier(ModItems.obsidian_armor_head, "obsidian_armor");
        registerArmorItemWithTier(ModItems.obsidian_armor_chest, "obsidian_armor");
        registerArmorItemWithTier(ModItems.obsidian_armor_legs, "obsidian_armor");
        registerArmorItemWithTier(ModItems.obsidian_armor_feet, "obsidian_armor");
        registerSimpleItemWithTier(ModItems.heart_seeker);
        registerSimpleItemWithTier(ModItems.heart_striker);
        renderHelper.registerRender(ModItems.blood_infused_iron_ingot, "normal");
        renderHelper.registerRender(ModItems.blood_infused_enhanced_iron_ingot, "normal");
        renderHelper.registerRender(ModItems.soul_orb_vampire, "normal");
        registerVampireCloakWithColor((Item)ModItems.vampire_cloak, "vampire_cloak");
        renderHelper.registerRender((Item)ModItems.garlic_bread, "normal");
    }
    
    private static void registerSimpleItemWithTier(final IItemWithTier itemWithTier) {
        final Item item = (Item)itemWithTier;
        final ResourceLocation loc = new ResourceLocation("vampirism", "item/" + item.getRegistryName().func_110623_a());
        ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)new IItemWithTier.SimpleMeshDefinition(loc));
        for (final IStringSerializable s : IItemWithTier.TIER.values()) {
            ModelLoader.registerItemVariants(item, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(loc, "tier=" + s.func_176610_l()) });
        }
    }
    
    private static void registerArmorItemWithTier(final IItemWithTier armorWithTier, final String baseName) {
        final ItemArmor item = (ItemArmor)armorWithTier;
        final ResourceLocation loc = new ResourceLocation("vampirism", "item/" + baseName);
        ModelLoader.setCustomMeshDefinition((Item)item, (ItemMeshDefinition)new IItemWithTier.ArmorMeshDefinition(loc));
        for (final IStringSerializable s : IItemWithTier.TIER.values()) {
            ModelLoader.registerItemVariants((Item)item, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(loc, "part=" + item.field_77881_a.func_188450_d() + "_" + s.func_176610_l()) });
        }
    }
    
    private static void registerVampireCloakWithColor(final Item item, final String baseName) {
        for (final ItemVampireCloak.EnumCloakColor e : ItemVampireCloak.EnumCloakColor.values()) {
            ModelLoader.setCustomModelResourceLocation(item, e.getMetadata(), new ModelResourceLocation(new ResourceLocation("vampirism", "item/" + baseName), "color=" + e.getDyeColorName()));
        }
    }
}
