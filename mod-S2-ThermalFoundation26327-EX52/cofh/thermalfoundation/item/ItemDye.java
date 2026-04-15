// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.core.util.helpers.ColorHelper;
import cofh.core.util.helpers.ItemHelper;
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

public class ItemDye extends ItemMulti implements IInitializer
{
    public static ItemStack dyeBlack;
    public static ItemStack dyeRed;
    public static ItemStack dyeGreen;
    public static ItemStack dyeBrown;
    public static ItemStack dyeBlue;
    public static ItemStack dyePurple;
    public static ItemStack dyeCyan;
    public static ItemStack dyeLightGray;
    public static ItemStack dyeGray;
    public static ItemStack dyePink;
    public static ItemStack dyeLime;
    public static ItemStack dyeYellow;
    public static ItemStack dyeLightBlue;
    public static ItemStack dyeMagenta;
    public static ItemStack dyeOrange;
    public static ItemStack dyeWhite;
    
    public ItemDye() {
        super("thermalfoundation");
        this.func_77655_b("dye");
        this.func_77637_a(ThermalFoundation.tabItems);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return EnumActionResult.PASS;
    }
    
    public int colorMultiplier(final ItemStack stack, final int tintIndex) {
        return ColorHelper.getDyeColor(ItemHelper.getItemDamage(stack));
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("dye"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        ItemDye.dyeBlack = this.addOreDictItem(0, "dyeBlack");
        ItemDye.dyeRed = this.addOreDictItem(1, "dyeRed");
        ItemDye.dyeGreen = this.addOreDictItem(2, "dyeGreen");
        ItemDye.dyeBrown = this.addOreDictItem(3, "dyeBrown");
        ItemDye.dyeBlue = this.addOreDictItem(4, "dyeBlue");
        ItemDye.dyePurple = this.addOreDictItem(5, "dyePurple");
        ItemDye.dyeCyan = this.addOreDictItem(6, "dyeCyan");
        ItemDye.dyeLightGray = this.addOreDictItem(7, "dyeLightGray");
        ItemDye.dyeGray = this.addOreDictItem(8, "dyeGray");
        ItemDye.dyePink = this.addOreDictItem(9, "dyePink");
        ItemDye.dyeLime = this.addOreDictItem(10, "dyeLime");
        ItemDye.dyeYellow = this.addOreDictItem(11, "dyeYellow");
        ItemDye.dyeLightBlue = this.addOreDictItem(12, "dyeLightBlue");
        ItemDye.dyeMagenta = this.addOreDictItem(13, "dyeMagenta");
        ItemDye.dyeOrange = this.addOreDictItem(14, "dyeOrange");
        ItemDye.dyeWhite = this.addOreDictItem(15, "dyeWhite");
        OreDictionary.registerOre("dye", new ItemStack((Item)this, 1, 32767));
        return true;
    }
    
    public boolean initialize() {
        return true;
    }
}
