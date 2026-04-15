// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.items;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import vazkii.botania.common.item.ModItems;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.DamageSource;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.api.mana.BurstProperties;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zeitheron.hammercore.net.IPacket;
import tk.zeitheron.botanicadds.net.PacketLC;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.Item;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.api.mana.ILensEffect;
import net.minecraft.item.ItemSword;

public class ItemManaStealerSword extends ItemSword implements ILensEffect, IManaUsingItem
{
    public static final Item.ToolMaterial MANA_STEALING;
    private static final String TAG_ATTACKER_USERNAME = "attackerUsername";
    private static final int MANA_PER_DAMAGE = 200;
    
    public ItemManaStealerSword() {
        super(ItemManaStealerSword.MANA_STEALING);
        this.func_77655_b("mana_stealer_sword");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void leftClick(final PlayerInteractEvent.LeftClickEmpty evt) {
        if (!evt.getItemStack().func_190926_b() && evt.getItemStack().func_77973_b() == this) {
            HCNet.INSTANCE.sendToServer((IPacket)new PacketLC());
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
            final IManaBurst burst = this.getBurst(player, player.func_184614_ca());
            player.field_70170_p.func_72838_d((Entity)burst);
            ToolCommons.damageItem(player.func_184614_ca(), 1, (EntityLivingBase)player, 200);
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.terraBlade, SoundCategory.PLAYERS, 0.4f, 1.4f);
        }
    }
    
    public IManaBurst getBurst(final EntityPlayer player, final ItemStack stack) {
        IManaBurst burst = null;
        try {
            burst = (IManaBurst)Class.forName("vazkii.botania.common.entity.EntityManaBurst").getDeclaredConstructor(EntityPlayer.class, EnumHand.class).newInstance(player, EnumHand.MAIN_HAND);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
        final float motionModifier = 7.0f;
        burst.setColor(10499383);
        burst.setMana(200);
        burst.setStartingMana(200);
        burst.setMinManaLoss(50);
        burst.setManaLossPerTick(1.0f);
        burst.setGravity(0.0f);
        burst.setMotion(((Entity)burst).field_70159_w * motionModifier, ((Entity)burst).field_70181_x * motionModifier, ((Entity)burst).field_70179_y * motionModifier);
        final ItemStack lens = stack.func_77946_l();
        ItemNBTHelper.setString(lens, "attackerUsername", player.func_70005_c_());
        burst.setSourceLens(lens);
        return burst;
    }
    
    public int getManaPerDamage() {
        return 200;
    }
    
    public void apply(final ItemStack stack, final BurstProperties props) {
    }
    
    public boolean collideBurst(final IManaBurst burst, final RayTraceResult pos, final boolean isManaBlock, final boolean dead, final ItemStack stack) {
        if (pos != null && pos.field_72313_a == RayTraceResult.Type.ENTITY) {
            final String attacker = ItemNBTHelper.getString(burst.getSourceLens(), "attackerUsername", "");
            final EntityPlayer owner = ((Entity)burst).field_70170_p.func_72924_a(attacker);
            if (pos.field_72308_g instanceof EntityPlayer) {
                final EntityPlayer victim = (EntityPlayer)pos.field_72308_g;
                final int extracted = ManaItemHandler.requestMana(stack, victim, 1000 + (int)Math.round(Math.random() * 1000.0), false);
                ManaItemHandler.requestMana(stack, victim, ManaItemHandler.dispatchMana(stack, owner, extracted, true), true);
                victim.field_70170_p.func_184148_a((EntityPlayer)null, victim.field_70165_t, victim.field_70163_u, victim.field_70161_v, ModSounds.enchanterFade, SoundCategory.PLAYERS, 0.4f, 1.4f);
            }
            if (owner != null) {
                owner.field_70170_p.func_184148_a((EntityPlayer)null, owner.field_70165_t, owner.field_70163_u, owner.field_70161_v, ModSounds.enchanterForm, SoundCategory.PLAYERS, 0.4f, 1.4f);
            }
        }
        return dead;
    }
    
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
                final int cost = 66;
                final int mana = burst.getMana();
                if (mana < cost) {
                    continue;
                }
                burst.setMana(mana - cost);
                final float damage = 4.0f + ItemManaStealerSword.MANA_STEALING.func_78000_c();
                if (!burst.isFake() && !entity.field_70170_p.field_72995_K) {
                    final EntityPlayer player = living.field_70170_p.func_72924_a(attacker);
                    living.func_70097_a((player == null) ? DamageSource.field_76376_m : DamageSource.func_76365_a(player), damage);
                    this.collideBurst(burst, new RayTraceResult((Entity)living), false, true, stack);
                    entity.func_70106_y();
                    break;
                }
                continue;
            }
        }
    }
    
    public boolean doParticles(final IManaBurst burst, final ItemStack stack) {
        return true;
    }
    
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 4) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    public boolean func_77644_a(final ItemStack par1ItemStack, final EntityLivingBase par2EntityLivingBase, @Nonnull final EntityLivingBase par3EntityLivingBase) {
        if (this.usesMana(par1ItemStack)) {
            ToolCommons.damageItem(par1ItemStack, 1, par3EntityLivingBase, this.getManaPerDamage());
        }
        return true;
    }
    
    public boolean func_179218_a(@Nonnull final ItemStack stack, @Nonnull final World world, final IBlockState state, @Nonnull final BlockPos pos, @Nonnull final EntityLivingBase entity) {
        if (this.usesMana(stack) && state.func_185887_b(world, pos) != 0.0f) {
            ToolCommons.damageItem(stack, 1, entity, this.getManaPerDamage());
        }
        return true;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int par4, final boolean par5) {
        if (!world.field_72995_K && player instanceof EntityPlayer && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, this.getManaPerDamage() * 2, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    static {
        MANA_STEALING = EnumHelper.addToolMaterial("BA_MANA_STEALING", 0, 3000, 1.0f, 11.0f, 60);
    }
}
