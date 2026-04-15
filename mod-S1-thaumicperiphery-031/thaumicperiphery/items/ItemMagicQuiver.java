// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.items;

import net.minecraft.stats.StatList;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.Entity;
import thaumicperiphery.entities.EntityMagicArrow;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBow;
import net.minecraftforge.event.entity.player.ArrowLooseEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import baubles.api.BaublesApi;
import net.minecraftforge.event.entity.player.ArrowNockEvent;
import net.minecraft.client.renderer.GlStateManager;
import thaumicperiphery.crafting.PhantomInkRecipe;
import baubles.api.BaubleType;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.items.RechargeHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import thaumicperiphery.render.ModelQuiver;
import thaumcraft.api.items.IRechargable;
import baubles.api.render.IRenderBauble;
import baubles.api.IBauble;

public class ItemMagicQuiver extends ItemBase implements IBauble, IRenderBauble, IRechargable
{
    public static final int VIS_COST = 1;
    private static ModelQuiver model;
    
    public ItemMagicQuiver() {
        super("magic_quiver");
        this.func_77625_d(1);
        this.func_77627_a(false);
        this.func_185043_a(new ResourceLocation("thaumicperiphery", "charge"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                if (entity instanceof EntityPlayer) {
                    return RechargeHelper.getChargePercentage(stack, (EntityPlayer)entity);
                }
                return 0.0f;
            }
        });
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.RARE;
    }
    
    public boolean willAutoSync(final ItemStack stack, final EntityLivingBase entity) {
        return true;
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.BODY;
    }
    
    @SideOnly(Side.CLIENT)
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IRenderBauble.RenderType type, final float partialTicks) {
        if (type != IRenderBauble.RenderType.BODY || PhantomInkRecipe.hasPhantomInk(stack)) {
            return;
        }
        IRenderBauble.Helper.rotateIfSneaking(player);
        final float s = 0.0625f;
        GlStateManager.func_179152_a(s, s, s);
        if (ItemMagicQuiver.model == null) {
            ItemMagicQuiver.model = new ModelQuiver(0.03125f);
        }
        final float fill = RechargeHelper.getChargePercentage(stack, player);
        ItemMagicQuiver.model.render(player, fill, 1.0f);
    }
    
    public int getMaxCharge(final ItemStack stack, final EntityLivingBase player) {
        return 100;
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack stack, final EntityLivingBase player) {
        return IRechargable.EnumChargeDisplay.NORMAL;
    }
    
    @SubscribeEvent
    public void onArrowNock(final ArrowNockEvent event) {
        if (event.hasAmmo()) {
            return;
        }
        final EntityPlayer player = event.getEntityPlayer();
        if (player == null) {
            return;
        }
        final ItemStack body = BaublesApi.getBaublesHandler(player).getStackInSlot(5);
        if (body.func_77973_b() == this && RechargeHelper.getCharge(body) >= 1) {
            player.func_184598_c(event.getHand());
            event.setAction(new ActionResult(EnumActionResult.SUCCESS, (Object)event.getBow()));
        }
    }
    
    @SubscribeEvent
    public void onArrowLoose(final ArrowLooseEvent event) {
        if (event.hasAmmo()) {
            return;
        }
        final EntityPlayer player = event.getEntityPlayer();
        if (player == null) {
            return;
        }
        final ItemStack body = BaublesApi.getBaublesHandler(player).getStackInSlot(5);
        if (body.func_77973_b() == this && RechargeHelper.getCharge(body) >= 1) {
            event.setCanceled(true);
            final ItemStack bow = event.getBow();
            final int charge = event.getCharge();
            final ItemBow itemBow = (bow.func_77973_b() instanceof ItemBow) ? bow.func_77973_b() : Items.field_151031_f;
            final float vel = ItemBow.func_185059_b(charge);
            if (vel >= 0.1 && RechargeHelper.consumeCharge(body, (EntityLivingBase)player, 1)) {
                final World world = event.getWorld();
                if (!world.field_72995_K) {
                    final EntityMagicArrow arrow = new EntityMagicArrow(world, (EntityLivingBase)player);
                    arrow.func_184547_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, vel * 3.0f, 1.0f);
                    final int power = EnchantmentHelper.func_77506_a(Enchantments.field_185309_u, bow);
                    final int punch = EnchantmentHelper.func_77506_a(Enchantments.field_185310_v, bow);
                    if (vel == 1.0f) {
                        arrow.func_70243_d(true);
                    }
                    if (power > 0) {
                        arrow.func_70239_b(arrow.func_70242_d() + power * 0.3 + 0.5);
                    }
                    if (punch > 0) {
                        arrow.func_70240_a(punch);
                    }
                    bow.func_77972_a(1, (EntityLivingBase)player);
                    world.func_72838_d((Entity)arrow);
                }
                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.PLAYERS, 1.0f, 1.0f / (ItemMagicQuiver.field_77697_d.nextFloat() * 0.4f + 1.2f) + vel * 0.5f);
                player.func_71029_a(StatList.func_188057_b(bow.func_77973_b()));
            }
        }
    }
}
