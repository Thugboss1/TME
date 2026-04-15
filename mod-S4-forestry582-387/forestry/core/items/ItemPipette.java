// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.core.fluids.PipetteContents;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IToolPipette;

public class ItemPipette extends ItemForestry implements IToolPipette
{
    @SideOnly(Side.CLIENT)
    public ModelResourceLocation[] models;
    
    public ItemPipette() {
        this.func_77625_d(1);
        this.func_77664_n();
    }
    
    @Override
    public boolean canPipette(final ItemStack itemstack) {
        final PipetteContents contained = PipetteContents.create(itemstack);
        return contained == null || !contained.isFull();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, list, flag);
        final PipetteContents contained = PipetteContents.create(itemstack);
        if (contained != null) {
            contained.addTooltip(list);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        (this.models = new ModelResourceLocation[2])[0] = manager.getModelLocation("pipette.0");
        this.models[1] = manager.getModelLocation("pipette.1");
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:pipette.0") });
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:pipette.1") });
        manager.registerItemModel(item, (ItemMeshDefinition)new PipetteMeshDefinition());
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidHandlerItemStack(stack, 1000);
    }
    
    @SideOnly(Side.CLIENT)
    public class PipetteMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            if (FluidUtil.getFluidContained(stack) == null) {
                return ItemPipette.this.models[0];
            }
            return ItemPipette.this.models[1];
        }
    }
}
