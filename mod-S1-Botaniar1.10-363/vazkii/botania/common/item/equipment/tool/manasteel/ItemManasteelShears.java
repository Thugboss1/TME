// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.manasteel;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatList;
import net.minecraft.entity.item.EntityItem;
import java.util.Random;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.IShearable;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.mana.IManaUsingItem;
import net.minecraft.item.ItemShears;

public class ItemManasteelShears extends ItemShears implements IManaUsingItem, IModelRegister
{
    public static final int MANA_PER_DAMAGE = 30;
    
    public ItemManasteelShears() {
        this("manasteelShears");
    }
    
    public ItemManasteelShears(final String name) {
        this.func_77637_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("botania", name));
        this.func_77655_b(name);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item.", "item.botania:");
    }
    
    public boolean func_111207_a(@Nonnull final ItemStack itemstack, final EntityPlayer player, final EntityLivingBase entity, final EnumHand hand) {
        if (entity.field_70170_p.field_72995_K) {
            return false;
        }
        if (entity instanceof IShearable) {
            final IShearable target = (IShearable)entity;
            if (target.isShearable(itemstack, (IBlockAccess)entity.field_70170_p, new BlockPos((Entity)entity))) {
                final List<ItemStack> drops = target.onSheared(itemstack, (IBlockAccess)entity.field_70170_p, new BlockPos((Entity)entity), EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, itemstack));
                for (final ItemStack stack : drops) {
                    entity.func_70099_a(stack, 1.0f);
                }
                ToolCommons.damageItem(itemstack, 1, (EntityLivingBase)player, 30);
            }
            return true;
        }
        return false;
    }
    
    public boolean onBlockStartBreak(@Nonnull final ItemStack itemstack, @Nonnull final BlockPos pos, final EntityPlayer player) {
        if (player.field_70170_p.field_72995_K) {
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
                    final double d = rand.nextFloat() * f + (1.0 - f) * 0.5;
                    final double d2 = rand.nextFloat() * f + (1.0 - f) * 0.5;
                    final double d3 = rand.nextFloat() * f + (1.0 - f) * 0.5;
                    final EntityItem entityitem = new EntityItem(player.field_70170_p, pos.func_177958_n() + d, pos.func_177956_o() + d2, pos.func_177952_p() + d3, stack);
                    entityitem.func_174867_a(10);
                    player.field_70170_p.func_72838_d((Entity)entityitem);
                }
                ToolCommons.damageItem(itemstack, 1, (EntityLivingBase)player, 30);
                player.func_71064_a(StatList.func_188055_a(block), 1);
                player.field_70170_p.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 11);
                return true;
            }
        }
        return false;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int par4, final boolean par5) {
        if (!world.field_72995_K && player instanceof EntityPlayer && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, 60, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
    }
    
    public boolean func_82789_a(final ItemStack par1ItemStack, final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 0) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
}
