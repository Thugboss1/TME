// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketDodge;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.client.core.handler.ClientTickHandler;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import vazkii.botania.common.item.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.BaublesApi;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public class ItemDodgeRing extends ItemBauble
{
    public static final String TAG_DODGE_COOLDOWN = "dodgeCooldown";
    public static final int MAX_CD = 20;
    private static boolean oldLeftDown;
    private static boolean oldRightDown;
    private static int leftDown;
    private static int rightDown;
    
    public ItemDodgeRing() {
        super("dodgeRing");
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onKeyDown(final InputEvent.KeyInputEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final IItemHandler baublesInv = (IItemHandler)BaublesApi.getBaublesHandler((EntityPlayer)mc.field_71439_g);
        final int slot = BaublesApi.isBaubleEquipped((EntityPlayer)mc.field_71439_g, ModItems.dodgeRing);
        if (slot < 0) {
            return;
        }
        final ItemStack ringStack = baublesInv.getStackInSlot(slot);
        if (ItemNBTHelper.getInt(ringStack, "dodgeCooldown", 0) > 0) {
            return;
        }
        final int threshold = 4;
        if (mc.field_71474_y.field_74370_x.func_151470_d() && !ItemDodgeRing.oldLeftDown) {
            final int oldLeft = ItemDodgeRing.leftDown;
            ItemDodgeRing.leftDown = ClientTickHandler.ticksInGame;
            if (ItemDodgeRing.leftDown - oldLeft < threshold) {
                dodge((EntityPlayer)mc.field_71439_g, true);
            }
        }
        else if (mc.field_71474_y.field_74366_z.func_151470_d() && !ItemDodgeRing.oldRightDown) {
            final int oldRight = ItemDodgeRing.rightDown;
            ItemDodgeRing.rightDown = ClientTickHandler.ticksInGame;
            if (ItemDodgeRing.rightDown - oldRight < threshold) {
                dodge((EntityPlayer)mc.field_71439_g, false);
            }
        }
        ItemDodgeRing.oldLeftDown = mc.field_71474_y.field_74370_x.func_151470_d();
        ItemDodgeRing.oldRightDown = mc.field_71474_y.field_74366_z.func_151470_d();
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        final int cd = ItemNBTHelper.getInt(stack, "dodgeCooldown", 0);
        if (cd > 0) {
            ItemNBTHelper.setInt(stack, "dodgeCooldown", cd - 1);
        }
    }
    
    private static void dodge(final EntityPlayer player, final boolean left) {
        if (player.field_71075_bZ.field_75100_b || !player.field_70122_E || player.field_191988_bg > 0.2 || player.field_191988_bg < -0.2) {
            return;
        }
        final float yaw = player.field_70177_z;
        final float x = MathHelper.func_76126_a(-yaw * 0.017453292f - 3.1415927f);
        final float z = MathHelper.func_76134_b(-yaw * 0.017453292f - 3.1415927f);
        final Vector3 lookVec = new Vector3(x, 0.0, z);
        final Vector3 sideVec = lookVec.crossProduct(new Vector3(0.0, left ? 1.0 : -1.0, 0.0)).multiply(1.25);
        player.field_70159_w = sideVec.x;
        player.field_70181_x = sideVec.y;
        player.field_70179_y = sideVec.z;
        PacketHandler.sendToServer((IMessage)new PacketDodge());
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHUD(final ScaledResolution resolution, final EntityPlayer player, final ItemStack stack, final float pticks) {
        final int xo = resolution.func_78326_a() / 2 - 20;
        final int y = resolution.func_78328_b() / 2 + 20;
        if (!player.field_71075_bZ.field_75100_b) {
            final int cd = ItemNBTHelper.getInt(stack, "dodgeCooldown", 0);
            final int width = Math.min((int)((cd - pticks) * 2.0f), 40);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            if (width > 0) {
                Gui.func_73734_a(xo, y - 2, xo + 40, y - 1, -2013265920);
                Gui.func_73734_a(xo, y - 2, xo + width, y - 1, -1);
            }
        }
        GlStateManager.func_179141_d();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
}
