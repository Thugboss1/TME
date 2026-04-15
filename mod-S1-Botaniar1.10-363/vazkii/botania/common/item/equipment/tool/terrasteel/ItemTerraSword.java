// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.terrasteel;

import vazkii.botania.common.item.ModItems;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.DamageSource;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.api.mana.BurstProperties;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.entity.EntityManaBurst;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketLeftClick;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.mana.ILensEffect;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelSword;

public class ItemTerraSword extends ItemManasteelSword implements ILensEffect
{
    private static final String TAG_ATTACKER_USERNAME = "attackerUsername";
    private static final int MANA_PER_DAMAGE = 100;
    
    public ItemTerraSword() {
        super(BotaniaAPI.terrasteelToolMaterial, "terraSword");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void leftClick(final PlayerInteractEvent.LeftClickEmpty evt) {
        if (!evt.getItemStack().func_190926_b() && evt.getItemStack().func_77973_b() == this) {
            PacketHandler.sendToServer((IMessage)new PacketLeftClick());
        }
    }
    
    @SubscribeEvent
    public void attackEntity(final AttackEntityEvent evt) {
        if (!evt.getEntityPlayer().field_70170_p.field_72995_K) {
            this.trySpawnBurst(evt.getEntityPlayer());
        }
    }
    
    public void trySpawnBurst(final EntityPlayer player) {
        if (!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() == this && player.func_184825_o(0.0f) == 1.0f) {
            final EntityManaBurst burst = this.getBurst(player, player.func_184614_ca());
            player.field_70170_p.func_72838_d((Entity)burst);
            ToolCommons.damageItem(player.func_184614_ca(), 1, (EntityLivingBase)player, 100);
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.terraBlade, SoundCategory.PLAYERS, 0.4f, 1.4f);
        }
    }
    
    @Override
    public int getManaPerDamage() {
        return 100;
    }
    
    public EntityManaBurst getBurst(final EntityPlayer player, final ItemStack stack) {
        final EntityManaBurst burst = new EntityManaBurst(player, EnumHand.MAIN_HAND);
        final float motionModifier = 7.0f;
        burst.setColor(2162464);
        burst.setMana(100);
        burst.setStartingMana(100);
        burst.setMinManaLoss(40);
        burst.setManaLossPerTick(4.0f);
        burst.setGravity(0.0f);
        burst.setMotion(burst.field_70159_w * motionModifier, burst.field_70181_x * motionModifier, burst.field_70179_y * motionModifier);
        final ItemStack lens = stack.func_77946_l();
        ItemNBTHelper.setString(lens, "attackerUsername", player.func_70005_c_());
        burst.setSourceLens(lens);
        return burst;
    }
    
    @Override
    public void apply(final ItemStack stack, final BurstProperties props) {
    }
    
    @Override
    public boolean collideBurst(final IManaBurst burst, final RayTraceResult pos, final boolean isManaBlock, final boolean dead, final ItemStack stack) {
        return dead;
    }
    
    @Override
    public void updateBurst(final IManaBurst burst, final ItemStack stack) {
        final EntityThrowable entity = (EntityThrowable)burst;
        final AxisAlignedBB axis = new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70142_S, entity.field_70137_T, entity.field_70136_U).func_186662_g(1.0);
        final List<EntityLivingBase> entities = entity.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
        final String attacker = ItemNBTHelper.getString(burst.getSourceLens(), "attackerUsername", "");
        for (final EntityLivingBase living : entities) {
            if (living instanceof EntityPlayer) {
                if (living.func_70005_c_().equals(attacker)) {
                    continue;
                }
                if (FMLCommonHandler.instance().getMinecraftServerInstance() != null && !FMLCommonHandler.instance().getMinecraftServerInstance().func_71219_W()) {
                    continue;
                }
            }
            if (living.field_70737_aN == 0) {
                final int cost = 33;
                final int mana = burst.getMana();
                if (mana < cost) {
                    continue;
                }
                burst.setMana(mana - cost);
                final float damage = 4.0f + BotaniaAPI.terrasteelToolMaterial.func_78000_c();
                if (!burst.isFake() && !entity.field_70170_p.field_72995_K) {
                    final EntityPlayer player = living.field_70170_p.func_72924_a(attacker);
                    living.func_70097_a((player == null) ? DamageSource.field_76376_m : DamageSource.func_76365_a(player), damage);
                    entity.func_70106_y();
                    break;
                }
                continue;
            }
        }
    }
    
    @Override
    public boolean doParticles(final IManaBurst burst, final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 4) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
}
