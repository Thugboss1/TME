// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.item;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.item.Item;
import cofh.thermaldynamics.init.TDItems;
import cofh.core.render.IModelRegister;
import cofh.thermaldynamics.ThermalDynamics;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermaldynamics.duct.attachments.relay.Relay;
import cofh.thermaldynamics.duct.Attachment;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;

public class ItemRelay extends ItemAttachment
{
    public ItemRelay() {
        this.func_77655_b("thermaldynamics.relay");
    }
    
    @Override
    public Attachment getAttachment(final EnumFacing side, final ItemStack stack, final TileGrid tile) {
        return new Relay(tile, (byte)(side.ordinal() ^ 0x1));
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        tooltip.add(StringHelper.getInfoText("item.thermaldynamics.relay.info"));
        tooltip.add(StringHelper.getNoticeText("info.thermaldynamics.toggle"));
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("relay"));
        ThermalDynamics.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    @Override
    public boolean initialize() {
        RecipeHelper.addShapedRecipe(new ItemStack((Item)TDItems.itemRelay, 2), new Object[] { "iGi", "IRI", 'i', "nuggetSignalum", 'G', "gemQuartz", 'I', "ingotLead", 'R', "dustRedstone" });
        return true;
    }
    
    @Override
    public void registerModels() {
        final ModelResourceLocation location = new ModelResourceLocation("thermaldynamics:attachment", "type=relay");
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, location);
    }
}
