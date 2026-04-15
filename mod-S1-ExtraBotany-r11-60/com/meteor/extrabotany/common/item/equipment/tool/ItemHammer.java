// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import com.meteor.extrabotany.ExtraBotanyCreativeTab;
import net.minecraft.item.Item;
import vazkii.botania.api.mana.IManaUsingItem;
import com.meteor.extrabotany.api.item.IHammer;
import com.meteor.extrabotany.client.render.IModelReg;
import net.minecraft.item.ItemPickaxe;

public class ItemHammer extends ItemPickaxe implements IModelReg, IHammer, IManaUsingItem
{
    private static final int MANA_PER_DAMAGE = 60;
    
    public ItemHammer(final String name, final Item.ToolMaterial material) {
        super(material);
        this.func_77637_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("extrabotany", name));
        this.func_77655_b(name);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(@Nonnull final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item\\.", "item.extrabotany:");
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int par4, final boolean par5) {
        if (!world.field_72995_K && player instanceof EntityPlayer && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, 120, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public boolean isHammer() {
        return true;
    }
    
    @SubscribeEvent
    public void onMining(final PlayerEvent.BreakSpeed event) {
        if (event.getEntityPlayer().func_184614_ca().func_77973_b() instanceof IHammer) {
            event.setNewSpeed(event.getOriginalSpeed() * 1.25f);
        }
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
}
