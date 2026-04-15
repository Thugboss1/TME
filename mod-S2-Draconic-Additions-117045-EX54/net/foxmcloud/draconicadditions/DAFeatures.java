// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions;

import net.minecraft.inventory.EntityEquipmentSlot;
import net.foxmcloud.draconicadditions.client.creativetab.DATab;
import javax.annotation.Nullable;
import com.brandon3055.brandonscore.registry.Feature;
import net.foxmcloud.draconicadditions.blocks.ChaosCrystalStable;
import net.foxmcloud.draconicadditions.items.baubles.InertiaCancelRing;
import net.foxmcloud.draconicadditions.items.baubles.VampiricShirt;
import net.foxmcloud.draconicadditions.items.baubles.OverloadBelt;
import net.foxmcloud.draconicadditions.items.baubles.ShieldNecklace;
import net.foxmcloud.draconicadditions.items.armor.ChaoticArmor;
import net.foxmcloud.draconicadditions.items.armor.HermalArmor;
import net.foxmcloud.draconicadditions.items.armor.PotatoArmor;
import net.foxmcloud.draconicadditions.items.armor.InfusedPotatoArmor;
import net.foxmcloud.draconicadditions.items.tools.PortableWiredDischarger;
import net.minecraft.item.ItemStack;
import net.foxmcloud.draconicadditions.items.tools.PortableWiredCharger;
import net.foxmcloud.draconicadditions.items.tools.ChaosContainer;
import net.foxmcloud.draconicadditions.items.tools.ChaoticBow;
import net.foxmcloud.draconicadditions.items.tools.ChaoticStaffOfPower;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileCapacitorSupplier;
import net.foxmcloud.draconicadditions.blocks.machines.CapacitorSupplier;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileChaosLiquefier;
import net.foxmcloud.draconicadditions.blocks.machines.ChaosLiquefier;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileItemDrainer;
import net.foxmcloud.draconicadditions.blocks.machines.ItemDrainer;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileChaoticArmorGenerator;
import net.foxmcloud.draconicadditions.blocks.machines.ChaoticArmorGenerator;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileArmorGenerator;
import net.foxmcloud.draconicadditions.blocks.machines.ArmorGenerator;
import com.brandon3055.brandonscore.blocks.ItemBlockBCore;
import net.foxmcloud.draconicadditions.blocks.chaosritual.tileentity.TileChaosStabilizerCore;
import net.foxmcloud.draconicadditions.blocks.chaosritual.ChaosStabilizerCore;
import net.foxmcloud.draconicadditions.items.Hermal;
import net.foxmcloud.draconicadditions.items.ChaoticEnergyCore;
import com.brandon3055.draconicevolution.items.ItemPersistent;
import com.brandon3055.brandonscore.registry.ModFeature;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import com.brandon3055.brandonscore.registry.ModFeatures;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.brandon3055.brandonscore.registry.IModFeatures;

