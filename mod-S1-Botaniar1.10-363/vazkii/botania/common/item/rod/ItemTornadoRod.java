// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import vazkii.botania.common.brew.ModPotions;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.item.IAvatarTile;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.EnumAction;
import net.minecraft.util.EnumActionResult;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import vazkii.botania.common.Botania;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.api.item.IManaProficiencyArmor;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.item.IAvatarWieldable;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemTornadoRod extends ItemMod implements IManaUsingItem, IAvatarWieldable
{
    private static final ResourceLocation avatarOverlay;
    private static final int FLY_TIME = 20;
    private static final int FALL_MULTIPLIER = 3;
    private static final int MAX_DAMAGE = 60;
    private static final int COST = 350;
    private static final String TAG_FLYING = "flying";
    
    public ItemTornadoRod() {
        super("tornadoRod");
        this.func_77656_e(60);
        this.func_77625_d(1);
        this.func_185043_a(new ResourceLocation("botania", "flying"), (stack, world, living) -> this.isFlying(stack) ? 1.0f : 0.0f);
    }
    
    public void func_77663_a(final ItemStack par1ItemStack, final World world, final Entity par3Entity, final int par4, final boolean holding) {
        if (par3Entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)par3Entity;
            final boolean damaged = par1ItemStack.func_77952_i() > 0;
            if (damaged && !this.isFlying(par1ItemStack)) {
                par1ItemStack.func_77964_b(par1ItemStack.func_77952_i() - 1);
            }
            final int max = 60;
            if (par1ItemStack.func_77952_i() >= max) {
                this.setFlying(par1ItemStack, false);
                player.func_184602_cy();
            }
            else if (this.isFlying(par1ItemStack)) {
                if (holding) {
                    player.field_70143_R = 0.0f;
                    player.field_70181_x = (IManaProficiencyArmor.Helper.hasProficiency(player, par1ItemStack) ? 1.6 : 1.25);
                    player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.airRod, SoundCategory.PLAYERS, 0.1f, 0.25f);
                    for (int i = 0; i < 5; ++i) {
                        Botania.proxy.wispFX(player.field_70165_t, player.field_70163_u, player.field_70161_v, 0.25f, 0.25f, 0.25f, 0.35f + (float)Math.random() * 0.1f, 0.2f * (float)(Math.random() - 0.5), -0.01f * (float)Math.random(), 0.2f * (float)(Math.random() - 0.5));
                    }
                }
                par1ItemStack.func_77964_b(Math.min(max, par1ItemStack.func_77952_i() + 3));
                if (par1ItemStack.func_77952_i() == 60) {
                    this.setFlying(par1ItemStack, false);
                }
            }
            if (damaged) {
                player.field_70143_R = 0.0f;
            }
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final int meta = stack.func_77952_i();
        if (meta != 0 || ManaItemHandler.requestManaExactForTool(stack, player, 350, false)) {
            player.func_184598_c(hand);
            if (meta == 0) {
                ManaItemHandler.requestManaExactForTool(stack, player, 350, true);
                this.setFlying(stack, true);
            }
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 720000;
    }
    
    public boolean isFlying(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "flying", false);
    }
    
    public void setFlying(final ItemStack stack, final boolean flying) {
        ItemNBTHelper.setBoolean(stack, "flying", flying);
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void onAvatarUpdate(final IAvatarTile tile, final ItemStack stack) {
        final TileEntity te = (TileEntity)tile;
        final World world = te.func_145831_w();
        if (tile.getCurrentMana() >= 350 && tile.isEnabled()) {
            final int range = 5;
            final int rangeY = 3;
            final List<EntityPlayer> players = world.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(te.func_174877_v().func_177963_a(-0.5 - range, -0.5 - rangeY, -0.5 - range), te.func_174877_v().func_177963_a(0.5 + range, 0.5 + rangeY, 0.5 + range)));
            for (final EntityPlayer p : players) {
                if (p.field_70181_x > 0.3 && p.field_70181_x < 2.0 && !p.func_70093_af()) {
                    p.field_70181_x = 2.8;
                    for (int i = 0; i < 20; ++i) {
                        for (int j = 0; j < 5; ++j) {
                            Botania.proxy.wispFX(p.field_70165_t, p.field_70163_u + i, p.field_70161_v, 0.25f, 0.25f, 0.25f, 0.35f + (float)Math.random() * 0.1f, 0.2f * (float)(Math.random() - 0.5), -0.01f * (float)Math.random(), 0.2f * (float)(Math.random() - 0.5));
                        }
                    }
                    if (world.field_72995_K) {
                        continue;
                    }
                    p.field_70170_p.func_184148_a((EntityPlayer)null, p.field_70165_t, p.field_70163_u, p.field_70161_v, ModSounds.dash, SoundCategory.PLAYERS, 1.0f, 1.0f);
                    p.func_70690_d(new PotionEffect(ModPotions.featherfeet, 100, 0));
                    tile.recieveMana(-350);
                }
            }
        }
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, @Nonnull final ItemStack newStack, final boolean slotChanged) {
        return newStack.func_77973_b() != this || this.isFlying(oldStack) != this.isFlying(newStack);
    }
    
    @Override
    public ResourceLocation getOverlayResource(final IAvatarTile tile, final ItemStack stack) {
        return ItemTornadoRod.avatarOverlay;
    }
    
    static {
        avatarOverlay = new ResourceLocation("botania:textures/model/avatar_tornado.png");
    }
}
