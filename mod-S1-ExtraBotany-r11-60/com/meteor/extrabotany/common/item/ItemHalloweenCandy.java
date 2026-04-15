// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityZombie;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.client.ClientProxy;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;

public class ItemHalloweenCandy extends ItemFoodMod
{
    final int types = 3;
    
    public ItemHalloweenCandy() {
        super(2, 0.15f, false, "candy");
        this.func_77627_a(true);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack itemstack = playerIn.func_184586_b(handIn);
        playerIn.func_184598_c(handIn);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
    }
    
    public void func_77849_c(final ItemStack stack, final World worldIn, final EntityPlayer player) {
        super.func_77849_c(stack, worldIn, player);
        if (player.func_70996_bM()) {
            player.func_70691_i(4.0f);
        }
        switch (stack.func_77960_j()) {
            case 0: {
                player.func_70690_d(new PotionEffect(MobEffects.field_76424_c, 200, 1));
                break;
            }
            case 1: {
                player.func_70690_d(new PotionEffect(MobEffects.field_76430_j, 200, 1));
                break;
            }
            case 2: {
                player.func_70690_d(new PotionEffect(MobEffects.field_76422_e, 200, 1));
                break;
            }
        }
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public String func_77667_c(final ItemStack stack) {
        String name = "candy";
        if (ClientProxy.christmas) {
            name = "candychris";
        }
        return "item." + name + stack.func_77960_j();
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 3; ++i) {
                stacks.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        for (int i = 0; i < 3; ++i) {
            ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation("extrabotany:candy" + i, "inventory"));
        }
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 14;
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onSpawn(final LivingSpawnEvent.SpecialSpawn event) {
        if (!ConfigHandler.ENABLE_CANDYBAGDROP) {
            return;
        }
        if ((event.getEntityLiving() instanceof EntityZombie || event.getEntityLiving() instanceof EntitySkeleton) && Math.random() < ConfigHandler.CANDYBAG_DROPCHANCE && event.getEntityLiving().func_184592_cb() == ItemStack.field_190927_a) {
            event.getEntityLiving().func_184611_a(EnumHand.OFF_HAND, new ItemStack(ModItems.candybag));
            ((EntityMob)event.getEntityLiving()).func_184642_a(EntityEquipmentSlot.OFFHAND, 1.0f);
        }
    }
}
