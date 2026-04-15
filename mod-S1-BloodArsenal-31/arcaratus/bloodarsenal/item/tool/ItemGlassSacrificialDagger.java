// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.function.Consumer;
import net.minecraft.client.renderer.ItemMeshDefinition;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.potion.PotionEffect;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenal;
import net.minecraft.util.DamageSource;
import arcaratus.bloodarsenal.util.DamageSourceGlass;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.SacrificeKnifeUsedEvent;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.EnumAction;
import WayofTime.bloodmagic.util.helper.IncenseHelper;
import WayofTime.bloodmagic.util.helper.PlayerSacrificeHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.client.IMeshProvider;
import net.minecraft.item.Item;

public class ItemGlassSacrificialDagger extends Item implements IMeshProvider
{
    public ItemGlassSacrificialDagger(final String name) {
        this.func_77655_b("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_77625_d(1);
        this.func_77664_n();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect("tooltip.bloodarsenal.glass_sacrificial_dagger.desc", new Object[0]))));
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
        if (PlayerHelper.isFakePlayer(player) || player.field_71075_bZ.field_75098_d) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        if (this.canUseForSacrifice(stack)) {
            player.func_184598_c(hand);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        int lpAdded = ConfigHandler.values.glassSacrificialDaggerLP;
        final SacrificeKnifeUsedEvent evt = new SacrificeKnifeUsedEvent(player, true, true, 2, lpAdded);
        if (MinecraftForge.EVENT_BUS.post((Event)evt)) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        if (evt.shouldDrainHealth) {
            player.field_70172_ad = 0;
            player.func_70097_a((DamageSource)DamageSourceGlass.INSTANCE, 0.001f);
            player.func_70606_j(Math.max(player.func_110143_aJ() - (float)(ConfigHandler.values.glassSacrificialDaggerHealth + ItemGlassSacrificialDagger.field_77697_d.nextInt(3)), 1.0E-4f));
            if (!player.func_70644_a(RegistrarBloodArsenal.BLEEDING) && ItemGlassSacrificialDagger.field_77697_d.nextBoolean()) {
                player.func_70690_d(new PotionEffect(RegistrarBloodArsenal.BLEEDING, 40 + ItemGlassSacrificialDagger.field_77697_d.nextInt(4) * 20, ItemGlassSacrificialDagger.field_77697_d.nextInt(2)));
            }
            if (player.func_110143_aJ() <= 0.001f) {
                player.func_70645_a((DamageSource)DamageSourceGlass.INSTANCE);
                player.func_70606_j(0.0f);
            }
        }
        if (!evt.shouldFillAltar) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        lpAdded = evt.lpAdded;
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
    public ItemMeshDefinition getMeshDefinition() {
        return stack -> new ModelResourceLocation(this.getRegistryName(), this.canUseForSacrifice(stack) ? "type=ceremonial" : "type=normal");
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("type=normal");
        variants.accept("type=ceremonial");
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return IncenseHelper.getHasMaxIncense(stack) || super.func_77636_d(stack);
    }
}
