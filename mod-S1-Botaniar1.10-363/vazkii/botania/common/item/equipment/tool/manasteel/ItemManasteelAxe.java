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
import vazkii.botania.client.core.handler.ItemsRemainingRenderHandler;
import net.minecraft.init.Blocks;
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
import java.util.regex.Pattern;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.item.ISortableTool;
import vazkii.botania.api.mana.IManaUsingItem;
import net.minecraft.item.ItemAxe;

public class ItemManasteelAxe extends ItemAxe implements IManaUsingItem, ISortableTool, IModelRegister
{
    private static final Pattern SAPLING_PATTERN;
    private static final int MANA_PER_DAMAGE = 60;
    
    public ItemManasteelAxe() {
        this(BotaniaAPI.manasteelToolMaterial, "manasteelAxe");
    }
    
    public ItemManasteelAxe(final Item.ToolMaterial mat, final String name) {
        super(mat, 8.0f, -3.1f);
        this.func_77637_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("botania", name));
        this.func_77655_b(name);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item.", "item.botania:");
    }
    
    public boolean func_77644_a(final ItemStack par1ItemStack, final EntityLivingBase par2EntityLivingBase, @Nonnull final EntityLivingBase par3EntityLivingBase) {
        ToolCommons.damageItem(par1ItemStack, 1, par3EntityLivingBase, this.getManaPerDamage());
        return true;
    }
    
    public boolean func_179218_a(@Nonnull final ItemStack stack, @Nonnull final World world, @Nonnull final IBlockState state, @Nonnull final BlockPos pos, @Nonnull final EntityLivingBase entity) {
        if (state.func_185887_b(world, pos) != 0.0f) {
            ToolCommons.damageItem(stack, 1, entity, this.getManaPerDamage());
        }
        return true;
    }
    
    public int getManaPerDamage() {
        return 60;
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float sx, final float sy, final float sz) {
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stackAt = player.field_71071_by.func_70301_a(i);
            if (!stackAt.func_190926_b() && ItemManasteelAxe.SAPLING_PATTERN.matcher(stackAt.func_77973_b().func_77658_a()).find()) {
                final ItemStack saveHeldStack = player.func_184586_b(hand);
                player.func_184611_a(hand, stackAt);
                final EnumActionResult did = stackAt.func_77973_b().func_180614_a(player, world, pos, hand, side, sx, sy, sz);
                player.func_184611_a(hand, saveHeldStack);
                ItemsRemainingRenderHandler.set(player, new ItemStack(Blocks.field_150345_g), ItemManasteelAxe.SAPLING_PATTERN);
                return did;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int par4, final boolean par5) {
        if (!world.field_72995_K && player instanceof EntityPlayer && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, this.getManaPerDamage() * 2, true)) {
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
        return ToolType.AXE;
    }
    
    public int getSortingPriority(final ItemStack stack) {
        return ToolCommons.getToolPriority(stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    static {
        SAPLING_PATTERN = Pattern.compile("(?:(?:(?:[A-Z-_.:]|^)sapling)|(?:(?:[a-z-_.:]|^)Sapling))(?:[A-Z-_.:]|$)");
    }
}
