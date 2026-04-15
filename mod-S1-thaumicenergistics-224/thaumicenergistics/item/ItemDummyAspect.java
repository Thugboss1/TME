// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import thaumicenergistics.client.render.DummyAspectRenderer;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.item.ItemStack;
import thaumicenergistics.client.render.IThEModel;

public class ItemDummyAspect extends ItemBase implements IThEModel
{
    public ItemDummyAspect() {
        super("dummy_aspect", false);
        this.func_77625_d(1);
        this.func_77656_e(0);
    }
    
    public void setAspect(final ItemStack stack, final Aspect aspect) {
        if (aspect != null) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("aspect", aspect.getTag());
            stack.func_77982_d(tag);
        }
        else {
            stack.func_77982_d((NBTTagCompound)null);
        }
    }
    
    public Aspect getAspect(final ItemStack stack) {
        return stack.func_77942_o() ? Aspect.getAspect(stack.func_77978_p().func_74779_i("aspect")) : null;
    }
    
    public String func_77653_i(final ItemStack stack) {
        if (this.getAspect(stack) != null) {
            final ItemDummyAspect item = (ItemDummyAspect)stack.func_77973_b();
            return item.getAspect(stack).getName();
        }
        return "[ERROR] Report to mod dev";
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initModel() {
        this.setTileEntityItemStackRenderer((TileEntityItemStackRenderer)DummyAspectRenderer.INSTANCE);
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("thaumicenergistics:dummy_aspect", "inventory"));
    }
}
