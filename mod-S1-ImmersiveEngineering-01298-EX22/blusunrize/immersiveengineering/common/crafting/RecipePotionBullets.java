// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipePotionBullets extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        ItemStack bullet = ItemStack.field_190927_a;
        ItemStack potion = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (bullet.func_190926_b() && isPotionBullet(stackInSlot)) {
                    bullet = stackInSlot;
                }
                else {
                    if (!potion.func_190926_b() || !(stackInSlot.func_77973_b() instanceof ItemPotion)) {
                        return false;
                    }
                    potion = stackInSlot;
                }
            }
        }
        return !bullet.func_190926_b() && !potion.func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack bullet = ItemStack.field_190927_a;
        ItemStack potion = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (bullet.func_190926_b() && isPotionBullet(stackInSlot)) {
                    bullet = stackInSlot;
                }
                else if (potion.func_190926_b() && stackInSlot.func_77973_b() instanceof ItemPotion) {
                    potion = stackInSlot;
                }
            }
        }
        final ItemStack newBullet = Utils.copyStackWithAmount(bullet, 1);
        ItemNBTHelper.setItemStack(newBullet, "potion", potion.func_77946_l());
        return newBullet;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2 && height >= 2;
    }
    
    public ItemStack func_77571_b() {
        return BulletHandler.getBulletStack("potion");
    }
    
    public static boolean isPotionBullet(final ItemStack stack) {
        return IEContent.itemBullet.equals(stack.func_77973_b()) && "potion".equals(ItemNBTHelper.getString(stack, "bullet"));
    }
}