@GameRegistry.ObjectHolder("draconicadditions")
@ModFeatures(modid = "draconicadditions")
public class DAFeatures implements IModFeatures
{
    private static CreativeTabs tabDA;
    private CreativeTabs[] tabs;
    @ModFeature(name = "inert_potato_helm", stateOverride = "crafting#type=inertPotatoHelm")
    public static Item inertPotatoHelm;
    @ModFeature(name = "inert_potato_chest", stateOverride = "crafting#type=inertPotatoChest")
    public static Item inertPotatoChest;
    @ModFeature(name = "inert_potato_legs", stateOverride = "crafting#type=inertPotatoLegs")
    public static Item inertPotatoLegs;
    @ModFeature(name = "inert_potato_boots", stateOverride = "crafting#type=inertPotatoBoots")
    public static Item inertPotatoBoots;
    @ModFeature(name = "chaos_heart", stateOverride = "crafting#type=chaosHeart")
    public static ItemPersistent chaosHeart;
    @ModFeature(name = "chaotic_energy_core", stateOverride = "crafting#type=chaoticECore")
    public static ChaoticEnergyCore chaoticEnergyCore;
    @ModFeature(name = "hermal", stateOverride = "crafting#type=hermal", isActive = false)
    public static Hermal hermal;
    @ModFeature(name = "chaos_stabilizer_core", tileEntity = TileChaosStabilizerCore.class, itemBlock = ItemBlockBCore.class)
    public static ChaosStabilizerCore chaosStabilizerCore;
    @ModFeature(name = "armor_generator", tileEntity = TileArmorGenerator.class, itemBlock = ItemBlockBCore.class)
    public static ArmorGenerator armorGenerator;
    @ModFeature(name = "chaotic_armor_generator", tileEntity = TileChaoticArmorGenerator.class, itemBlock = ItemBlockBCore.class)
    public static ChaoticArmorGenerator chaoticArmorGenerator;
    @ModFeature(name = "item_drainer", tileEntity = TileItemDrainer.class, itemBlock = ItemBlockBCore.class)
    public static ItemDrainer itemDrainer;
    @ModFeature(name = "chaos_liquefier", tileEntity = TileChaosLiquefier.class, itemBlock = ItemBlockBCore.class)
    public static ChaosLiquefier chaosLiquefier;
    @ModFeature(name = "capacitor_supplier", tileEntity = TileCapacitorSupplier.class, itemBlock = ItemBlockBCore.class)
    public static CapacitorSupplier capacitorSupplier;
    @ModFeature(name = "chaotic_staff_of_power")
    public static ChaoticStaffOfPower chaoticStaffOfPower;
    @ModFeature(name = "chaotic_bow")
    public static ChaoticBow chaoticBow;
    @ModFeature(name = "chaos_container", stateOverride = "tools#type=chaoscontainer")
    public static ChaosContainer chaosContainer;
    @ModFeature(name = "portable_wired_charger", variantMap = { "0:type=basic", "1:type=wyvern", "2:type=draconic", "3:type=chaotic", "4:type=basicactive", "5:type=wyvernactive", "6:type=draconicactive", "7:type=chaoticactive" })
    public static PortableWiredCharger pwc;
    public static ItemStack pwcBasic;
    public static ItemStack pwcWyvern;
    public static ItemStack pwcDraconic;
    public static ItemStack pwcChaotic;
    @ModFeature(name = "portable_wired_discharger", variantMap = { "0:type=basic", "1:type=wyvern", "2:type=draconic", "3:type=chaotic", "4:type=basicactive", "5:type=wyvernactive", "6:type=draconicactive", "7:type=chaoticactive" })
    public static PortableWiredDischarger pwd;
    public static ItemStack pwdBasic;
    public static ItemStack pwdWyvern;
    public static ItemStack pwdDraconic;
    public static ItemStack pwdChaotic;
    @ModFeature(name = "infused_potato_helm", stateOverride = "armor#type=infusedPotatoHelm")
    public static InfusedPotatoArmor infusedPotatoHelm;
    @ModFeature(name = "infused_potato_chest", stateOverride = "armor#type=infusedPotatoChest")
    public static InfusedPotatoArmor infusedPotatoChest;
    @ModFeature(name = "infused_potato_legs", stateOverride = "armor#type=infusedPotatoLegs")
    public static InfusedPotatoArmor infusedPotatoLegs;
    @ModFeature(name = "infused_potato_boots", stateOverride = "armor#type=infusedPotatoBoots")
    public static InfusedPotatoArmor infusedPotatoBoots;
    @ModFeature(name = "potato_helm", stateOverride = "armor#type=potatoHelm")
    public static PotatoArmor potatoHelm;
    @ModFeature(name = "potato_chest", stateOverride = "armor#type=potatoChest")
    public static PotatoArmor potatoChest;
    @ModFeature(name = "potato_legs", stateOverride = "armor#type=potatoLegs")
    public static PotatoArmor potatoLegs;
    @ModFeature(name = "potato_boots", stateOverride = "armor#type=potatoBoots")
    public static PotatoArmor potatoBoots;
    @ModFeature(name = "hermal_helm", stateOverride = "armor#type=potatoHelm", isActive = false)
    public static HermalArmor hermalHelm;
    @ModFeature(name = "hermal_chest", stateOverride = "armor#type=potatoChest", isActive = false)
    public static HermalArmor hermalChest;
    @ModFeature(name = "hermal_legs", stateOverride = "armor#type=potatoLegs", isActive = false)
    public static HermalArmor hermalLegs;
    @ModFeature(name = "hermal_boots", stateOverride = "armor#type=potatoBoots", isActive = false)
    public static HermalArmor hermalBoots;
    @ModFeature(name = "chaotic_helm", stateOverride = "armor#type=chaoticHelm")
    public static ChaoticArmor chaoticHelm;
    @ModFeature(name = "chaotic_chest", stateOverride = "armor#type=chaoticChest")
    public static ChaoticArmor chaoticChest;
    @ModFeature(name = "chaotic_legs", stateOverride = "armor#type=chaoticLegs")
    public static ChaoticArmor chaoticLegs;
    @ModFeature(name = "chaotic_boots", stateOverride = "armor#type=chaoticBoots")
    public static ChaoticArmor chaoticBoots;
    @ModFeature(name = "basic_shield_necklace", stateOverride = "baubles#type=basicShieldNecklace")
    public static ShieldNecklace basicShieldNecklace;
    @ModFeature(name = "wyvern_shield_necklace", stateOverride = "baubles#type=wyvernShieldNecklace")
    public static ShieldNecklace wyvernShieldNecklace;
    @ModFeature(name = "draconic_shield_necklace", stateOverride = "baubles#type=draconicShieldNecklace")
    public static ShieldNecklace draconicShieldNecklace;
    @ModFeature(name = "overload_belt", stateOverride = "baubles#type=overloadBelt")
    public static OverloadBelt overloadBelt;
    @ModFeature(name = "vampiric_shirt", stateOverride = "baubles#type=vampiricShirt")
    public static VampiricShirt vampiricShirt;
    @ModFeature(name = "inertia_cancel_ring", stateOverride = "baubles#type=inertiacancelring")
    public static InertiaCancelRing inertiaCancelRing;
    @ModFeature(name = "chaos_crystal_stable")
    public static ChaosCrystalStable chaosCrystalStable;
    
