// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.BaubleType;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IBaubleRender;

public class ItemSuperLavaPendant extends ItemBauble implements IBaubleRender
{
    public ItemSuperLavaPendant() {
        super("superLavaPendant");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase living) {
        living.field_70178_ae = true;
    }
    
    @Override
    public void onUnequipped(final ItemStack stack, final EntityLivingBase living) {
        living.field_70178_ae = false;
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.AMULET;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        if (type == RenderType.BODY) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            Helper.rotateIfSneaking(player);
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b();
            GlStateManager.func_179139_a(0.5, 0.5, 0.5);
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179137_b(-0.5, -0.9, armor ? -0.4 : -0.25);
            final TextureAtlasSprite gemIcon = MiscellaneousIcons.INSTANCE.crimsonGem;
            final float f = gemIcon.func_94209_e();
            final float f2 = gemIcon.func_94212_f();
            final float f3 = gemIcon.func_94206_g();
            final float f4 = gemIcon.func_94210_h();
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, gemIcon.func_94211_a(), gemIcon.func_94216_b(), 0.03125f);
        }
    }
}
