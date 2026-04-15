// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.DamageSource;
import net.minecraft.item.Item;
import baubles.api.BaublesApi;
import artifacts.common.init.ModItems;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import artifacts.client.model.ModelObsidianSkull;
import baubles.api.BaubleType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelBase;
import net.minecraftforge.fml.common.Mod;
import baubles.api.render.IRenderBauble;

@Mod.EventBusSubscriber
public class BaubleObsidianSkull extends BaubleBase implements IRenderBauble
{
    protected ModelBase model;
    protected ResourceLocation textures;
    
    public BaubleObsidianSkull() {
        super("obsidian_skull", BaubleType.BELT);
        this.model = new ModelObsidianSkull();
        this.textures = new ResourceLocation("artifacts", "textures/entity/layer/obsidian_skull.png");
    }
    
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IRenderBauble.RenderType renderType, final float partialticks) {
        if (renderType == IRenderBauble.RenderType.BODY) {
            GlStateManager.func_179145_e();
            GlStateManager.func_179091_B();
            IRenderBauble.Helper.rotateIfSneaking(player);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(this.textures);
            this.model.func_78088_a((Entity)player, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        }
    }
    
    @SubscribeEvent
    public static void onLivingHurt(final LivingHurtEvent event) {
        if (event.getEntity() instanceof EntityPlayer && BaublesApi.isBaubleEquipped((EntityPlayer)event.getEntity(), (Item)ModItems.OBSIDIAN_SKULL) != -1 && !((EntityPlayer)event.getEntity()).func_184811_cZ().func_185141_a((Item)ModItems.OBSIDIAN_SKULL) && (event.getSource() == DamageSource.field_76370_b || event.getSource() == DamageSource.field_76372_a || event.getSource() == DamageSource.field_76371_c)) {
            event.getEntityLiving().func_70690_d(new PotionEffect(MobEffects.field_76426_n, 400, 0, true, true));
            ((EntityPlayer)event.getEntity()).func_184811_cZ().func_185145_a((Item)ModItems.OBSIDIAN_SKULL, 1600);
        }
    }
}
