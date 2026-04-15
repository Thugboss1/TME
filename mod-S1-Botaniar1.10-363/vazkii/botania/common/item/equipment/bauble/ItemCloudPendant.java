// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.UUID;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketJump;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IBaubleRender;

public class ItemCloudPendant extends CloudPendantShim implements IBaubleRender
{
    private static int timesJumped;
    private static boolean jumpDown;
    
    public ItemCloudPendant(final String name) {
        super(name);
    }
    
    public ItemCloudPendant() {
        this("cloudPendant");
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.AMULET;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientWornTick(final ItemStack stack, final EntityLivingBase player) {
        if (player instanceof EntityPlayerSP && player == Minecraft.func_71410_x().field_71439_g) {
            final EntityPlayerSP playerSp = (EntityPlayerSP)player;
            final UUID uuid = playerSp.func_110124_au();
            if (playerSp.field_70122_E) {
                ItemCloudPendant.timesJumped = 0;
            }
            else if (playerSp.field_71158_b.field_78901_c) {
                if (!ItemCloudPendant.jumpDown && ItemCloudPendant.timesJumped < this.getMaxAllowedJumps()) {
                    playerSp.func_70664_aZ();
                    PacketHandler.sendToServer((IMessage)new PacketJump());
                    ++ItemCloudPendant.timesJumped;
                }
                ItemCloudPendant.jumpDown = true;
            }
            else {
                ItemCloudPendant.jumpDown = false;
            }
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
            GlStateManager.func_179109_b(-0.2f, -0.3f, armor ? 0.2f : 0.15f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            final TextureAtlasSprite gemIcon = MiscellaneousIcons.INSTANCE.cirrusGem;
            final float f = gemIcon.func_94209_e();
            final float f2 = gemIcon.func_94212_f();
            final float f3 = gemIcon.func_94206_g();
            final float f4 = gemIcon.func_94210_h();
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, gemIcon.func_94211_a(), gemIcon.func_94216_b(), 0.03125f);
        }
    }
}
