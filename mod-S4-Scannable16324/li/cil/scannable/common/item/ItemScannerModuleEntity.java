// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.item;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import li.cil.scannable.common.init.Items;
import net.minecraft.item.ItemStack;

public final class ItemScannerModuleEntity extends AbstractItemScannerModuleEntity
{
    private static final String TAG_ENTITY = "entity";
    
    @Nullable
    public static String getEntity(final ItemStack stack) {
        if (!Items.isModuleEntity(stack)) {
            return null;
        }
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null || !nbt.func_150297_b("entity", 8)) {
            return null;
        }
        return nbt.func_74779_i("entity");
    }
    
    private static void setEntity(final ItemStack stack, final String entity) {
        NBTTagCompound nbt;
        if (!stack.func_77942_o()) {
            stack.func_77982_d(nbt = new NBTTagCompound());
        }
        else {
            nbt = stack.func_77978_p();
        }
        assert nbt != null;
        nbt.func_74778_a("entity", entity);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        final String entity = getEntity(stack);
        if (entity == null) {
            tooltip.add(I18n.func_135052_a("tooltip.scannable.module_entity", new Object[0]));
        }
        else {
            tooltip.add(I18n.func_135052_a("tooltip.scannable.module_entity.name", new Object[] { entity }));
        }
        super.func_77624_a(stack, world, tooltip, flag);
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return false;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return (slotChanged || !Items.isModuleEntity(oldStack) || !Items.isModuleEntity(newStack)) && super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged);
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase target, final EnumHand hand) {
        if (!(target instanceof EntityLiving)) {
            return false;
        }
        final String entity = EntityList.func_75621_b((Entity)target);
        if (entity == null) {
            return false;
        }
        setEntity(player.func_184586_b(hand), entity);
        player.func_184609_a(hand);
        player.field_71071_by.func_70296_d();
        return true;
    }
}
