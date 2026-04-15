// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item;

import vazkii.botania.api.item.IPetalApothecary;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.mana.TilePool;
import com.meteor.extrabotany.common.block.tile.TileManaLiquefaction;
import com.meteor.extrabotany.common.entity.gaia.EntityVoidHerrscher;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import com.meteor.extrabotany.common.block.ModBlocks;
import com.meteor.extrabotany.common.entity.gaia.EntityGaiaIII;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.common.lib.LibItemsName;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.recipe.IFlowerComponent;

public class ItemMaterial extends ItemMod implements IFlowerComponent
{
    public static final String TAG_UUID = "uuid";
    final int types = 11;
    
    public ItemMaterial() {
        super("material");
        this.func_77627_a(true);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack par1ItemStack) {
        return "item." + LibItemsName.MANA_RESOURCE_NAMES[Math.min(10, par1ItemStack.func_77952_i())];
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity te = world.func_175625_s(pos);
        if (player.func_184586_b(hand).func_77960_j() == 6 && player.func_70093_af()) {
            if (ConfigHandler.GAIA_ENABLE) {
                return EntityGaiaIII.spawn(player, player.func_184586_b(hand), world, pos, false) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
            }
            if (world.func_180495_p(pos).func_177230_c() == ModBlocks.trophy) {
                for (int i = 0; i < 9; ++i) {
                    player.func_145747_a(new TextComponentTranslation("extrabotanymisc.noveline" + i, new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.WHITE)));
                }
                if (!world.field_72995_K) {
                    player.func_70099_a(new ItemStack(ModItems.gaiarecord), 0.0f);
                }
                player.func_184586_b(hand).func_190918_g(1);
                return EnumActionResult.PASS;
            }
        }
        if (player.func_184586_b(hand).func_77960_j() == 9 && player.func_70093_af() && ConfigHandler.ENABLE_HERRSCHER) {
            return EntityVoidHerrscher.spawn(player, player.func_184586_b(hand), world, pos, false) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
        }
        if (player.func_184586_b(hand).func_77960_j() == 4) {
            if (te == null) {
                return EnumActionResult.PASS;
            }
            if (te instanceof TileManaLiquefaction) {
                final TileManaLiquefaction tee = (TileManaLiquefaction)te;
                if (tee.energy >= 25 && !world.field_72995_K) {
                    final TileManaLiquefaction tileManaLiquefaction = tee;
                    tileManaLiquefaction.energy -= 25;
                    player.field_71071_by.func_70441_a(new ItemStack(ModItems.manadrink));
                    player.func_184586_b(hand).func_190918_g(1);
                }
            }
            else if (te instanceof TilePool) {
                final TilePool p = (TilePool)te;
                if (p.getCurrentMana() >= 25000 && !world.field_72995_K) {
                    p.recieveMana(-25000);
                    player.field_71071_by.func_70441_a(new ItemStack(ModItems.manadrink));
                    player.func_184586_b(hand).func_190918_g(1);
                }
            }
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 11; ++i) {
                stacks.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase target, final EnumHand hand) {
        if (stack.func_77960_j() == 7 && target instanceof EntityPlayer) {
            ItemNBTHelper.setString(stack, "uuid", ((EntityPlayer)target).func_110124_au().toString());
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        for (int i = 0; i < LibItemsName.MANA_RESOURCE_NAMES.length; ++i) {
            ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation("extrabotany:" + LibItemsName.MANA_RESOURCE_NAMES[i], "inventory"));
        }
    }
    
    public boolean canFit(final ItemStack arg0, final IPetalApothecary arg1) {
        return true;
    }
    
    public int getParticleColor(final ItemStack arg0) {
        return 10158080;
    }
}
