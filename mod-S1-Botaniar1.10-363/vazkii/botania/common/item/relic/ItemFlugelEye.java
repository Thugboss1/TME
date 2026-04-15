// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.relic;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.EnumAction;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketBotaniaEffect;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import vazkii.botania.api.mana.ManaItemHandler;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import vazkii.botania.common.Botania;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.api.wand.ICoordBoundItem;

public class ItemFlugelEye extends ItemRelic implements ICoordBoundItem, IManaUsingItem
{
    private static final String TAG_X = "x";
    private static final String TAG_Y = "y";
    private static final String TAG_Z = "z";
    private static final String TAG_DIMENSION = "dim";
    
    public ItemFlugelEye() {
        super("flugelEye");
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            if (world.field_72995_K) {
                player.func_184609_a(hand);
                for (int i = 0; i < 10; ++i) {
                    final float x1 = (float)(pos.func_177958_n() + Math.random());
                    final float y1 = (float)(pos.func_177956_o() + 1);
                    final float z1 = (float)(pos.func_177952_p() + Math.random());
                    Botania.proxy.wispFX(x1, y1, z1, (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)Math.random() * 0.5f, -0.05f + (float)Math.random() * 0.05f);
                }
            }
            else {
                final ItemStack stack = player.func_184586_b(hand);
                ItemNBTHelper.setInt(stack, "x", pos.func_177958_n());
                ItemNBTHelper.setInt(stack, "y", pos.func_177956_o());
                ItemNBTHelper.setInt(stack, "z", pos.func_177952_p());
                ItemNBTHelper.setInt(stack, "dim", world.field_73011_w.getDimension());
                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187534_aX, SoundCategory.PLAYERS, 1.0f, 5.0f);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase living, final int count) {
        final float x = (float)(living.field_70165_t - Math.random() * living.field_70130_N);
        final float y = (float)(living.field_70163_u + Math.random());
        final float z = (float)(living.field_70161_v - Math.random() * living.field_70130_N);
        Botania.proxy.wispFX(x, y, z, (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)Math.random() * 0.7f, -0.05f - (float)Math.random() * 0.05f);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    @Nonnull
    public ItemStack func_77654_b(@Nonnull final ItemStack stack, final World world, final EntityLivingBase living) {
        if (!(living instanceof EntityPlayer)) {
            return stack;
        }
        final EntityPlayer player = (EntityPlayer)living;
        final int x = ItemNBTHelper.getInt(stack, "x", 0);
        final int y = ItemNBTHelper.getInt(stack, "y", -1);
        final int z = ItemNBTHelper.getInt(stack, "z", 0);
        final int dim = ItemNBTHelper.getInt(stack, "dim", 0);
        final int cost = (int)(MathHelper.pointDistanceSpace(x + 0.5, y + 0.5, z + 0.5, player.field_70165_t, player.field_70163_u, player.field_70161_v) * 10.0f);
        if (y > -1 && dim == world.field_73011_w.getDimension() && ManaItemHandler.requestManaExact(stack, player, cost, true)) {
            moveParticlesAndSound((Entity)player);
            if (player instanceof EntityPlayerMP) {
                ((EntityPlayerMP)player).field_71135_a.func_147364_a(x + 0.5, y + 1.6, z + 0.5, player.field_70177_z, player.field_70125_A);
            }
            moveParticlesAndSound((Entity)player);
        }
        return stack;
    }
    
    private static void moveParticlesAndSound(final Entity entity) {
        PacketHandler.sendToNearby(entity.field_70170_p, entity, (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.FLUGEL_EFFECT, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, new int[] { entity.func_145782_y() }));
        entity.field_70170_p.func_184148_a((EntityPlayer)null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, SoundEvents.field_187534_aX, SoundCategory.PLAYERS, 1.0f, 1.0f);
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 40;
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BOW;
    }
    
    @Override
    public BlockPos getBinding(final ItemStack stack) {
        final int x = ItemNBTHelper.getInt(stack, "x", 0);
        final int y = ItemNBTHelper.getInt(stack, "y", -1);
        final int z = ItemNBTHelper.getInt(stack, "z", 0);
        return (y == -1) ? null : new BlockPos(x, y, z);
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public ResourceLocation getAdvancement() {
        return new ResourceLocation("botania", "challenge/flugel_eye");
    }
}
