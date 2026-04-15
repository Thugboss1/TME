// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.Item;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.common.entity.EntityBottledStar;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemBottledStar extends ItemMod
{
    public ItemBottledStar() {
        super("bottledstar");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        final ItemStack stack = playerIn.func_184586_b(hand);
        if (ManaItemHandler.requestManaExactForTool(stack, playerIn, 300, true)) {
            final EntityBottledStar star = new EntityBottledStar(worldIn, (EntityLivingBase)playerIn);
            worldIn.func_72838_d((Entity)star);
            playerIn.func_184811_cZ().func_185145_a((Item)this, 100);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}
