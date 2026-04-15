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
import vazkii.botania.api.item.IBaubleRender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemSuperCloudPendant extends ItemCloudPendant
{
    public ItemSuperCloudPendant() {
        super("superCloudPendant");
    }
    
    @Override
    public int getMaxAllowedJumps() {
        return 3;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IBaubleRender.RenderType type, final float partialTicks) {
        if (type == IBaubleRender.RenderType.BODY) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            IBaubleRender.Helper.rotateIfSneaking(player);
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b();
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(-0.2f, -0.45f, armor ? 0.2f : 0.15f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            final TextureAtlasSprite gemIcon = MiscellaneousIcons.INSTANCE.nimbusGem;
            final float f = gemIcon.func_94209_e();
            final float f2 = gemIcon.func_94212_f();
            final float f3 = gemIcon.func_94206_g();
            final float f4 = gemIcon.func_94210_h();
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, gemIcon.func_94211_a(), gemIcon.func_94216_b(), 0.03125f);
        }
    }
}
