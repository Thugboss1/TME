// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ItemDoubleCrossbow extends ItemSimpleCrossbow
{
    public ItemDoubleCrossbow(final String regName, final float speed, final int coolDownTicks, final int maxDamage) {
        super(regName, speed, coolDownTicks, maxDamage);
    }
    
    @Nullable
    @Override
    public ISkill getRequiredSkill(@Nonnull final ItemStack stack) {
        return HunterSkills.double_crossbow;
    }
    
    @Override
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack stack = playerIn.func_184586_b(handIn);
        this.shoot(playerIn, 0.0f, 0.0f, worldIn, stack, handIn);
        this.shoot(playerIn, -0.2f, 0.0f, worldIn, stack, handIn);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @Override
    protected boolean isIgnoreHurtTime(final ItemStack crossbow) {
        return true;
    }
}
