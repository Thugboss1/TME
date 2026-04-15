// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.potion.PotionSanguinare;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.config.Configs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemVampireFang extends VampirismItem
{
    private static final String name = "vampire_fang";
    
    public ItemVampireFang() {
        super("vampire_fang");
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack stack = playerIn.func_184586_b(handIn);
        if (!worldIn.field_72995_K) {
            if (Configs.disable_fang_infection) {
                playerIn.func_146105_b((ITextComponent)new TextComponentTranslation("text.vampirism.deactivated_by_serveradmin", new Object[0]), true);
            }
            else {
                if (Helper.canBecomeVampire(playerIn)) {
                    PotionSanguinare.addRandom((EntityLivingBase)playerIn, true);
                    playerIn.func_70690_d(new PotionEffect(ModPotions.poison, 60));
                }
                else if (Helper.isVampire((Entity)playerIn)) {
                    playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.already_vampire", new Object[0]));
                }
                else {
                    playerIn.func_145747_a(new TextComponentTranslation("text.vampirism.immune_to", new Object[0]).func_150257_a((ITextComponent)new TextComponentTranslation(ModPotions.sanguinare.func_76393_a(), new Object[0])));
                }
                stack.func_190918_g(1);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}
