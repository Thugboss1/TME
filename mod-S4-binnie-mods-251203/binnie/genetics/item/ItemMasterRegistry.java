// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.item;

import binnie.core.gui.IBinnieGUID;
import binnie.genetics.core.GeneticsGUI;
import binnie.genetics.Genetics;
import binnie.core.Binnie;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import binnie.genetics.CreativeTabGenetics;
import binnie.core.api.gui.IGuiItem;
import binnie.core.item.ItemCore;

public class ItemMasterRegistry extends ItemCore implements IGuiItem
{
    public ItemMasterRegistry() {
        super("master_registry");
        this.func_77637_a(CreativeTabGenetics.INSTANCE);
        this.func_77655_b("master_registry");
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        if (!Binnie.GENETICS.getActiveSystems().isEmpty()) {
            Genetics.proxy.openGui(GeneticsGUI.MASTER_REGISTRY, playerIn, playerIn.func_180425_c());
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    @Override
    public void openGuiOnRightClick(final ItemStack itemStack, final World world, final EntityPlayer player) {
        if (!Binnie.GENETICS.getActiveSystems().isEmpty()) {
            Genetics.proxy.openGui(GeneticsGUI.MASTER_REGISTRY, player, player.func_180425_c());
        }
    }
    
    public String func_77653_i(final ItemStack i) {
        return "Master Registry";
    }
}
