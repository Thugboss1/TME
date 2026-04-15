// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item.diagram;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import cofh.core.util.StateMapper;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import cofh.thermalfoundation.ThermalFoundation;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemCore;

public abstract class ItemDiagram extends ItemCore implements IInitializer, IModelRegister
{
    public ItemDiagram() {
        super("thermalfoundation");
        this.func_77625_d(1);
        this.func_77637_a(ThermalFoundation.tabUtils);
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            if (stack.func_77978_p() != null) {
                player.func_184185_a(SoundEvents.field_187604_bf, 0.5f, 0.3f);
            }
            stack.func_77982_d((NBTTagCompound)null);
        }
        player.func_184609_a(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return player.func_175151_a(pos.func_177972_a(facing), facing, player.func_184586_b(hand)) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
    }
    
    public Item func_77655_b(final String name) {
        this.name = name;
        return super.func_77655_b(this.modName + ".diagram." + name);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMapper mapper = new StateMapper(this.modName, "util", this.name);
        ModelLoader.setCustomMeshDefinition((Item)this, (ItemMeshDefinition)mapper);
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.modName + ":util", "type=" + this.name));
    }
}
