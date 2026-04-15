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
import cofh.thermaldynamics.duct.attachments.servo.ServoFluid;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.attachments.servo.ServoItem;
import cofh.thermaldynamics.duct.attachments.servo.ServoBase;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermaldynamics.duct.attachments.retriever.RetrieverItem;
import cofh.thermaldynamics.duct.attachments.retriever.RetrieverFluid;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.Attachment;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.item.EnumRarity;

public class ItemRetriever extends ItemAttachment
{
    public static EnumRarity[] rarity;
    public static ItemStack retrieverBasic;
    public static ItemStack retrieverHardened;
    public static ItemStack retrieverReinforced;
    public static ItemStack retrieverSignalum;
    public static ItemStack retrieverResonant;
    
    public ItemRetriever() {
        this.func_77655_b("thermaldynamics.retriever");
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
        return ItemRetriever.rarity[stack.func_77952_i() % 5];
    }
    
    @Override
    public Attachment getAttachment(final EnumFacing side, final ItemStack stack, final TileGrid tile) {
        final int type = stack.func_77952_i() % 5;
        if (tile.getDuct(DuctToken.FLUID) != null) {
            return new RetrieverFluid(tile, (byte)(side.ordinal() ^ 0x1), type);
        }
        if (tile.getDuct(DuctToken.ITEMS) != null) {
            return new RetrieverItem(tile, (byte)(side.ordinal() ^ 0x1), type);
        }
        return null;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        final int type = stack.func_77952_i() % 5;
        if (!StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.getInfoText("item.thermaldynamics.retriever.info"));
            if (StringHelper.displayShiftForDetail) {
                tooltip.add(StringHelper.shiftForDetails());
            }
            return;
        }
        if (ServoBase.canAlterRS(type)) {
            tooltip.add(StringHelper.localize("info.thermaldynamics.servo.redstoneInt"));
        }
        else {
            tooltip.add(StringHelper.localize("info.thermaldynamics.servo.redstoneExt"));
        }
        tooltip.add("§e" + StringHelper.localize("info.cofh.items") + "§r");
        tooltip.add("  " + StringHelper.localize("info.thermaldynamics.servo.extractRate") + ": " + "§f" + ((ServoItem.tickDelays[type] % 20 == 0) ? Integer.toString(ServoItem.tickDelays[type] / 20) : Float.toString(ServoItem.tickDelays[type] / 20.0f)) + "s" + "§r");
        tooltip.add("  " + StringHelper.localize("info.thermaldynamics.servo.maxStackSize") + ": " + "§f" + ServoItem.maxSize[type] + "§r");
        addFiltering(tooltip, type, Duct.Type.ITEM);
        if (ServoItem.multiStack[type]) {
            tooltip.add("  " + StringHelper.localize("info.thermaldynamics.servo.slotMulti"));
        }
        else {
            tooltip.add("  " + StringHelper.localize("info.thermaldynamics.servo.slotSingle"));
        }
        if (ServoItem.speedBoost[type] != 1) {
            tooltip.add("  " + StringHelper.localize("info.thermaldynamics.servo.speedBoost") + ": " + "§f" + ServoItem.speedBoost[type] + "x " + "§r");
        }
        tooltip.add("§e" + StringHelper.localize("info.cofh.fluids") + "§r");
        tooltip.add("  " + StringHelper.localize("info.thermaldynamics.servo.extractRate") + ": " + "§f" + Integer.toString((int)(ServoFluid.throttle[type] * 100.0f)) + "%" + "§r");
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
        ForgeRegistries.ITEMS.register(this.setRegistryName("retriever"));
        ThermalDynamics.proxy.addIModelRegister((IModelRegister)this);
        ItemRetriever.retrieverBasic = new ItemStack((Item)this, 1, 0);
        ItemRetriever.retrieverHardened = new ItemStack((Item)this, 1, 1);
        ItemRetriever.retrieverReinforced = new ItemStack((Item)this, 1, 2);
        ItemRetriever.retrieverSignalum = new ItemStack((Item)this, 1, 3);
        ItemRetriever.retrieverResonant = new ItemStack((Item)this, 1, 4);
        return true;
    }
    
    @Override
    public boolean initialize() {
        RecipeHelper.addShapedRecipe(ItemRetriever.retrieverBasic, new Object[] { "iGi", "IRI", 'i', "nuggetIron", 'G', "blockGlass", 'I', "ingotIron", 'R', Items.field_151061_bv });
        RecipeHelper.addShapedRecipe(ItemRetriever.retrieverHardened, new Object[] { "iGi", "IRI", 'i', "nuggetIron", 'G', "blockGlass", 'I', "ingotInvar", 'R', Items.field_151061_bv });
        RecipeHelper.addShapelessRecipe(ItemRetriever.retrieverHardened, new Object[] { ItemRetriever.retrieverBasic, "ingotInvar" });
        RecipeHelper.addShapedRecipe(ItemRetriever.retrieverReinforced, new Object[] { "iGi", "IRI", 'i', "nuggetIron", 'G', "blockGlass", 'I', "ingotElectrum", 'R', Items.field_151061_bv });
        RecipeHelper.addShapelessRecipe(ItemRetriever.retrieverReinforced, new Object[] { ItemRetriever.retrieverBasic, "ingotElectrum" });
        RecipeHelper.addShapelessRecipe(ItemRetriever.retrieverReinforced, new Object[] { ItemRetriever.retrieverHardened, "ingotElectrum" });
        RecipeHelper.addShapedRecipe(ItemRetriever.retrieverSignalum, new Object[] { "iGi", "IRI", 'i', "nuggetIron", 'G', "blockGlass", 'I', "ingotSignalum", 'R', Items.field_151061_bv });
        RecipeHelper.addShapelessRecipe(ItemRetriever.retrieverSignalum, new Object[] { ItemRetriever.retrieverBasic, "ingotSignalum" });
        RecipeHelper.addShapelessRecipe(ItemRetriever.retrieverSignalum, new Object[] { ItemRetriever.retrieverHardened, "ingotSignalum" });
        RecipeHelper.addShapelessRecipe(ItemRetriever.retrieverSignalum, new Object[] { ItemRetriever.retrieverReinforced, "ingotSignalum" });
        RecipeHelper.addShapedRecipe(ItemRetriever.retrieverResonant, new Object[] { "iGi", "IRI", 'i', "nuggetIron", 'G', "blockGlass", 'I', "ingotEnderium", 'R', Items.field_151061_bv });
        RecipeHelper.addShapelessRecipe(ItemRetriever.retrieverResonant, new Object[] { ItemRetriever.retrieverBasic, "ingotEnderium" });
        RecipeHelper.addShapelessRecipe(ItemRetriever.retrieverResonant, new Object[] { ItemRetriever.retrieverHardened, "ingotEnderium" });
        RecipeHelper.addShapelessRecipe(ItemRetriever.retrieverResonant, new Object[] { ItemRetriever.retrieverReinforced, "ingotEnderium" });
        RecipeHelper.addShapelessRecipe(ItemRetriever.retrieverResonant, new Object[] { ItemRetriever.retrieverSignalum, "ingotEnderium" });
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
        ItemRetriever.rarity = new EnumRarity[] { EnumRarity.COMMON, EnumRarity.COMMON, EnumRarity.UNCOMMON, EnumRarity.UNCOMMON, EnumRarity.RARE };
    }
}
