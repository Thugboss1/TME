// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.init.Items;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.EnumAction;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.potion.blood.BloodPotions;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class ItemBloodPotion extends VampirismItem
{
    private static final String regName = "blood_potion";
    
    public ItemBloodPotion() {
        super("blood_potion");
        this.func_77656_e(1);
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)null);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (Minecraft.func_71410_x().field_71439_g != null) {
            BloodPotions.addTooltip(stack, tooltip, HunterPlayer.get((EntityPlayer)Minecraft.func_71410_x().field_71439_g));
        }
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.DRINK;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 32;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack stack = playerIn.func_184586_b(handIn);
        if (FactionPlayerHandler.get(playerIn).isInFaction(VReference.HUNTER_FACTION)) {
            playerIn.func_184598_c(handIn);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving) {
        final EntityPlayer entityplayer = (entityLiving instanceof EntityPlayer) ? entityLiving : null;
        if (!worldIn.field_72995_K) {
            BloodPotions.applyEffects(stack, entityLiving);
        }
        if (entityplayer == null || !entityplayer.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
            if (stack.func_190926_b()) {
                return new ItemStack(Items.field_151069_bo);
            }
            if (entityplayer != null) {
                entityplayer.field_71071_by.func_70441_a(new ItemStack(Items.field_151069_bo));
            }
        }
        return stack;
    }
}
