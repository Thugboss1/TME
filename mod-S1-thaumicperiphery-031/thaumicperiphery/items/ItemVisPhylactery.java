// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.items;

import thaumcraft.client.lib.UtilsFX;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import thaumicperiphery.crafting.PhantomInkRecipe;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.util.NonNullList;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.InventoryPlayer;
import thaumcraft.api.items.RechargeHelper;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.items.IRechargable;
import baubles.api.render.IRenderBauble;
import baubles.api.IBauble;

public class ItemVisPhylactery extends ItemBase implements IBauble, IRenderBauble, IRechargable
{
    private static final ResourceLocation TEXTURE;
    private static ModelBiped model;
    
    public ItemVisPhylactery() {
        super("vis_phylactery");
        this.func_77625_d(1);
    }
    
    public EnumRarity func_77613_e(final ItemStack itemstack) {
        return EnumRarity.RARE;
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.AMULET;
    }
    
    public int getMaxCharge(final ItemStack arg0, final EntityLivingBase arg1) {
        return 300;
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack stack, final EntityLivingBase arg1) {
        return IRechargable.EnumChargeDisplay.NORMAL;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        if (entity instanceof EntityPlayer && !entity.field_70170_p.field_72995_K) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (player.field_70173_aa % 5 == 0) {
                if (AuraHelper.getVis(player.field_70170_p, player.func_180425_c()) > 50.0f) {
                    RechargeHelper.rechargeItem(player.field_70170_p, stack, player.func_180425_c(), player, 1);
                }
                if (RechargeHelper.getCharge(stack) > 0) {
                    NonNullList<ItemStack> inv = (NonNullList<ItemStack>)player.field_71071_by.field_70462_a;
                    for (int a = 0; a < InventoryPlayer.func_70451_h(); ++a) {
                        if (((ItemStack)inv.get(a)).func_77973_b() != this && RechargeHelper.rechargeItemBlindly((ItemStack)inv.get(a), player, 1) > 0.0f) {
                            RechargeHelper.consumeCharge(stack, (EntityLivingBase)player, 1);
                            return;
                        }
                    }
                    final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
                    for (int a2 = 1; a2 < baubles.getSlots(); ++a2) {
                        if (((ItemStack)inv.get(a2)).func_77973_b() != this && RechargeHelper.rechargeItemBlindly(baubles.getStackInSlot(a2), player, 1) > 0.0f) {
                            RechargeHelper.consumeCharge(stack, (EntityLivingBase)player, 1);
                            return;
                        }
                    }
                    inv = (NonNullList<ItemStack>)player.field_71071_by.field_70460_b;
                    for (int a2 = 0; a2 < inv.size(); ++a2) {
                        if (RechargeHelper.rechargeItemBlindly((ItemStack)inv.get(a2), player, 1) > 0.0f) {
                            RechargeHelper.consumeCharge(stack, (EntityLivingBase)player, 1);
                            return;
                        }
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(TextFormatting.AQUA + I18n.func_74838_a("item.amulet_vis.text"));
    }
    
    @SideOnly(Side.CLIENT)
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IRenderBauble.RenderType type, final float partialTicks) {
        if (type == IRenderBauble.RenderType.BODY && !PhantomInkRecipe.hasPhantomInk(stack)) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(ItemVisPhylactery.TEXTURE);
            IRenderBauble.Helper.rotateIfSneaking(player);
            GlStateManager.func_179109_b(0.0f, -5.0E-4f, 0.0f);
            final float s = 0.065625f;
            GlStateManager.func_179152_a(s, s, s);
            if (ItemVisPhylactery.model == null) {
                ItemVisPhylactery.model = new ModelBiped();
            }
            ItemVisPhylactery.model.field_78115_e.func_78785_a(1.0f);
            GlStateManager.func_179152_a(2.5f, -3.0f, 2.5f);
            GlStateManager.func_179109_b(-0.5f, -1.5f, -0.725f);
            UtilsFX.renderTextureIn3D(0.9609375f, 0.0f, 1.0f, 0.09375f, 5, 6, 0.25f);
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("thaumicperiphery", "textures/model/vis_phylactery.png");
    }
}
