// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.manasteel;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.UseHoeEvent;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraft.item.Item;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.item.ISortableTool;
import vazkii.botania.api.mana.IManaUsingItem;
import net.minecraft.item.ItemSpade;

public class ItemManasteelShovel extends ItemSpade implements IManaUsingItem, ISortableTool, IModelRegister
{
    private static final int MANA_PER_DAMAGE = 60;
    
    public ItemManasteelShovel() {
        this(BotaniaAPI.manasteelToolMaterial, "manasteelShovel");
    }
    
    public ItemManasteelShovel(final Item.ToolMaterial mat, final String name) {
        super(mat);
        this.func_77637_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("botania", name));
        this.func_77655_b(name);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item.", "item.botania:");
    }
    
    public boolean func_77644_a(final ItemStack par1ItemStack, final EntityLivingBase par2EntityLivingBase, @Nonnull final EntityLivingBase par3EntityLivingBase) {
        ToolCommons.damageItem(par1ItemStack, 1, par3EntityLivingBase, 60);
        return true;
    }
    
    public boolean func_179218_a(@Nonnull final ItemStack stack, @Nonnull final World world, @Nonnull final IBlockState state, @Nonnull final BlockPos pos, @Nonnull final EntityLivingBase entity) {
        if (state.func_185887_b(world, pos) != 0.0f) {
            ToolCommons.damageItem(stack, 1, entity, 60);
        }
        return true;
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, @Nonnull final World world, final BlockPos pos, @Nonnull final EnumHand hand, @Nonnull final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_175151_a(pos, side, stack)) {
            return EnumActionResult.PASS;
        }
        final UseHoeEvent event = new UseHoeEvent(player, stack, world, pos);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return EnumActionResult.FAIL;
        }
        if (event.getResult() == Event.Result.ALLOW) {
            ToolCommons.damageItem(stack, 1, (EntityLivingBase)player, 60);
            return EnumActionResult.SUCCESS;
        }
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (side == EnumFacing.DOWN || !world.func_180495_p(pos.func_177984_a()).func_177230_c().isAir(world.func_180495_p(pos.func_177984_a()), (IBlockAccess)world, pos.func_177984_a()) || (block != Blocks.field_150349_c && block != Blocks.field_150346_d && block != Blocks.field_185774_da)) {
            return EnumActionResult.PASS;
        }
        Block block2 = Blocks.field_185774_da;
        if (block == block2) {
            block2 = Blocks.field_150458_ak;
        }
        world.func_184133_a((EntityPlayer)null, pos, block2.func_185467_w().func_185844_d(), SoundCategory.BLOCKS, (block2.func_185467_w().func_185843_a() + 1.0f) / 2.0f, block2.func_185467_w().func_185847_b() * 0.8f);
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        world.func_175656_a(pos, block2.func_176223_P());
        ToolCommons.damageItem(stack, 1, (EntityLivingBase)player, 60);
        return EnumActionResult.SUCCESS;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int par4, final boolean par5) {
        if (!world.field_72995_K && player instanceof EntityPlayer && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, 120, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
    }
    
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 0) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    public ToolType getSortingType(final ItemStack stack) {
        return ToolType.SHOVEL;
    }
    
    public int getSortingPriority(final ItemStack stack) {
        return ToolCommons.getToolPriority(stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
}
