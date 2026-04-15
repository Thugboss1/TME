// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.armor.terrasteel;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.item.IBaubleRender;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import java.util.List;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import javax.annotation.Nullable;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.botania.api.mana.IManaGivingItem;
import vazkii.botania.api.item.IAncientWillContainer;
import vazkii.botania.api.mana.IManaDiscountArmor;

public class ItemTerrasteelHelm extends ItemTerrasteelArmor implements IManaDiscountArmor, IAncientWillContainer, IManaGivingItem
{
    private static final String TAG_ANCIENT_WILL = "AncientWill";
    
    public ItemTerrasteelHelm() {
        this("terrasteelHelm");
    }
    
    public ItemTerrasteelHelm(final String name) {
        super(EntityEquipmentSlot.HEAD, name);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        super.onArmorTick(world, player, stack);
        if (this.hasArmorSet(player)) {
            final int food = player.func_71024_bL().func_75116_a();
            if (food > 0 && food < 18 && player.func_70996_bM() && player.field_70173_aa % 80 == 0) {
                player.func_70691_i(1.0f);
            }
            ManaItemHandler.dispatchManaExact(stack, player, 1, true);
        }
    }
    
    @Override
    public float getDiscount(final ItemStack stack, final int slot, final EntityPlayer player, @Nullable final ItemStack tool) {
        return this.hasArmorSet(player) ? 0.2f : 0.0f;
    }
    
    @Override
    public void addAncientWill(final ItemStack stack, final int will) {
        ItemNBTHelper.setBoolean(stack, "AncientWill" + will, true);
    }
    
    @Override
    public boolean hasAncientWill(final ItemStack stack, final int will) {
        return hasAncientWill_(stack, will);
    }
    
    public static boolean hasAncientWill_(final ItemStack stack, final int will) {
        return ItemNBTHelper.getBoolean(stack, "AncientWill" + will, false);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addArmorSetDescription(final ItemStack stack, final List<String> list) {
        super.addArmorSetDescription(stack, list);
        for (int i = 0; i < 6; ++i) {
            if (this.hasAncientWill(stack, i)) {
                this.addStringToTooltip(I18n.func_135052_a("botania.armorset.will" + i + ".desc", new Object[0]), list);
            }
        }
    }
    
    public static boolean hasAnyWill(final ItemStack stack) {
        for (int i = 0; i < 6; ++i) {
            if (hasAncientWill_(stack, i)) {
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderOnPlayer(final ItemStack stack, final EntityPlayer player) {
        if (hasAnyWill(stack) && !((ItemTerrasteelArmor)stack.func_77973_b()).hasPhantomInk(stack)) {
            GlStateManager.func_179094_E();
            final float f = MiscellaneousIcons.INSTANCE.terrasteelHelmWillIcon.func_94209_e();
            final float f2 = MiscellaneousIcons.INSTANCE.terrasteelHelmWillIcon.func_94212_f();
            final float f3 = MiscellaneousIcons.INSTANCE.terrasteelHelmWillIcon.func_94206_g();
            final float f4 = MiscellaneousIcons.INSTANCE.terrasteelHelmWillIcon.func_94210_h();
            IBaubleRender.Helper.translateToHeadLevel(player);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(-0.26f, -1.45f, -0.39f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, MiscellaneousIcons.INSTANCE.terrasteelHelmWillIcon.func_94211_a(), MiscellaneousIcons.INSTANCE.terrasteelHelmWillIcon.func_94216_b(), 0.0625f);
            GlStateManager.func_179121_F();
        }
    }
    
    @SubscribeEvent
    public void onEntityAttacked(final LivingHurtEvent event) {
        final Entity attacker = event.getSource().func_76364_f();
        if (attacker instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)attacker;
            if (this.hasArmorSet(player)) {
                final boolean crit = player.field_70143_R > 0.0f && !player.field_70122_E && !player.func_70617_f_() && !player.func_70090_H() && !player.func_70644_a(MobEffects.field_76440_q) && !player.func_184218_aH();
                final ItemStack stack = player.func_184582_a(EntityEquipmentSlot.HEAD);
                if (crit && !stack.func_190926_b() && stack.func_77973_b() instanceof ItemTerrasteelHelm) {
                    final boolean ahrim = this.hasAncientWill(stack, 0);
                    final boolean dharok = this.hasAncientWill(stack, 1);
                    final boolean guthan = this.hasAncientWill(stack, 2);
                    final boolean torag = this.hasAncientWill(stack, 3);
                    final boolean verac = this.hasAncientWill(stack, 4);
                    final boolean karil = this.hasAncientWill(stack, 5);
                    if (ahrim) {
                        event.getEntityLiving().func_70690_d(new PotionEffect(MobEffects.field_76437_t, 20, 1));
                    }
                    if (dharok) {
                        event.setAmount(event.getAmount() * (1.0f + (1.0f - player.func_110143_aJ() / player.func_110138_aP()) * 0.5f));
                    }
                    if (guthan) {
                        player.func_70691_i(event.getAmount() * 0.25f);
                    }
                    if (torag) {
                        event.getEntityLiving().func_70690_d(new PotionEffect(MobEffects.field_76421_d, 60, 1));
                    }
                    if (verac) {
                        event.getSource().func_76348_h();
                    }
                    if (karil) {
                        event.getEntityLiving().func_70690_d(new PotionEffect(MobEffects.field_82731_v, 60, 1));
                    }
                }
            }
        }
    }
}
