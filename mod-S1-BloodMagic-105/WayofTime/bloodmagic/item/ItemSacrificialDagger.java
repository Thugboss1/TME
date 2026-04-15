// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import javax.annotation.Nonnull;
import java.util.Locale;
import WayofTime.bloodmagic.item.types.ISubItem;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.ItemMeshDefinition;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.util.DamageSourceBloodMagic;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.SacrificeKnifeUsedEvent;
import WayofTime.bloodmagic.tile.TileAltar;
import net.minecraft.util.math.RayTraceResult;
import WayofTime.bloodmagic.ConfigHandler;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.EnumAction;
import WayofTime.bloodmagic.util.helper.IncenseHelper;
import WayofTime.bloodmagic.util.helper.PlayerSacrificeHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.client.IMeshProvider;

public class ItemSacrificialDagger extends ItemEnum<DaggerType> implements IMeshProvider
{
    public ItemSacrificialDagger() {
        super(DaggerType.class, "sacrificial_dagger");
        this.func_77627_a(true);
        this.func_77625_d(1);
        this.func_77664_n();
    }
    
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flag) {
        list.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect("tooltip.bloodmagic.sacrificialDagger.desc", new Object[0]))));
        if (stack.func_77952_i() == 1) {
            list.add(TextHelper.localizeEffect("tooltip.bloodmagic.sacrificialDagger.creative", new Object[0]));
        }
    }
    
    public void func_77615_a(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving, final int timeLeft) {
        if (entityLiving instanceof EntityPlayer && !entityLiving.func_130014_f_().field_72995_K && PlayerSacrificeHelper.sacrificePlayerHealth((EntityPlayer)entityLiving)) {
            IncenseHelper.setHasMaxIncense(stack, (EntityPlayer)entityLiving, false);
        }
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.BOW;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        if (this.canUseForSacrifice(stack)) {
            player.func_184598_c(hand);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        int lpAdded = ConfigHandler.values.sacrificialDaggerConversion * 2;
        final RayTraceResult rayTrace = this.func_77621_a(world, player, false);
        if (rayTrace != null && rayTrace.field_72313_a == RayTraceResult.Type.BLOCK) {
            final TileEntity tile = world.func_175625_s(rayTrace.func_178782_a());
            if (tile != null && tile instanceof TileAltar && stack.func_77952_i() == 1) {
                lpAdded = ((TileAltar)tile).getCapacity();
            }
        }
        if (!player.field_71075_bZ.field_75098_d) {
            final SacrificeKnifeUsedEvent evt = new SacrificeKnifeUsedEvent(player, true, true, 2, lpAdded);
            if (MinecraftForge.EVENT_BUS.post((Event)evt)) {
                return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
            }
            if (evt.shouldDrainHealth) {
                final DamageSourceBloodMagic damageSrc = DamageSourceBloodMagic.INSTANCE;
                player.field_70172_ad = 0;
                final float playerHealth = player.func_110143_aJ();
                if (Math.ceil(player.func_110143_aJ() - 2.0f) <= 0.0) {
                    player.func_70097_a((DamageSource)damageSrc, Float.MAX_VALUE);
                }
                else {
                    final float damageAmount = ForgeHooks.onLivingDamage((EntityLivingBase)player, (DamageSource)damageSrc, 2.0f);
                    player.func_110142_aN().func_94547_a((DamageSource)damageSrc, playerHealth, damageAmount);
                    player.func_70606_j(Math.max(player.func_110143_aJ() - 2.0f, 0.001f));
                }
            }
            if (!evt.shouldFillAltar) {
                return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
            }
            lpAdded = evt.lpAdded;
        }
        final double posX = player.field_70165_t;
        final double posY = player.field_70163_u;
        final double posZ = player.field_70161_v;
        world.func_184148_a((EntityPlayer)null, posX, posY, posZ, SoundEvents.field_187646_bt, SoundCategory.BLOCKS, 0.5f, 2.6f + (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.8f);
        for (int l = 0; l < 8; ++l) {
            world.func_175688_a(EnumParticleTypes.REDSTONE, posX + Math.random() - Math.random(), posY + Math.random() - Math.random(), posZ + Math.random() - Math.random(), 0.0, 0.0, 0.0, new int[0]);
        }
        if ((!world.field_72995_K && PlayerHelper.isFakePlayer(player)) || player.func_70644_a(PlayerSacrificeHelper.soulFrayId)) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        PlayerSacrificeHelper.findAndFillAltar(world, (EntityLivingBase)player, lpAdded, false);
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int par4, final boolean par5) {
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            final boolean prepared = this.isPlayerPreparedForSacrifice(world, (EntityPlayer)entity);
            this.setUseForSacrifice(stack, prepared);
            if (IncenseHelper.getHasMaxIncense(stack) && !prepared) {
                IncenseHelper.setHasMaxIncense(stack, (EntityPlayer)entity, false);
            }
            if (prepared) {
                final boolean isMax = IncenseHelper.getMaxIncense((EntityPlayer)entity) == IncenseHelper.getCurrentIncense((EntityPlayer)entity);
                IncenseHelper.setHasMaxIncense(stack, (EntityPlayer)entity, isMax);
            }
        }
    }
    
    public boolean isPlayerPreparedForSacrifice(final World world, final EntityPlayer player) {
        return !world.field_72995_K && PlayerSacrificeHelper.getPlayerIncense(player) > 0.0;
    }
    
    public boolean canUseForSacrifice(ItemStack stack) {
        stack = NBTHelper.checkNBT(stack);
        return stack.func_77978_p().func_74767_n("sacrifice");
    }
    
    public void setUseForSacrifice(ItemStack stack, final boolean sacrifice) {
        stack = NBTHelper.checkNBT(stack);
        stack.func_77978_p().func_74757_a("sacrifice", sacrifice);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ItemMeshDefinition getMeshDefinition() {
        return stack -> {
            String variant = "type=normal";
            if (stack.func_77952_i() != 0) {
                variant = "type=creative";
            }
            if (this.canUseForSacrifice(stack)) {
                variant = "type=ceremonial";
            }
            return new ModelResourceLocation(this.getRegistryName(), variant);
        };
    }
    
    @Override
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("type=normal");
        variants.accept("type=creative");
        variants.accept("type=ceremonial");
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return IncenseHelper.getHasMaxIncense(stack) || super.func_77636_d(stack);
    }
    
    public enum DaggerType implements ISubItem
    {
        NORMAL, 
        CREATIVE;
        
        @Nonnull
        @Override
        public String getInternalName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        @Nonnull
        @Override
        public ItemStack getStack(final int count) {
            return new ItemStack(RegistrarBloodMagicItems.SACRIFICIAL_DAGGER, count, this.ordinal());
        }
    }
}