    public DAFeatures() {
        this.tabs = new CreativeTabs[] { DAFeatures.tabDA };
    }
    
    @Nullable
    public CreativeTabs getCreativeTab(final Feature feature) {
        return (feature.creativeTab() == -1) ? null : this.tabs[feature.creativeTab()];
    }
    
    static {
        DAFeatures.tabDA = (CreativeTabs)new DATab("draconicadditions", "draconicadditions", 0);
        DAFeatures.inertPotatoHelm = new Item();
        DAFeatures.inertPotatoChest = new Item();
        DAFeatures.inertPotatoLegs = new Item();
        DAFeatures.inertPotatoBoots = new Item();
        DAFeatures.chaosHeart = new ItemPersistent();
        DAFeatures.chaoticEnergyCore = new ChaoticEnergyCore();
        DAFeatures.hermal = new Hermal();
        DAFeatures.chaosStabilizerCore = new ChaosStabilizerCore();
        DAFeatures.armorGenerator = new ArmorGenerator();
        DAFeatures.chaoticArmorGenerator = new ChaoticArmorGenerator();
        DAFeatures.itemDrainer = new ItemDrainer();
        DAFeatures.chaosLiquefier = new ChaosLiquefier();
        DAFeatures.capacitorSupplier = new CapacitorSupplier();
        DAFeatures.chaoticStaffOfPower = new ChaoticStaffOfPower();
        DAFeatures.chaoticBow = new ChaoticBow();
        DAFeatures.chaosContainer = new ChaosContainer();
        DAFeatures.pwc = new PortableWiredCharger();
        DAFeatures.pwcBasic = new ItemStack((Item)DAFeatures.pwc, 1, 0);
        DAFeatures.pwcWyvern = new ItemStack((Item)DAFeatures.pwc, 1, 1);
        DAFeatures.pwcDraconic = new ItemStack((Item)DAFeatures.pwc, 1, 2);
        DAFeatures.pwcChaotic = new ItemStack((Item)DAFeatures.pwc, 1, 3);
        DAFeatures.pwd = new PortableWiredDischarger();
        DAFeatures.pwdBasic = new ItemStack((Item)DAFeatures.pwd, 1, 0);
        DAFeatures.pwdWyvern = new ItemStack((Item)DAFeatures.pwd, 1, 1);
        DAFeatures.pwdDraconic = new ItemStack((Item)DAFeatures.pwd, 1, 2);
        DAFeatures.pwdChaotic = new ItemStack((Item)DAFeatures.pwd, 1, 3);
        DAFeatures.infusedPotatoHelm = new InfusedPotatoArmor(0, EntityEquipmentSlot.HEAD);
        DAFeatures.infusedPotatoChest = new InfusedPotatoArmor(1, EntityEquipmentSlot.CHEST);
        DAFeatures.infusedPotatoLegs = new InfusedPotatoArmor(2, EntityEquipmentSlot.LEGS);
        DAFeatures.infusedPotatoBoots = new InfusedPotatoArmor(3, EntityEquipmentSlot.FEET);
        DAFeatures.potatoHelm = new PotatoArmor(0, EntityEquipmentSlot.HEAD);
        DAFeatures.potatoChest = new PotatoArmor(1, EntityEquipmentSlot.CHEST);
        DAFeatures.potatoLegs = new PotatoArmor(2, EntityEquipmentSlot.LEGS);
        DAFeatures.potatoBoots = new PotatoArmor(3, EntityEquipmentSlot.FEET);
        DAFeatures.hermalHelm = new HermalArmor(0, EntityEquipmentSlot.HEAD);
        DAFeatures.hermalChest = new HermalArmor(1, EntityEquipmentSlot.CHEST);
        DAFeatures.hermalLegs = new HermalArmor(2, EntityEquipmentSlot.LEGS);
        DAFeatures.hermalBoots = new HermalArmor(3, EntityEquipmentSlot.FEET);
        DAFeatures.chaoticHelm = new ChaoticArmor(0, EntityEquipmentSlot.HEAD);
        DAFeatures.chaoticChest = new ChaoticArmor(1, EntityEquipmentSlot.CHEST);
        DAFeatures.chaoticLegs = new ChaoticArmor(2, EntityEquipmentSlot.LEGS);
        DAFeatures.chaoticBoots = new ChaoticArmor(3, EntityEquipmentSlot.FEET);
        DAFeatures.basicShieldNecklace = new ShieldNecklace(0);
        DAFeatures.wyvernShieldNecklace = new ShieldNecklace(1);
        DAFeatures.draconicShieldNecklace = new ShieldNecklace(2);
        DAFeatures.overloadBelt = new OverloadBelt();
        DAFeatures.vampiricShirt = new VampiricShirt();
        DAFeatures.inertiaCancelRing = new InertiaCancelRing();
        DAFeatures.chaosCrystalStable = new ChaosCrystalStable();
    }
}
