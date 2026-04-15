// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import net.minecraft.item.EnumAction;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.block.BlockDispenser;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public class ItemShieldCore extends Item
{
    protected String repairIngot;
    protected Item.ToolMaterial toolMaterial;
    protected boolean showInCreative;
    
    public ItemShieldCore(final Item.ToolMaterial toolMaterial) {
        this.repairIngot = "";
        this.showInCreative = true;
        this.toolMaterial = toolMaterial;
        this.func_77625_d(1);
        this.func_77656_e(toolMaterial.func_77997_a() + 275);
        this.func_185043_a(new ResourceLocation("blocking"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entityIn) {
                return (entityIn != null && entityIn.func_184587_cr() && entityIn.func_184607_cu() == stack) ? 1.0f : 0.0f;
            }
        });
        BlockDispenser.field_149943_a.func_82595_a((Object)this, (Object)ItemArmor.field_96605_cw);
    }
    
    public ItemShieldCore setRepairIngot(final String repairIngot) {
        this.repairIngot = repairIngot;
        return this;
    }
    
    public ItemShieldCore setShowInCreative(final boolean showInCreative) {
        this.showInCreative = showInCreative;
        return this;
    }
    
    public void onHit(final ItemStack stack, final EntityPlayer player, final Entity source) {
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab) && this.showInCreative) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
        }
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return ItemHelper.isOreNameEqual(stack, this.repairIngot);
    }
    
    public boolean isShield(final ItemStack stack, @Nullable final EntityLivingBase entity) {
        return true;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return this.toolMaterial.func_77995_e();
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        playerIn.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(hand));
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.BLOCK;
    }
}
