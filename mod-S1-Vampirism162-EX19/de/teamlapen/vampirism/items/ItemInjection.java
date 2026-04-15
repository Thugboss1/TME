// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.potion.PotionSanguinare;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.config.Configs;
import de.teamlapen.vampirism.util.Helper;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;

public class ItemInjection extends VampirismItem
{
    public static final int META_GARLIC = 1;
    public static final int META_SANGUINARE = 2;
    public static final int META_COUNT = 3;
    private static final String regName = "injection";
    
    public ItemInjection() {
        super("injection");
        this.field_77787_bX = true;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 3; ++i) {
                items.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
        super.func_150895_a(tab, (NonNullList)items);
    }
    
    public String func_77667_c(final ItemStack stack) {
        switch (stack.func_77960_j()) {
            case 1: {
                return super.func_77667_c(stack) + ".garlic";
            }
            case 2: {
                return super.func_77667_c(stack) + ".sanguinare";
            }
            default: {
                return super.func_77667_c(stack);
            }
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack stack = playerIn.func_184586_b(handIn);
        if (stack.func_77960_j() == 2) {
            final IFactionPlayerHandler handler = VampirismAPI.getFactionPlayerHandler(playerIn);
            if (handler.getCurrentLevel(VReference.HUNTER_FACTION) > 0) {
                playerIn.openGui((Object)VampirismMod.instance, 5, worldIn, (int)playerIn.field_70165_t, (int)playerIn.field_70163_u, (int)playerIn.field_70161_v);
            }
            else if (Helper.canBecomeVampire(playerIn)) {
                if (Configs.disable_fang_infection) {
                    playerIn.func_146105_b((ITextComponent)new TextComponentTranslation("text.vampirism.deactivated_by_serveradmin", new Object[0]), true);
                }
                else {
                    PotionSanguinare.addRandom((EntityLivingBase)playerIn, true);
                    playerIn.func_70690_d(new PotionEffect(ModPotions.poison, 60));
                }
            }
            else if (Helper.isVampire((Entity)playerIn)) {
                playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.already_vampire", new Object[0]));
            }
            stack.func_190918_g(1);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
}
