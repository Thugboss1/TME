// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import artifacts.common.entity.EntityHallowStar;
import artifacts.common.ModConfig;
import net.minecraft.item.Item;
import baubles.api.BaublesApi;
import artifacts.common.init.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import baubles.api.BaubleType;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class BaubleStarCloak extends BaubleBase implements IRenderCloak
{
    private static final ResourceLocation TEXTURES;
    private static final ResourceLocation TEXTURE_OVERLAY;
    
    public BaubleStarCloak() {
        super("star_cloak", BaubleType.BODY);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ResourceLocation getTexture() {
        return BaubleStarCloak.TEXTURES;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ResourceLocation getTextureOverlay() {
        return BaubleStarCloak.TEXTURE_OVERLAY;
    }
    
    @SubscribeEvent
    public static void onLivingHurt(final LivingHurtEvent event) {
        if (!event.getEntity().field_70170_p.field_72995_K && event.getEntityLiving() instanceof EntityPlayer && BaublesApi.isBaubleEquipped((EntityPlayer)event.getEntityLiving(), (Item)ModItems.STAR_CLOAK) != -1 && event.getEntityLiving().field_70170_p.func_175678_i(event.getEntityLiving().func_180425_c())) {
            int stars = ModConfig.general.starCloakStarsMin;
            if (ModConfig.general.starCloakStarsMax > ModConfig.general.starCloakStarsMin) {
                stars += event.getEntityLiving().func_70681_au().nextInt(ModConfig.general.starCloakStarsMax - ModConfig.general.starCloakStarsMin + 1);
            }
            for (int i = 0; i < stars; ++i) {
                event.getEntityLiving().field_70170_p.func_72838_d((Entity)new EntityHallowStar(event.getEntityLiving().field_70170_p, event.getEntityLiving()));
            }
        }
    }
    
    static {
        TEXTURES = new ResourceLocation("artifacts", "textures/entity/layer/star_cloak.png");
        TEXTURE_OVERLAY = new ResourceLocation("artifacts", "textures/entity/layer/star_cloak_overlay.png");
    }
}
