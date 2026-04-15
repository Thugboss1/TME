// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.item;

import cofh.api.util.ThermalExpansionHelper;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.redstonearsenal.RedstoneArsenal;
import net.minecraft.item.ItemStack;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemMaterial extends ItemMulti implements IInitializer
{
    public static ItemStack dustElectrumFlux;
    public static ItemStack ingotElectrumFlux;
    public static ItemStack nuggetElectrumFlux;
    public static ItemStack gearElectrumFlux;
    public static ItemStack plateElectrumFlux;
    public static ItemStack gemCrystalFlux;
    public static ItemStack rodObsidian;
    public static ItemStack rodObsidianFlux;
    public static ItemStack plateArmorFlux;
    
    public ItemMaterial() {
        super("redstonearsenal");
        this.func_77655_b("material");
        this.func_77637_a(RedstoneArsenal.tabItems);
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("material"));
        RedstoneArsenal.proxy.addIModelRegister((IModelRegister)this);
        ItemMaterial.dustElectrumFlux = this.addOreDictItem(0, "dustElectrumFlux", EnumRarity.UNCOMMON);
        ItemMaterial.ingotElectrumFlux = this.addOreDictItem(32, "ingotElectrumFlux", EnumRarity.UNCOMMON);
        ItemMaterial.nuggetElectrumFlux = this.addOreDictItem(64, "nuggetElectrumFlux", EnumRarity.UNCOMMON);
        ItemMaterial.gearElectrumFlux = this.addOreDictItem(96, "gearElectrumFlux", EnumRarity.UNCOMMON);
        ItemMaterial.plateElectrumFlux = this.addOreDictItem(128, "plateElectrumFlux", EnumRarity.UNCOMMON);
        ItemMaterial.gemCrystalFlux = this.addOreDictItem(160, "gemCrystalFlux", EnumRarity.UNCOMMON);
        ItemMaterial.rodObsidian = this.addItem(192, "rodObsidian");
        ItemMaterial.rodObsidianFlux = this.addItem(193, "rodObsidianFlux", EnumRarity.UNCOMMON);
        ItemMaterial.plateArmorFlux = this.addItem(224, "plateArmorFlux", EnumRarity.UNCOMMON);
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addTwoWayStorageRecipe(ItemMaterial.ingotElectrumFlux, "ingotElectrumFlux", ItemMaterial.nuggetElectrumFlux, "nuggetElectrumFlux");
        RecipeHelper.addReverseStorageRecipe(ItemMaterial.ingotElectrumFlux, "blockElectrumFlux");
        RecipeHelper.addReverseStorageRecipe(ItemMaterial.gemCrystalFlux, "blockCrystalFlux");
        RecipeHelper.addGearRecipe(ItemMaterial.gearElectrumFlux, "ingotElectrumFlux");
        if (OreDictionary.doesOreNameExist("dustObsidian")) {
            RecipeHelper.addShapedRecipe(ItemMaterial.rodObsidian, new Object[] { "  O", " B ", "O  ", 'B', Items.field_151065_br, 'O', "dustObsidian" });
        }
        else {
            RecipeHelper.addShapedRecipe(ItemMaterial.rodObsidian, new Object[] { "  O", " B ", "O  ", 'B', Items.field_151065_br, 'O', Blocks.field_150343_Z });
        }
        RecipeHelper.addShapedRecipe(ItemMaterial.rodObsidianFlux, new Object[] { "  O", " B ", "O  ", 'B', ItemMaterial.rodObsidian, 'O', "gemCrystalFlux" });
        RecipeHelper.addShapedRecipe(ItemMaterial.plateArmorFlux, new Object[] { " I ", "IGI", " I ", 'G', "gemCrystalFlux", 'I', "plateElectrumFlux" });
        if (!Loader.isModLoaded("thermalexpansion")) {
            if (OreDictionary.doesOreNameExist("dustElectrum")) {
                RecipeHelper.addShapelessRecipe(ItemMaterial.dustElectrumFlux, new Object[] { "dustElectrum", "dustRedstone", "dustRedstone", "dustRedstone", "dustRedstone", "dustRedstone" });
            }
            else {
                RecipeHelper.addShapelessRecipe(ItemMaterial.dustElectrumFlux, new Object[] { "ingotGold", "dustRedstone", "dustRedstone", "dustRedstone", "dustRedstone", "dustRedstone" });
            }
            RecipeHelper.addShapelessRecipe(ItemMaterial.gemCrystalFlux, new Object[] { "gemDiamond", "dustRedstone", "dustRedstone", "dustRedstone", "dustRedstone", "dustRedstone" });
            RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(ItemMaterial.plateElectrumFlux, 4), new Object[] { "II", "II", 'I', "ingotElectrumFlux" });
            RecipeHelper.addSmelting(ItemMaterial.dustElectrumFlux, ItemMaterial.ingotElectrumFlux);
        }
        else {
            final ItemStack dustElectrum = ItemHelper.cloneStack((ItemStack)OreDictionary.getOres("dustElectrum", false).get(0), 1);
            final FluidStack fluidRedstone = new FluidStack(FluidRegistry.getFluid("redstone"), 500);
            ThermalExpansionHelper.addSmelterRecipe(4000, ItemMaterial.dustElectrumFlux, new ItemStack((Block)Blocks.field_150354_m), ItemMaterial.ingotElectrumFlux);
            ThermalExpansionHelper.addTransposerFill(2000, dustElectrum, ItemMaterial.dustElectrumFlux, fluidRedstone, false);
            ThermalExpansionHelper.addTransposerFill(2000, new ItemStack(Items.field_151045_i), ItemMaterial.gemCrystalFlux, fluidRedstone, false);
        }
        return true;
    }
}
