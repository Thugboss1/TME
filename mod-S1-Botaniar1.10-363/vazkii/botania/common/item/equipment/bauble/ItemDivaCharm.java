// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import baubles.api.BaubleType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import com.google.common.util.concurrent.ListenableFutureTask;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketBotaniaEffect;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.monster.EntityCreeper;
import java.util.List;
import vazkii.botania.common.block.subtile.functional.SubTileHeiseiDream;
import com.google.common.base.Predicates;
import net.minecraft.entity.monster.IMob;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import vazkii.botania.api.mana.ManaItemHandler;
import baubles.api.BaublesApi;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.item.IBaubleRender;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemDivaCharm extends ItemBauble implements IManaUsingItem, IBaubleRender
{
    public ItemDivaCharm() {
        super("divaCharm");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onEntityDamaged(final LivingHurtEvent event) {
        if (event.getSource().func_76364_f() instanceof EntityPlayer && event.getEntityLiving() instanceof EntityLiving && !event.getEntityLiving().field_70170_p.field_72995_K && event.getEntityLiving().func_184222_aU() && Math.random() < 0.6000000238418579) {
            final Runnable lambda = () -> {
                final EntityLiving target = (EntityLiving)event.getEntityLiving();
                final EntityPlayer player = (EntityPlayer)event.getSource().func_76364_f();
                final ItemStack amulet = BaublesApi.getBaublesHandler(player).getStackInSlot(6);
                if (!amulet.func_190926_b() && amulet.func_77973_b() == this) {
                    final int cost = 250;
                    if (ManaItemHandler.requestManaExact(amulet, player, 250, false)) {
                        final int range = 20;
                        final List mobs = player.field_70170_p.func_175647_a((Class)Entity.class, new AxisAlignedBB(target.field_70165_t - 20.0, target.field_70163_u - 20.0, target.field_70161_v - 20.0, target.field_70165_t + 20.0, target.field_70163_u + 20.0, target.field_70161_v + 20.0), Predicates.instanceOf((Class)IMob.class));
                        if (mobs.size() > 1 && SubTileHeiseiDream.brainwashEntity(target, mobs)) {
                            target.func_70691_i(target.func_110138_aP());
                            target.field_70128_L = false;
                            if (target instanceof EntityCreeper) {
                                ((EntityCreeper)event.getEntityLiving()).field_70833_d = 2;
                            }
                            ManaItemHandler.requestManaExact(amulet, player, 250, true);
                            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.divaCharm, SoundCategory.PLAYERS, 1.0f, 1.0f);
                            final World field_70170_p = target.field_70170_p;
                            new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.DIVA_EFFECT, target.field_70165_t, target.field_70163_u, target.field_70161_v, new int[] { target.func_145782_y() });
                            final PacketBotaniaEffect toSend;
                            final Object e;
                            PacketHandler.sendToNearby(field_70170_p, (Entity)e, (IMessage)toSend);
                        }
                    }
                }
                return;
            };
            final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
            synchronized (server.field_175589_i) {
                server.field_175589_i.add(ListenableFutureTask.create(lambda, (Object)null));
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.CHARM;
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        if (type == RenderType.HEAD) {
            Helper.translateToHeadLevel(player);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            GlStateManager.func_179139_a(0.8, 0.8, 0.8);
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179137_b(0.1625, -1.625, 0.4);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(new ItemStack((Item)this, 1), ItemCameraTransforms.TransformType.GROUND);
        }
    }
}
