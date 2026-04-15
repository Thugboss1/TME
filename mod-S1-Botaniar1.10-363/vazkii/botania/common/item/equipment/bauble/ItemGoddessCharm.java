// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import baubles.api.BaubleType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import vazkii.botania.api.mana.ManaItemHandler;
import baubles.api.BaublesApi;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraftforge.fml.common.Mod;
import vazkii.botania.api.item.IBaubleRender;
import vazkii.botania.api.mana.IManaUsingItem;

@Mod.EventBusSubscriber(modid = "botania")
public class ItemGoddessCharm extends ItemBauble implements IManaUsingItem, IBaubleRender
{
    public static final int COST = 1000;
    
    public ItemGoddessCharm() {
        super("goddessCharm");
    }
    
    @SubscribeEvent
    public static void onExplosion(final ExplosionEvent.Detonate event) {
        final Explosion e = event.getExplosion();
        final Vec3d vec = e.getPosition();
        final List<EntityPlayer> players = event.getWorld().func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c, vec.field_72450_a, vec.field_72448_b, vec.field_72449_c).func_186662_g(8.0));
        for (final EntityPlayer player : players) {
            final ItemStack charm = BaublesApi.getBaublesHandler(player).getStackInSlot(6);
            if (!charm.func_190926_b() && charm.func_77973_b() instanceof ItemGoddessCharm && ManaItemHandler.requestManaExact(charm, player, 1000, true)) {
                event.getAffectedBlocks().clear();
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.CHARM;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        if (type == RenderType.HEAD) {
            GlStateManager.func_179094_E();
            Helper.translateToHeadLevel(player);
            Helper.translateToFace();
            Helper.defaultTransforms();
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(0.5f, 0.2f, 0.45f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.NONE);
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
}
