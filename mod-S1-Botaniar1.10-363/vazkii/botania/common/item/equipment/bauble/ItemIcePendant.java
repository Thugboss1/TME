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
import net.minecraft.enchantment.EnchantmentFrostWalker;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IBaubleRender;

public class ItemIcePendant extends ItemBauble implements IBaubleRender
{
    public ItemIcePendant() {
        super("icePendant");
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.AMULET;
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        super.onWornTick(stack, entity);
        if (!entity.field_70170_p.field_72995_K) {
            final boolean lastOnGround = entity.field_70122_E;
            entity.field_70122_E = true;
            EnchantmentFrostWalker.func_185266_a(entity, entity.field_70170_p, new BlockPos((Entity)entity), 8);
            entity.field_70122_E = lastOnGround;
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        if (type == RenderType.BODY) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            Helper.rotateIfSneaking(player);
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b();
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(-0.36f, -0.3f, armor ? 0.2f : 0.15f);
            GlStateManager.func_179114_b(-45.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            final TextureAtlasSprite gemIcon = MiscellaneousIcons.INSTANCE.snowflakePendantGem;
            final float f = gemIcon.func_94209_e();
            final float f2 = gemIcon.func_94212_f();
            final float f3 = gemIcon.func_94206_g();
            final float f4 = gemIcon.func_94210_h();
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, gemIcon.func_94211_a(), gemIcon.func_94216_b(), 0.03125f);
        }
    }
}
