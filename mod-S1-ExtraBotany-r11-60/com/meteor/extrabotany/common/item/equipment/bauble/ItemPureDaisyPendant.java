// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import com.meteor.extrabotany.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.item.IBaubleRender;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import baubles.api.BaubleType;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.recipe.RecipePureDaisy;
import net.minecraft.block.Block;
import vazkii.botania.api.mana.ManaItemHandler;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.ICosmeticBauble;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemPureDaisyPendant extends ItemBauble implements IManaUsingItem, ICosmeticBauble
{
    public static final String TAG_USE = "usecount";
    public static final String TAG_CD = "cooldown";
    private ItemStack renderStack;
    
    public ItemPureDaisyPendant() {
        super("puredaisypendant");
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.func_175623_d(pos)) {
            world.field_72984_F.func_76320_a("findRecipe");
            final RecipePureDaisy recipe = this.findRecipe(world, pos);
            world.field_72984_F.func_76319_b();
            final ItemStack stack = player.func_184586_b(hand);
            if (recipe != null && this.getCD(stack) == 0) {
                if (recipe.set(world, pos, new SubTileEntity()) && ManaItemHandler.requestManaExactForTool(player.func_184586_b(hand), player, 50, true)) {
                    world.func_175641_c(pos, recipe.getOutputState().func_177230_c(), 1, 1);
                }
                world.func_175718_b(2001, pos, Block.func_176210_f(recipe.getOutputState()));
                this.setCount(stack, this.getCount(stack) + 1);
                if (this.getCount(stack) % 64 == 0) {
                    this.setCD(stack, 3000);
                }
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    private RecipePureDaisy findRecipe(final World world, final BlockPos coords) {
        final IBlockState state = world.func_180495_p(coords);
        for (final RecipePureDaisy recipe : BotaniaAPI.pureDaisyRecipes) {
            if (recipe.matches(world, coords, new SubTileEntity(), state)) {
                return recipe;
            }
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addHiddenTooltip(final ItemStack stack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        this.addStringToTooltip("Cooldown:" + this.getCD(stack) + "ticks", stacks);
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        if (this.getCD(stack) > 0) {
            this.setCD(stack, this.getCD(stack) - 1);
        }
        if (player.func_130014_f_().func_72935_r() && player.func_130014_f_().func_72820_D() % 120L == 0L) {
            player.func_70691_i(1.0f);
        }
    }
    
    private boolean isOreDict(final ItemStack stack, final String entry) {
        if (stack.func_190926_b()) {
            return false;
        }
        for (final ItemStack ostack : OreDictionary.getOres(entry, false)) {
            if (OreDictionary.itemMatches(ostack, stack, false)) {
                return true;
            }
        }
        return false;
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.AMULET;
    }
    
    public boolean usesMana(final ItemStack arg0) {
        return true;
    }
    
    public void setCD(final ItemStack stack, final int i) {
        ItemNBTHelper.setInt(stack, "cooldown", i);
    }
    
    public int getCD(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "cooldown", 0);
    }
    
    public void setCount(final ItemStack stack, final int i) {
        ItemNBTHelper.setInt(stack, "usecount", i);
    }
    
    public int getCount(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "usecount", 0);
    }
    
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IBaubleRender.RenderType type, final float partialTicks) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        this.renderStack = stack;
        if (type == IBaubleRender.RenderType.BODY) {
            IBaubleRender.Helper.rotateIfSneaking(player);
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b();
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(-0.3f, -0.57f, armor ? 0.2f : 0.15f);
            GlStateManager.func_179152_a(0.6f, 0.6f, 0.6f);
            final TextureAtlasSprite gemIcon = MiscellaneousIcons.INSTANCE.puredaisyPendantIcon;
            final float f = gemIcon.func_94209_e();
            final float f2 = gemIcon.func_94212_f();
            final float f3 = gemIcon.func_94206_g();
            final float f4 = gemIcon.func_94210_h();
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, gemIcon.func_94211_a(), gemIcon.func_94216_b(), 0.03125f);
        }
    }
}
