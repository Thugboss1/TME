// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.SoundEvents;
import artifacts.common.init.ModSoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import artifacts.common.network.PacketBottledCloudJump;
import artifacts.common.init.ModNetworkHandler;
import baubles.api.BaublesApi;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import artifacts.client.model.ModelBottledCloud;
import baubles.api.BaubleType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelBase;
import net.minecraftforge.fml.common.Mod;
import baubles.api.render.IRenderBauble;

@Mod.EventBusSubscriber
public class BaubleBottledCloud extends BaubleBase implements IRenderBauble
{
    protected ModelBase model;
    protected ResourceLocation textures;
    public final boolean isFart;
    @SideOnly(Side.CLIENT)
    private static boolean canDoubleJump;
    @SideOnly(Side.CLIENT)
    private static boolean hasReleasedJumpKey;
    
    public BaubleBottledCloud(final String name, final boolean isFart) {
        super(name, BaubleType.BELT);
        this.model = new ModelBottledCloud();
        this.isFart = isFart;
        if (isFart) {
            this.textures = new ResourceLocation("artifacts", "textures/entity/layer/bottled_fart.png");
        }
        else {
            this.textures = new ResourceLocation("artifacts", "textures/entity/layer/bottled_cloud.png");
        }
    }
    
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IRenderBauble.RenderType renderType, final float partialticks) {
        if (renderType == IRenderBauble.RenderType.BODY) {
            GlStateManager.func_179145_e();
            GlStateManager.func_179091_B();
            IRenderBauble.Helper.rotateIfSneaking(player);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(this.textures);
            this.model.func_78088_a((Entity)player, partialticks, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            if (player != null) {
                if ((player.field_70122_E || player.func_70617_f_()) && !player.func_70090_H()) {
                    BaubleBottledCloud.hasReleasedJumpKey = false;
                    BaubleBottledCloud.canDoubleJump = true;
                }
                else if (!player.field_71158_b.field_78901_c) {
                    BaubleBottledCloud.hasReleasedJumpKey = true;
                }
                else if (!player.field_71075_bZ.field_75100_b && BaubleBottledCloud.canDoubleJump && BaubleBottledCloud.hasReleasedJumpKey) {
                    BaubleBottledCloud.canDoubleJump = false;
                    final ItemStack stack = BaublesApi.getBaublesHandler((EntityPlayer)player).getStackInSlot(BaubleType.BELT.getValidSlots()[0]);
                    if (stack.func_77973_b() instanceof BaubleBottledCloud) {
                        ModNetworkHandler.NETWORK_HANDLER_INSTANCE.sendToServer((IMessage)new PacketBottledCloudJump(((BaubleBottledCloud)stack.func_77973_b()).isFart));
                        player.func_70664_aZ();
                        player.field_70143_R = 0.0f;
                        if (((BaubleBottledCloud)stack.func_77973_b()).isFart) {
                            player.func_184185_a(ModSoundEvents.FART, 1.0f, 0.9f + player.func_70681_au().nextFloat() * 0.2f);
                        }
                        else {
                            player.func_184185_a(SoundEvents.field_187548_af, 1.0f, 0.9f + player.func_70681_au().nextFloat() * 0.2f);
                        }
                    }
                }
            }
        }
    }
}
