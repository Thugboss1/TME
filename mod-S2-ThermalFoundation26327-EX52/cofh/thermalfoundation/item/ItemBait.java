// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item;

import net.minecraftforge.fml.common.Loader;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.ItemStack;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemBait extends ItemMulti implements IInitializer
{
    public static ItemStack baitBasic;
    public static ItemStack baitRich;
    public static ItemStack baitFlux;
    
    public ItemBait() {
        super("thermalfoundation");
        this.func_77655_b("bait");
        this.func_77637_a(ThermalFoundation.tabUtils);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return EnumActionResult.PASS;
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("bait"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        ItemBait.baitBasic = this.addItem(0, "baitBasic");
        ItemBait.baitRich = this.addItem(1, "baitRich");
        ItemBait.baitFlux = this.addItem(2, "baitFlux", EnumRarity.UNCOMMON);
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(ItemBait.baitBasic, 4), new Object[] { "dustWood", "slimeball", Items.field_151025_P });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(ItemBait.baitBasic, 4), new Object[] { "dustWood", ItemMaterial.globRosin, Items.field_151025_P });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(ItemBait.baitRich, 4), new Object[] { "dustWood", "slimeball", Items.field_151025_P, Items.field_151075_bm });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(ItemBait.baitRich, 4), new Object[] { "dustWood", ItemMaterial.globRosin, Items.field_151025_P, Items.field_151075_bm });
        if (!Loader.isModLoaded("thermalexpansion")) {
            RecipeHelper.addShapelessRecipe(ItemBait.baitFlux, new Object[] { ItemBait.baitRich, "dustRedstone" });
        }
        return true;
    }
}
