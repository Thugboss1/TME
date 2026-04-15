// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.Item;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.common.entity.EntityPetPixie;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemBottledPixie extends ItemMod
{
    public ItemBottledPixie() {
        super("bottledpixie");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        final ItemStack stack = playerIn.func_184586_b(hand);
        if (ManaItemHandler.requestManaExactForTool(stack, playerIn, 300, true)) {
            final EntityPetPixie p = new EntityPetPixie(worldIn);
            p.func_70107_b(playerIn.field_70165_t, playerIn.field_70163_u + 1.5, playerIn.field_70161_v);
            p.setProps((EntityLivingBase)playerIn, 3.5f);
            p.func_180482_a(playerIn.field_70170_p.func_175649_E(new BlockPos((Entity)p)), (IEntityLivingData)null);
            if (!worldIn.field_72995_K) {
                worldIn.func_72838_d((Entity)p);
            }
            playerIn.func_184811_cZ().func_185145_a((Item)this, 240);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}
