// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import baubles.api.BaubleType;
import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.init.MobEffects;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IBaubleRender;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemThirdEye extends ItemBauble implements IManaUsingItem, IBaubleRender
{
    private static final int COST = 2;
    
    public ItemThirdEye() {
        super("thirdEye");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        if (!(player instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer eplayer = (EntityPlayer)player;
        final double range = 24.0;
        final AxisAlignedBB aabb = new AxisAlignedBB(player.field_70165_t, player.field_70163_u, player.field_70161_v, player.field_70165_t, player.field_70163_u, player.field_70161_v).func_186662_g(range);
        final List<EntityLivingBase> mobs = player.field_70170_p.func_175647_a((Class)EntityLivingBase.class, aabb, e -> e instanceof IMob);
        if (!mobs.isEmpty()) {
            for (final EntityLivingBase e : mobs) {
                final PotionEffect potion = e.func_70660_b(MobEffects.field_188423_x);
                if ((potion == null || potion.func_76459_b() <= 2) && ManaItemHandler.requestManaExact(stack, eplayer, 2, true)) {
                    e.func_70690_d(new PotionEffect(MobEffects.field_188423_x, 12, 0));
                }
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.BODY;
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        if (type == RenderType.BODY) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            Helper.rotateIfSneaking(player);
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b();
            final double scale = 0.6;
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179137_b(-0.3, -0.6, armor ? -0.18 : -0.12);
            GlStateManager.func_179139_a(scale, scale, scale);
            for (int i = 0; i < 3; ++i) {
                GlStateManager.func_179094_E();
                float width = 0.0625f;
                switch (i) {
                    case 1: {
                        final double scale2 = 0.75;
                        width /= 2.0f;
                        GlStateManager.func_179137_b(0.15, 0.15, -0.05);
                        final double time = ClientTickHandler.total * 0.12;
                        final double dist = 0.05;
                        GlStateManager.func_179137_b(Math.sin(time) * dist, Math.cos(time * 0.5) * dist, 0.0);
                        GlStateManager.func_179139_a(scale2, scale2, scale2);
                        break;
                    }
                    case 2: {
                        GlStateManager.func_179137_b(0.0, 0.0, -0.05);
                        break;
                    }
                }
                final TextureAtlasSprite gemIcon = MiscellaneousIcons.INSTANCE.thirdEyeLayers[i];
                final float f = gemIcon.func_94209_e();
                final float f2 = gemIcon.func_94212_f();
                final float f3 = gemIcon.func_94206_g();
                final float f4 = gemIcon.func_94210_h();
                IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, gemIcon.func_94211_a(), gemIcon.func_94216_b(), width);
                GlStateManager.func_179121_F();
            }
        }
    }
}
