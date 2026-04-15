// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item.diagram;

import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import cofh.core.render.IModelRegister;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.Item;
import net.minecraft.item.EnumRarity;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import cofh.api.core.ISecurable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import cofh.core.util.core.IInitializer;

public class ItemDiagramEndprint extends ItemDiagram implements IInitializer
{
    public static ItemStack diagramEndprint;
    
    public ItemDiagramEndprint() {
        this.func_77655_b("endprint");
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            if (stack.func_77978_p() != null) {
                player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.5f, 0.3f);
                stack.func_77982_d((NBTTagCompound)null);
            }
            return EnumActionResult.SUCCESS;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (!block.hasTileEntity(state)) {
            return EnumActionResult.PASS;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof ISecurable && !((ISecurable)tile).canPlayerAccess(player)) {
            return EnumActionResult.PASS;
        }
        return EnumActionResult.PASS;
    }
    
    public String func_77653_i(final ItemStack stack) {
        final String baseName = StringHelper.localize(this.func_77667_c(stack) + ".name");
        return baseName;
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.COMMON;
    }
    
    public boolean preInit() {
        ItemDiagramEndprint.diagramEndprint = new ItemStack((Item)this);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addShapelessRecipe(ItemDiagramEndprint.diagramEndprint, new Object[] { Items.field_151121_aF, Items.field_151121_aF, "enderpearl" });
        return true;
    }
}
