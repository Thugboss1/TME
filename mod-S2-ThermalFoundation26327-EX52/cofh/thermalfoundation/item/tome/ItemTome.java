// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item.tome;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import cofh.core.util.StateMapper;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import cofh.thermalfoundation.ThermalFoundation;
import cofh.api.item.IMultiModeItem;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemCore;

public abstract class ItemTome extends ItemCore implements IInitializer, IModelRegister, IMultiModeItem
{
    public ItemTome() {
        super("thermalfoundation");
        this.func_77625_d(1);
        this.func_77637_a(ThermalFoundation.tabUtils);
    }
    
    protected boolean isEmpowered(final ItemStack stack) {
        return this.getMode(stack) == 1;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        if (this.isEmpowered(stack)) {
            return EnumRarity.RARE;
        }
        return EnumRarity.UNCOMMON;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return EnumActionResult.FAIL;
    }
    
    public Item func_77655_b(final String name) {
        this.name = name;
        return super.func_77655_b(this.modName + ".tome." + name);
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        if (this.isEmpowered(stack)) {
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187754_de, SoundCategory.PLAYERS, 0.4f, 1.0f);
        }
        else {
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.2f, 0.6f);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMapper mapper = new StateMapper(this.modName, "util", this.name);
        ModelLoader.setCustomMeshDefinition((Item)this, (ItemMeshDefinition)mapper);
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.modName + ":util", "type=" + this.name));
    }
}
