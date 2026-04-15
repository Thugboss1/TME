// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.material;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.common.Botania;
import vazkii.botania.common.lib.LibItemNames;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.entity.EntityEnderAirBottle;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemDye;
import vazkii.botania.common.entity.EntityDoppleganger;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.init.Items;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.recipe.IElvenItem;
import vazkii.botania.api.recipe.IFlowerComponent;
import vazkii.botania.common.item.ItemMod;

public class ItemManaResource extends ItemMod implements IFlowerComponent, IElvenItem
{
    final int types = 24;
    
    public ItemManaResource() {
        super("manaResource");
        this.func_77627_a(true);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onPlayerInteract(final PlayerInteractEvent.RightClickBlock event) {
        final ItemStack stack = event.getItemStack();
        final boolean correctStack = !stack.func_190926_b() && stack.func_77973_b() == Items.field_151069_bo;
        final boolean ender = event.getWorld().field_73011_w instanceof WorldProviderEnd;
        if (correctStack && ender) {
            if (event.getWorld().field_72995_K) {
                event.getEntityPlayer().func_184609_a(event.getHand());
            }
            else {
                final ItemStack stack2 = new ItemStack((Item)this, 1, 15);
                ItemHandlerHelper.giveItemToPlayer(event.getEntityPlayer(), stack2);
                stack.func_190918_g(1);
                event.getWorld().func_184133_a((EntityPlayer)null, event.getPos(), SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.5f, 1.0f);
            }
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.SUCCESS);
        }
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77952_i() == 4 || stack.func_77952_i() == 14) {
            return EntityDoppleganger.spawn(player, stack, world, pos, stack.func_77952_i() == 14) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
        }
        if (stack.func_77952_i() == 20 && ItemDye.applyBonemeal(stack, world, pos, player, hand)) {
            if (!world.field_72995_K) {
                world.func_175718_b(2005, pos, 0);
            }
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(player, world, pos, hand, side, par8, par9, par10);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77952_i() == 15) {
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.PLAYERS, 0.5f, 0.4f / (ItemManaResource.field_77697_d.nextFloat() * 0.4f + 0.8f));
            if (!world.field_72995_K) {
                final EntityEnderAirBottle b = new EntityEnderAirBottle(world, (EntityLivingBase)player);
                b.func_184538_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, 1.5f, 1.0f);
                world.func_72838_d((Entity)b);
            }
            else {
                player.func_184609_a(hand);
            }
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 24; ++i) {
                if (!"UNUSED".equals(LibItemNames.MANA_RESOURCE_NAMES[i])) {
                    if (Botania.gardenOfGlassLoaded || (i != 20 && i != 21)) {
                        stacks.add((Object)new ItemStack((Item)this, 1, i));
                    }
                }
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return "item." + LibItemNames.MANA_RESOURCE_NAMES[Math.min(23, stack.func_77952_i())];
    }
    
    @Override
    public int getParticleColor(final ItemStack stack) {
        return 10158080;
    }
    
    @Override
    public boolean isElvenItem(final ItemStack stack) {
        final int meta = stack.func_77952_i();
        return meta == 7 || meta == 8 || meta == 9;
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack itemStack) {
        return (itemStack.func_77952_i() == 11) ? itemStack.func_77946_l() : ItemStack.field_190927_a;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        for (int i = 0; i < LibItemNames.MANA_RESOURCE_NAMES.length; ++i) {
            if (!"UNUSED".equals(LibItemNames.MANA_RESOURCE_NAMES[i])) {
                ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation("botania:" + LibItemNames.MANA_RESOURCE_NAMES[i], "inventory"));
            }
        }
    }
}
