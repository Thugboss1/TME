// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.projectile.EntityFishHook;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishingRod;

public class ItemFishingRodCore extends ItemFishingRod
{
    protected String repairIngot;
    protected Item.ToolMaterial toolMaterial;
    protected int luckModifier;
    protected int speedModifier;
    protected boolean showInCreative;
    
    public ItemFishingRodCore(final Item.ToolMaterial toolMaterial) {
        this.repairIngot = "";
        this.luckModifier = 0;
        this.speedModifier = 0;
        this.showInCreative = true;
        this.toolMaterial = toolMaterial;
        this.func_77625_d(1);
        this.func_77656_e(toolMaterial.func_77997_a() + 5);
        this.func_185043_a(new ResourceLocation("cast"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entityIn) {
                return (entityIn == null) ? 0.0f : (((entityIn.func_184614_ca() == stack || entityIn.func_184592_cb() == stack) && entityIn instanceof EntityPlayer && ((EntityPlayer)entityIn).field_71104_cf != null) ? 1.0f : 0.0f);
            }
        });
    }
    
    public ItemFishingRodCore setRepairIngot(final String repairIngot) {
        this.repairIngot = repairIngot;
        return this;
    }
    
    public ItemFishingRodCore setShowInCreative(final boolean showInCreative) {
        this.showInCreative = showInCreative;
        return this;
    }
    
    public ItemFishingRodCore setLuckModifier(final int luckModifier) {
        this.luckModifier = luckModifier;
        return this;
    }
    
    public ItemFishingRodCore setSpeedModifier(final int speedModifier) {
        this.speedModifier = speedModifier;
        return this;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab) && this.showInCreative) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
        }
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return ItemHelper.isOreNameEqual(stack, this.repairIngot);
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return this.toolMaterial.func_77995_e();
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.field_71104_cf != null) {
            final int i = player.field_71104_cf.func_146034_e();
            stack.func_77972_a(i, (EntityLivingBase)player);
            player.func_184609_a(hand);
        }
        else {
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187612_G, SoundCategory.NEUTRAL, 0.5f, 0.4f / (ItemFishingRodCore.field_77697_d.nextFloat() * 0.4f + 0.8f));
            if (ServerHelper.isServerWorld(world)) {
                final EntityFishHook hook = new EntityFishHook(world, player);
                final int enchantSpeed = EnchantmentHelper.func_191528_c(stack);
                hook.func_191516_a(Math.min(this.speedModifier + enchantSpeed, 5));
                final int enchantLuck = EnchantmentHelper.func_191529_b(stack);
                hook.func_191517_b(this.luckModifier + enchantLuck);
                world.func_72838_d((Entity)hook);
            }
            player.func_184609_a(hand);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}
