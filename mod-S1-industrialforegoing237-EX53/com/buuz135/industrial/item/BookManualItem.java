// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item;

import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class BookManualItem extends IFCustomItem
{
    public BookManualItem() {
        super("book_manual");
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        BlockPos pos = playerIn.func_180425_c();
        if (playerIn.func_70093_af()) {
            final RayTraceResult result = this.func_77621_a(worldIn, playerIn, false);
            if (result != null && result.field_72313_a == RayTraceResult.Type.BLOCK) {
                pos = result.func_178782_a();
            }
        }
        playerIn.openGui((Object)IndustrialForegoing.instance, 0, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(handIn));
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapelessRecipe(new ItemStack((Item)this), Items.field_151121_aF, "logWood");
    }
}
