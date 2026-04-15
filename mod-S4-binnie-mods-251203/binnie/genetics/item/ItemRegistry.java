// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.item;

import binnie.core.gui.IBinnieGUID;
import binnie.genetics.core.GeneticsGUI;
import binnie.genetics.Genetics;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import binnie.genetics.CreativeTabGenetics;
import binnie.core.api.gui.IGuiItem;
import binnie.core.item.ItemCore;

public class ItemRegistry extends ItemCore implements IGuiItem
{
    public ItemRegistry() {
        super("registry");
        this.func_77637_a(CreativeTabGenetics.INSTANCE);
        this.func_77655_b("registry");
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        Genetics.proxy.openGui(GeneticsGUI.REGISTRY, playerIn, playerIn.func_180425_c());
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    @Override
    public void openGuiOnRightClick(final ItemStack itemStack, final World world, final EntityPlayer player) {
        Genetics.proxy.openGui(GeneticsGUI.REGISTRY, player, player.func_180425_c());
    }
    
    public String func_77653_i(final ItemStack i) {
        return "Registry";
    }
}
