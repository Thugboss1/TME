// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import java.util.ArrayList;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.block.material.Material;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingEvent;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.api.item.IBaubleRender;

public class ItemTravelBelt extends ItemBauble implements IBaubleRender, IManaUsingItem
{
    private static final ResourceLocation texture;
    @SideOnly(Side.CLIENT)
    private static ModelBiped model;
    private static final int COST = 1;
    private static final int COST_INTERVAL = 10;
    public static final List<String> playersWithStepup;
    public final float speed;
    public final float jump;
    public final float fallBuffer;
    
    public ItemTravelBelt() {
        this("travelBelt", 0.035f, 0.2f, 2.0f);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public ItemTravelBelt(final String name, final float speed, final float jump, final float fallBuffer) {
        super(name);
        this.speed = speed;
        this.jump = jump;
        this.fallBuffer = fallBuffer;
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.BELT;
    }
    
    @SubscribeEvent
    public void updatePlayerStepStatus(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            final String s = playerStr(player);
            final ItemStack belt = BaublesApi.getBaublesHandler(player).getStackInSlot(3);
            if (ItemTravelBelt.playersWithStepup.contains(s)) {
                if (this.shouldPlayerHaveStepup(player)) {
                    final ItemTravelBelt beltItem = (ItemTravelBelt)belt.func_77973_b();
                    if (player.field_70170_p.field_72995_K) {
                        if ((player.field_70122_E || player.field_71075_bZ.field_75100_b) && player.field_191988_bg > 0.0f && !player.func_70055_a(Material.field_151586_h)) {
                            final float speed = beltItem.getSpeed(belt);
                            player.func_191958_b(0.0f, 0.0f, 1.0f, player.field_71075_bZ.field_75100_b ? speed : speed);
                            beltItem.onMovedTick(belt, player);
                            if (player.field_70173_aa % 10 == 0) {
                                ManaItemHandler.requestManaExact(belt, player, 1, true);
                            }
                        }
                        else {
                            beltItem.onNotMovingTick(belt, player);
                        }
                    }
                    if (player.func_70093_af()) {
                        player.field_70138_W = 0.60001f;
                    }
                    else {
                        player.field_70138_W = 1.25f;
                    }
                }
                else {
                    player.field_70138_W = 0.6f;
                    ItemTravelBelt.playersWithStepup.remove(s);
                }
            }
            else if (this.shouldPlayerHaveStepup(player)) {
                ItemTravelBelt.playersWithStepup.add(s);
                player.field_70138_W = 1.25f;
            }
        }
    }
    
    public float getSpeed(final ItemStack stack) {
        return this.speed;
    }
    
    public void onMovedTick(final ItemStack stack, final EntityPlayer player) {
    }
    
    public void onNotMovingTick(final ItemStack stack, final EntityPlayer player) {
    }
    
    @SubscribeEvent
    public void onPlayerJump(final LivingEvent.LivingJumpEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            final ItemStack belt = BaublesApi.getBaublesHandler(player).getStackInSlot(3);
            if (!belt.func_190926_b() && belt.func_77973_b() instanceof ItemTravelBelt && ManaItemHandler.requestManaExact(belt, player, 1, false)) {
                final EntityPlayer entityPlayer = player;
                entityPlayer.field_70181_x += ((ItemTravelBelt)belt.func_77973_b()).jump;
                player.field_70143_R = -((ItemTravelBelt)belt.func_77973_b()).fallBuffer;
            }
        }
    }
    
    private boolean shouldPlayerHaveStepup(final EntityPlayer player) {
        final ItemStack armor = BaublesApi.getBaublesHandler(player).getStackInSlot(3);
        return !armor.func_190926_b() && armor.func_77973_b() instanceof ItemTravelBelt && ManaItemHandler.requestManaExact(armor, player, 1, false);
    }
    
    @SubscribeEvent
    public void playerLoggedOut(final PlayerEvent.PlayerLoggedOutEvent event) {
        final String username = event.player.func_146103_bH().getName();
        ItemTravelBelt.playersWithStepup.remove(username + ":false");
        ItemTravelBelt.playersWithStepup.remove(username + ":true");
    }
    
    public static String playerStr(final EntityPlayer player) {
        return player.func_146103_bH().getName() + ":" + player.field_70170_p.field_72995_K;
    }
    
    @SideOnly(Side.CLIENT)
    ResourceLocation getRenderTexture() {
        return ItemTravelBelt.texture;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        if (type == RenderType.BODY) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(this.getRenderTexture());
            Helper.rotateIfSneaking(player);
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
            final float s = 0.065625f;
            GlStateManager.func_179152_a(s, s, s);
            if (ItemTravelBelt.model == null) {
                ItemTravelBelt.model = new ModelBiped();
            }
            ItemTravelBelt.model.field_78115_e.func_78785_a(1.0f);
        }
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/belt_travel.png");
        playersWithStepup = new ArrayList<String>();
    }
}
