// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.quartz;

import appeng.items.contents.QuartzKnifeObj;
import appeng.api.implementations.guiobjects.IGuiItemObject;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import appeng.util.Platform;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.features.AEFeature;
import appeng.api.implementations.guiobjects.IGuiItem;
import appeng.items.AEBaseItem;

public class ToolQuartzCuttingKnife extends AEBaseItem implements IGuiItem
{
    private final AEFeature type;
    
    public ToolQuartzCuttingKnife(final AEFeature type) {
        this.type = type;
        this.func_77656_e(50);
        this.func_77625_d(1);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer p, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (Platform.isServer()) {
            Platform.openGUI(p, null, AEPartLocation.INTERNAL, GuiBridge.GUI_QUARTZ_KNIFE);
        }
        return EnumActionResult.SUCCESS;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World w, final EntityPlayer p, final EnumHand hand) {
        if (Platform.isServer()) {
            Platform.openGUI(p, null, AEPartLocation.INTERNAL, GuiBridge.GUI_QUARTZ_KNIFE);
        }
        p.func_184609_a(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)p.func_184586_b(hand));
    }
    
    public boolean func_82789_a(final ItemStack a, final ItemStack b) {
        return Platform.canRepair(this.type, a, b);
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    public ItemStack getContainerItem(final ItemStack itemStack) {
        final ItemStack copy = itemStack.func_77946_l();
        copy.func_77964_b(itemStack.func_77952_i() + 1);
        return copy;
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return true;
    }
    
    @Override
    public IGuiItemObject getGuiObject(final ItemStack is, final World world, final BlockPos pos) {
        return new QuartzKnifeObj(is);
    }
}
