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
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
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
import vazkii.botania.api.mana.IManaUsingItem;
import net.minecraft.item.ItemSword;

public class ItemManasteelSword extends ItemSword implements IManaUsingItem, IModelRegister
{
    public static final int MANA_PER_DAMAGE = 60;
    
    public ItemManasteelSword() {
        this(BotaniaAPI.manasteelToolMaterial, "manasteelSword");
    }
    
    public ItemManasteelSword(final Item.ToolMaterial mat, final String name) {
        super(mat);
        this.func_77637_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("botania", name));
        this.func_77655_b(name);
        this.func_185043_a(new ResourceLocation("botania", "elucidator"), (stack, worldIn, entityIn) -> "the elucidator".equals(stack.func_82833_r().toLowerCase().trim()) ? 1.0f : 0.0f);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item.", "item.botania:");
    }
    
    public boolean func_77644_a(final ItemStack par1ItemStack, final EntityLivingBase par2EntityLivingBase, @Nonnull final EntityLivingBase par3EntityLivingBase) {
        if (this.usesMana(par1ItemStack)) {
            ToolCommons.damageItem(par1ItemStack, 1, par3EntityLivingBase, this.getManaPerDamage());
        }
        return true;
    }
    
    public boolean func_179218_a(@Nonnull final ItemStack stack, @Nonnull final World world, final IBlockState state, @Nonnull final BlockPos pos, @Nonnull final EntityLivingBase entity) {
        if (this.usesMana(stack) && state.func_185887_b(world, pos) != 0.0f) {
            ToolCommons.damageItem(stack, 1, entity, this.getManaPerDamage());
        }
        return true;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int par4, final boolean par5) {
        if (!world.field_72995_K && player instanceof EntityPlayer && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, this.getManaPerDamage() * 2, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
    }
    
    public int getManaPerDamage() {
        return 60;
    }
    
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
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
