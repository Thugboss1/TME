// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import com.google.common.collect.Sets;
import java.util.function.Consumer;
import arcaratus.bloodarsenal.client.mesh.CustomMeshDefinitionActivatable;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.util.ActionResult;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatList;
import net.minecraft.entity.item.EntityItem;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.material.Material;
import net.minecraftforge.common.IShearable;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.core.data.SoulTicket;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.Block;
import java.util.Set;
import WayofTime.bloodmagic.client.IMeshProvider;
import WayofTime.bloodmagic.iface.IActivatable;
import WayofTime.bloodmagic.iface.IBindable;
import net.minecraft.item.ItemShears;

public class ItemBoundShears extends ItemShears implements IBindable, IActivatable, IMeshProvider
{
    public static final Set<Block> EFFECTIVE_BLOCKS;
    
    public ItemBoundShears(final String name) {
        this.func_77655_b("bloodarsenal.bound.shears");
        this.setRegistryName(name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (I18n.func_188566_a("tooltip.bloodarsenal.bound.shears.desc")) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.bound.shears.desc", new Object[0]));
        }
        tooltip.add(TextHelper.localize("tooltip.bloodmagic." + (this.getActivated(stack) ? "activated" : "deactivated"), new Object[0]));
        if (!stack.func_77942_o()) {
            return;
        }
        final Binding binding = this.getBinding(stack);
        if (binding != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentOwner", new Object[] { binding.getOwnerName() }));
        }
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    public boolean func_179218_a(final ItemStack stack, final World worldIn, final IBlockState state, final BlockPos pos, final EntityLivingBase entityLiving) {
        NetworkHelper.syphonFromContainer(stack, SoulTicket.item(stack, worldIn, (Entity)entityLiving, ConfigHandler.values.boundShearsCost));
        final Block block = state.func_177230_c();
        return block instanceof IShearable || state.func_185904_a() != Material.field_151584_j || !ItemBoundShears.EFFECTIVE_BLOCKS.contains(block);
    }
    
    public boolean func_111207_a(final ItemStack itemstack, final EntityPlayer player, final EntityLivingBase entity, final EnumHand hand) {
        if (entity.field_70170_p.field_72995_K) {
            return false;
        }
        if (entity instanceof IShearable) {
            final IShearable target = (IShearable)entity;
            final BlockPos pos = new BlockPos(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
            if (target.isShearable(itemstack, (IBlockAccess)entity.field_70170_p, pos)) {
                final List<ItemStack> drops = target.onSheared(itemstack, (IBlockAccess)entity.field_70170_p, pos, EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemstack));
                final Random rand = new Random();
                for (final ItemStack stack : drops) {
                    final EntityItem func_70099_a;
                    final EntityItem ent = func_70099_a = entity.func_70099_a(stack, 1.0f);
                    func_70099_a.field_70181_x += rand.nextFloat() * 0.05f;
                    final EntityItem entityItem = ent;
                    entityItem.field_70159_w += (rand.nextFloat() - rand.nextFloat()) * 0.1f;
                    final EntityItem entityItem2 = ent;
                    entityItem2.field_70179_y += (rand.nextFloat() - rand.nextFloat()) * 0.1f;
                }
                NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(itemstack, player.field_70170_p, (Entity)player, ConfigHandler.values.boundShearsCost));
            }
            return true;
        }
        return false;
    }
    
    public boolean onBlockStartBreak(final ItemStack itemstack, final BlockPos pos, final EntityPlayer player) {
        if (player.field_70170_p.field_72995_K || player.field_71075_bZ.field_75098_d) {
            return false;
        }
        final Block block = player.field_70170_p.func_180495_p(pos).func_177230_c();
        if (block instanceof IShearable) {
            final IShearable target = (IShearable)block;
            if (target.isShearable(itemstack, (IBlockAccess)player.field_70170_p, pos)) {
                final List<ItemStack> drops = target.onSheared(itemstack, (IBlockAccess)player.field_70170_p, pos, EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemstack));
                final Random rand = new Random();
                for (final ItemStack stack : drops) {
                    final float f = 0.7f;
                    final double d = rand.nextFloat() * f + (1.0f - f) * 0.5;
                    final double d2 = rand.nextFloat() * f + (1.0f - f) * 0.5;
                    final double d3 = rand.nextFloat() * f + (1.0f - f) * 0.5;
                    final EntityItem entityitem = new EntityItem(player.field_70170_p, pos.func_177958_n() + d, pos.func_177956_o() + d2, pos.func_177952_p() + d3, stack);
                    entityitem.func_174869_p();
                    player.field_70170_p.func_72838_d((Entity)entityitem);
                }
                NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(itemstack, player.field_70170_p, (Entity)player, ConfigHandler.values.boundShearsCost));
                player.func_71029_a(StatList.func_188055_a(block));
                player.field_70170_p.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 11);
                return true;
            }
        }
        return false;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            this.setActivatedState(stack, !this.getActivated(stack));
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionActivatable("bound_shears");
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("active=true");
        variants.accept("active=false");
    }
    
    static {
        EFFECTIVE_BLOCKS = Sets.newHashSet((Object[])new Block[] { Blocks.field_150321_G, (Block)Blocks.field_150329_H, Blocks.field_150395_bd, Blocks.field_150473_bD, Blocks.field_150325_L });
    }
}
