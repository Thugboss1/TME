// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.item;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import cofh.core.render.IModelRegister;
import cofh.thermaldynamics.ThermalDynamics;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import cofh.thermaldynamics.duct.attachments.filter.FilterLogic;
import cofh.thermaldynamics.duct.Duct;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermaldynamics.duct.attachments.filter.FilterItem;
import cofh.thermaldynamics.duct.attachments.filter.FilterFluid;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.Attachment;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.item.EnumRarity;

public class ItemFilter extends ItemAttachment
{
    public static EnumRarity[] rarity;
    public static ItemStack filterBasic;
    public static ItemStack filterHardened;
    public static ItemStack filterReinforced;
    public static ItemStack filterSignalum;
    public static ItemStack filterResonant;
    
    public ItemFilter() {
        this.func_77655_b("thermaldynamics.filter");
    }
    
    public String func_77667_c(final ItemStack item) {
        return super.func_77667_c(item) + "." + item.func_77952_i();
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 5; ++i) {
                items.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return ItemFilter.rarity[stack.func_77952_i() % 5];
    }
    
    @Override
    public Attachment getAttachment(final EnumFacing side, final ItemStack stack, final TileGrid tile) {
        final int type = stack.func_77952_i() % 5;
        if (tile.getDuct(DuctToken.FLUID) != null) {
            return new FilterFluid(tile, (byte)(side.ordinal() ^ 0x1), type);
        }
        if (tile.getDuct(DuctToken.ITEMS) != null) {
            return new FilterItem(tile, (byte)(side.ordinal() ^ 0x1), type);
        }
        return null;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        final int type = stack.func_77952_i() % 5;
        if (!StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.getInfoText("item.thermaldynamics.filter.info"));
            if (StringHelper.displayShiftForDetail) {
                tooltip.add(StringHelper.shiftForDetails());
            }
            return;
        }
        tooltip.add("§e" + StringHelper.localize("info.cofh.items") + "§r");
        addFiltering(tooltip, type, Duct.Type.ITEM);
        tooltip.add("§e" + StringHelper.localize("info.cofh.fluids") + "§r");
        addFiltering(tooltip, type, Duct.Type.FLUID);
    }
    
    public static void addFiltering(final List<String> list, final int type, final Duct.Type duct) {
        final StringBuilder b = new StringBuilder();
        b.append(StringHelper.localize("info.thermaldynamics.filter.options")).append(": ").append("§f");
        boolean flag = false;
        for (int i = 0; i < FilterLogic.flagTypes.length; ++i) {
            if (FilterLogic.canAlterFlag(duct, type, i)) {
                if (flag) {
                    b.append(", ");
                }
                else {
                    flag = true;
                }
                b.append(StringHelper.localize("info.thermaldynamics.filter." + FilterLogic.flagTypes[i]));
            }
        }
        flag = false;
        for (String s : Minecraft.func_71410_x().field_71466_p.func_78271_c(b.toString(), 140)) {
            if (flag) {
                s = "  §f" + s;
            }
            flag = true;
            list.add("  " + s + "§r");
        }
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("filter"));
        ThermalDynamics.proxy.addIModelRegister((IModelRegister)this);
        ItemFilter.filterBasic = new ItemStack((Item)this, 1, 0);
        ItemFilter.filterHardened = new ItemStack((Item)this, 1, 1);
        ItemFilter.filterReinforced = new ItemStack((Item)this, 1, 2);
        ItemFilter.filterSignalum = new ItemStack((Item)this, 1, 3);
        ItemFilter.filterResonant = new ItemStack((Item)this, 1, 4);
        return true;
    }
    
    @Override
    public boolean initialize() {
        RecipeHelper.addShapedRecipe(ItemFilter.filterBasic, new Object[] { "iGi", "IRI", 'i', "nuggetIron", 'G', "blockGlass", 'I', "ingotIron", 'R', Items.field_151121_aF });
        RecipeHelper.addShapedRecipe(ItemFilter.filterHardened, new Object[] { "iGi", "IRI", 'i', "nuggetIron", 'G', "blockGlass", 'I', "ingotInvar", 'R', Items.field_151121_aF });
        RecipeHelper.addShapelessRecipe(ItemFilter.filterHardened, new Object[] { ItemFilter.filterBasic, "ingotInvar" });
        RecipeHelper.addShapedRecipe(ItemFilter.filterReinforced, new Object[] { "iGi", "IRI", 'i', "nuggetIron", 'G', "blockGlass", 'I', "ingotElectrum", 'R', Items.field_151121_aF });
        RecipeHelper.addShapelessRecipe(ItemFilter.filterReinforced, new Object[] { ItemFilter.filterBasic, "ingotElectrum" });
        RecipeHelper.addShapelessRecipe(ItemFilter.filterReinforced, new Object[] { ItemFilter.filterHardened, "ingotElectrum" });
        RecipeHelper.addShapedRecipe(ItemFilter.filterSignalum, new Object[] { "iGi", "IRI", 'i', "nuggetIron", 'G', "blockGlass", 'I', "ingotSignalum", 'R', Items.field_151121_aF });
        RecipeHelper.addShapelessRecipe(ItemFilter.filterSignalum, new Object[] { ItemFilter.filterBasic, "ingotSignalum" });
        RecipeHelper.addShapelessRecipe(ItemFilter.filterSignalum, new Object[] { ItemFilter.filterHardened, "ingotSignalum" });
        RecipeHelper.addShapelessRecipe(ItemFilter.filterSignalum, new Object[] { ItemFilter.filterReinforced, "ingotSignalum" });
        RecipeHelper.addShapedRecipe(ItemFilter.filterResonant, new Object[] { "iGi", "IRI", 'i', "nuggetIron", 'G', "blockGlass", 'I', "ingotEnderium", 'R', Items.field_151121_aF });
        RecipeHelper.addShapelessRecipe(ItemFilter.filterResonant, new Object[] { ItemFilter.filterBasic, "ingotEnderium" });
        RecipeHelper.addShapelessRecipe(ItemFilter.filterResonant, new Object[] { ItemFilter.filterHardened, "ingotEnderium" });
        RecipeHelper.addShapelessRecipe(ItemFilter.filterResonant, new Object[] { ItemFilter.filterReinforced, "ingotEnderium" });
        RecipeHelper.addShapelessRecipe(ItemFilter.filterResonant, new Object[] { ItemFilter.filterSignalum, "ingotEnderium" });
        return true;
    }
    
    @Override
    public void registerModels() {
        final String[] names = { "basic", "hardened", "reinforced", "signalum", "resonant" };
        for (int i = 0; i < names.length; ++i) {
            final ModelResourceLocation location = new ModelResourceLocation("thermaldynamics:attachment", "type=" + this.getRegistryName().func_110623_a() + "_" + names[i]);
            ModelLoader.setCustomModelResourceLocation((Item)this, i, location);
        }
    }
    
    static {
        ItemFilter.rarity = new EnumRarity[] { EnumRarity.COMMON, EnumRarity.COMMON, EnumRarity.UNCOMMON, EnumRarity.UNCOMMON, EnumRarity.RARE };
    }
}
